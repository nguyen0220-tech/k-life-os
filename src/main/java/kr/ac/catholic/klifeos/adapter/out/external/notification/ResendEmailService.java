package kr.ac.catholic.klifeos.adapter.out.external.notification;

import com.resend.Resend;
import com.resend.services.emails.model.CreateEmailOptions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ResendEmailService {
    private final Resend resend;
    private final String fromEmail;

    public ResendEmailService(
            @Value("${resend.api.key}") String apiKey,
            @Value("${resend.from.email}") String fromEmail) {
        this.resend = new Resend(apiKey);
        this.fromEmail = fromEmail;
    }

    public void sendEmail(String to, String subject, String body) {

        /*
            onboarding@resend.dev // dev 위해 resend 제공하는 이메일
         */

        CreateEmailOptions request = CreateEmailOptions.builder()
                .from(fromEmail)
                .to(to)
                .subject(subject)
                .html(body)
                .build();

        try {
            resend.emails().send(request);
            log.info("Send email successful to: {} ", to);
        } catch (Exception e) {
            log.error("Send email failed: {}", e.getMessage());
        }
    }
}
