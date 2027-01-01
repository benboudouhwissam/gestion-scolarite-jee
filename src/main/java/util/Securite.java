package util;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Securite {
    private static byte[] pbkdf2(String mdp, byte[] sel) {
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(new PBEKeySpec(mdp.toCharArray(), sel, 210000, 256)).getEncoded();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    public static String hacher(String mdp) {
        byte[] sel = new byte[16];
        new SecureRandom().nextBytes(sel);
        Base64.Encoder b = Base64.getEncoder();
        return "pbkdf2:" + b.encodeToString(sel) + ":" + b.encodeToString(pbkdf2(mdp, sel));
    }

    public static boolean verifier(String mdp, String stocke) {
        if (mdp == null || stocke == null) return false;
        if (!stocke.startsWith("pbkdf2:")) return mdp.equals(stocke); // ancien mot de passe en clair
        String[] p = stocke.split(":");
        return MessageDigest.isEqual(pbkdf2(mdp, Base64.getDecoder().decode(p[1])), Base64.getDecoder().decode(p[2]));
    }
}
