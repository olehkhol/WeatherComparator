package ua.in.khol.oleh.touristweathercomparer.model.weather.owm;

import android.util.Base64;

import java.security.Key;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class OwmAuth {
    private static final String SECRET_KEY = "YOUR_API_KEY"/*"YOUR_API_KEY"*/;

    public static String getSecretKey() {
        return D.d(SECRET_KEY);
    }

    private static class D {
        static String algo = "ARCFOUR";
        static String kp = "YOUR_API_KEY";

        private static String d(String s) {
            String str;
            String key = "YOUR_API_KEY";
            try {
                Cipher rc4 = Cipher.getInstance(algo);
                Key kpk = new SecretKeySpec(kp.getBytes(), algo);
                rc4.init(Cipher.DECRYPT_MODE, kpk);
                byte[] bck = Base64.decode(key, Base64.DEFAULT);
                byte[] bdk = rc4.doFinal(bck);
                Key dk = new SecretKeySpec(bdk, algo);
                rc4.init(Cipher.DECRYPT_MODE, dk);
                byte[] bcs = Base64.decode(s, Base64.DEFAULT);
                byte[] byteDecryptedString = rc4.doFinal(bcs);
                str = new String(byteDecryptedString);
            } catch (Exception e) {
                str = "";
            }
            return str;
        }
    }
}