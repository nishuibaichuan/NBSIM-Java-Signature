package thirdapi.client.util;

import lombok.extern.slf4j.Slf4j;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Slf4j
public class JsMessageDigestUtil {

    public enum INSTANCE {
        SHA_256("SHA-256"),
        ;

        private String code;

        INSTANCE(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }
    }

    private static String digest(INSTANCE instance, String msg) {
        try {
            MessageDigest md = MessageDigest.getInstance(instance.getCode());
            byte[] messageDigest = md.digest(msg.getBytes());
            return fixedHexString(messageDigest);
        } catch (NoSuchAlgorithmException e) {
           log.error(e.getMessage(),e);
           throw new RuntimeException("Signature verification failed");
        }
    }
    public static String fixedHexString(byte[] hashBytes) {
        StringBuffer sb = new StringBuffer();

        for(int i = 0; i < hashBytes.length; ++i) {
            sb.append(Integer.toString((hashBytes[i] & 255) + 256, 16).substring(1));
        }

        return sb.toString();
    }

    public static String SHA256(String msg) {
        return digest(INSTANCE.SHA_256, msg);
    }

}
