package loginmodule.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class EmailService {

    @Value("${BREVO_API_KEY}")
    private String apiKey;

    private final RestClient restClient;

    public EmailService() {
        this.restClient = RestClient.create();
    }

    public void sendOtp(String toEmail, String otp) {

        Map<String, Object> requestBody = Map.of(
            "sender", Map.of(
                "name", "Login Module",
                "email", "kom723841@gmail.com"
            ),
            "to", List.of(
                Map.of("email", toEmail)
            ),
            "subject", "Login Verification OTP",
            "textContent",
            "Hello,\n\nYour Login OTP is: " + otp
                + "\n\nThis OTP is valid for 5 minutes."
                + "\n\nDo not share this OTP with anyone."
        );

        restClient.post()
            .uri("https://api.brevo.com/v3/smtp/email")
            .header("api-key", apiKey)
            .contentType(MediaType.APPLICATION_JSON)
            .body(requestBody)
            .retrieve()
            .toBodilessEntity();
    }
}