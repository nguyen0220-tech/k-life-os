
package kr.ac.catholic.klifeos.adapter.in.web.auth.oauth2;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
public class OAuth2ResponseWriter {

    private final ObjectMapper objectMapper;
    private final String frontendOrigin;
    private final String vercelFrontendOrigin;

    public OAuth2ResponseWriter(
            ObjectMapper objectMapper,
            @Value("${react.port.local}") String frontendOrigin,
            @Value("${react.port.vercel}") String vercelFrontendOrigin
    ) {
        this.objectMapper = objectMapper;
        this.frontendOrigin = frontendOrigin;
        this.vercelFrontendOrigin = vercelFrontendOrigin;
    }

    public void write(
            HttpServletResponse response,
            int status,
            Object payload,
            String fallbackMessage
    ) throws IOException {

        String json = objectMapper.writeValueAsString(payload)
                .replace("<", "\\u003c");

        String targetOrigin =
                objectMapper.writeValueAsString(vercelFrontendOrigin);

        String safeFallbackMessage =
                objectMapper.writeValueAsString(fallbackMessage);

        response.setStatus(status);
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        response.setHeader(
                "Cache-Control",
                "no-store, no-cache, must-revalidate"
        );
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Expires", "0");
        response.setHeader("X-Content-Type-Options", "nosniff");

        response.getWriter().write("""
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <title>OAuth2 Authentication</title>
                </head>
                <body>
                    <script>
                        if (window.opener && !window.opener.closed) {
                            window.opener.postMessage(%s, %s);
                            window.close();
                        } else {
                            document.body.textContent = %s;
                        }
                    </script>
                </body>
                </html>
                """.formatted(
                json,
                targetOrigin,
                safeFallbackMessage
        ));
    }
}
