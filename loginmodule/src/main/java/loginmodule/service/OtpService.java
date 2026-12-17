package loginmodule.service;

import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class OtpService {

    private final SecureRandom random = new SecureRandom();

    private final Map<String, String> otpStorage = new ConcurrentHashMap<>();
    private final Map<String, Long> otpExpiry = new ConcurrentHashMap<>();

    public String generateOtp(String email) {

        String otp = String.format("%06d", random.nextInt(1000000));

        otpStorage.put(email, otp);
        otpExpiry.put(email, System.currentTimeMillis() + (5 * 60 * 1000));

        return otp;
    }

    public boolean verifyOtp(String email, String otp) {

        String savedOtp = otpStorage.get(email);
        Long expiry = otpExpiry.get(email);

        if (savedOtp == null || expiry == null) {
            return false;
        }

        if (System.currentTimeMillis() > expiry) {
            otpStorage.remove(email);
            otpExpiry.remove(email);
            return false;
        }

        if (savedOtp.equals(otp)) {
            otpStorage.remove(email);
            otpExpiry.remove(email);
            return true;
        }

        return false;
    }
}

