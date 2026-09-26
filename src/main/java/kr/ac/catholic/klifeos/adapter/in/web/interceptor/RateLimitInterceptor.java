package kr.ac.catholic.klifeos.adapter.in.web.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.catholic.klifeos.core.exception.TooManyRequestsException;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpMethod;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Objects;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {
    private final RateLimiterService rateLimiterService;

    public RateLimitInterceptor(RateLimiterService rateLimiterService) {
        this.rateLimiterService = rateLimiterService;
    }

    @Override
    public boolean preHandle(@NonNull HttpServletRequest request,
                             @NonNull HttpServletResponse response,
                             @NonNull Object handler) throws Exception {

        // Bỏ qua Rate Limit cho tất cả các request OPTIONS (Preflight)
        if (HttpMethod.OPTIONS.name().equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 1. Chỉ áp dụng cho các request gọi vào Controller Method
        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }

        RateLimit rateLimit = handlerMethod.getMethodAnnotation(RateLimit.class);
        if (rateLimit == null) {
            return true; // Không cấu hình rate limit -> Cho qua
        }

        String apiPath = request.getRequestURI();
        String redisKey;

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()
                && !Objects.equals(authentication.getPrincipal(), "anonymousUser")) {

            Object principal = authentication.getPrincipal();
            Long userId = null;

            if (principal instanceof Long) {
                userId = (Long) principal;
            }

            if (userId != null) {
                redisKey = "rate_limit:" + apiPath + ":user:" + userId;
            } else {
                // Fallback nếu không xác định được kiểu
                String clientIp = getClientIp(request);
                redisKey = "rate_limit:" + apiPath + ":ip:" + clientIp;
            }

        } else {
            String clientIp = getClientIp(request);
            redisKey = "rate_limit:" + apiPath + ":ip:" + clientIp;
        }

        boolean allowed = rateLimiterService.isAllowed(
                redisKey,
                rateLimit.limit(),
                rateLimit.periodSeconds());

        if (!allowed) {
            throw new TooManyRequestsException("과도한 요청입니다.잠시 후 다시 시도하세요");
        }

        return true;
    }

    private String getClientIp(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");

        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }

        return request.getRemoteAddr();
    }


}
