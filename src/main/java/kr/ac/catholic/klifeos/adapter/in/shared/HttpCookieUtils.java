package kr.ac.catholic.klifeos.adapter.in.shared;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class HttpCookieUtils {
    public static final long REFRESH_TOKEN_MAX_AGE_SECONDS =
            Duration.ofDays(3).toSeconds();

    private static final String REFRESH_TOKEN_COOKIE_NAME = "refreshToken";

    public void setRefreshTokenCookie(
            HttpServletResponse response,
            String refreshToken,
            long maxAgeSeconds
    ) {
        ResponseCookie cookie = ResponseCookie.from(REFRESH_TOKEN_COOKIE_NAME, refreshToken)
                .httpOnly(true)    // JavaScript ở Frontend KHÔNG THỂ đọc được cookie này -> Chống XSS
                .secure(true)     // Set = true nếu chạy HTTPS (trên production bắt buộc phải true)
                .path("/")         // Cookie có hiệu lực trên toàn bộ domain
                .maxAge(maxAgeSeconds) // Thời gian sống (3 ngày, tính bằng giây)
                .sameSite("None")   // Bảo vệ khỏi tấn công CSRF ("Strict" hoặc "Lax")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
    /*
    Frontend ở Vercel (domain A) muốn nhận cookie từ Backend ở DuckDNS (domain B),
     BẮT BUỘC phải set .sameSite("None")
    và .secure(true). Nếu để "Lax", trình duyệt sẽ vứt cookie đó đi ngay lập tức
     */

    public void clearRefreshTokenCookie(HttpServletResponse response) {
        setRefreshTokenCookie(response, "", 0);
    }
}