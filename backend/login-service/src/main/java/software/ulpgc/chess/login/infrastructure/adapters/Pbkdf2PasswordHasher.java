package software.ulpgc.chess.login.infrastructure.adapters;

import software.ulpgc.chess.login.architecture.ports.PasswordHasher;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class Pbkdf2PasswordHasher implements PasswordHasher {
    private static final int ITERATIONS = 600_000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    @Override
    public String hash(String password) {
        byte[] salt = newSalt();
        return encode(salt) + ":" + encode(derive(password, salt));
    }

    @Override
    public boolean matches(String password, String hash) {
        return MessageDigest.isEqual(derive(password, saltOf(hash)), keyOf(hash));
    }

    private byte[] derive(String password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    private byte[] newSalt() {
        byte[] salt = new byte[SALT_LENGTH];
        new SecureRandom().nextBytes(salt);
        return salt;
    }

    private byte[] saltOf(String hash) {
        return decode(hash.split(":")[0]);
    }

    private byte[] keyOf(String hash) {
        return decode(hash.split(":")[1]);
    }

    private String encode(byte[] bytes) {
        return Base64.getEncoder().encodeToString(bytes);
    }

    private byte[] decode(String text) {
        return Base64.getDecoder().decode(text);
    }
}
