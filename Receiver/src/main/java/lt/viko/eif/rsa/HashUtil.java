package lt.viko.eif.rsa;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class HashUtil {
    public static long hashToNumber(String message, long n) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(message.getBytes(StandardCharsets.UTF_8));

            long result = 0;
            for (byte b : hashBytes) {
                result = (result * 256 + (b & 0xff)) % n;
            }

            return result;
        } catch (Exception e) {
            throw new RuntimeException("Nepavyko apskaiciuoti SHA-256 maisos.", e);
        }
    }
}
