/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: BlowfishEncryption.java
    Date: Mar 18, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import javax.crypto.*;
import javax.crypto.spec.*;
import java.nio.charset.*;
import java.util.Base64;

public class BlowfishEncryption {
    
    private static final String ALGORITHM = "Blowfish";
    private static final String CIPHER_MODE_PADDING = "Blowfish/ECB/PKCS5Padding";
    
    public static SecretKey generateKey(int keySize) throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM);
        keyGenerator.init(keySize);
        return keyGenerator.generateKey();
    }
    
    public static SecretKey stringToKey(String keyString) {
        return new SecretKeySpec(keyString.getBytes(StandardCharsets.ISO_8859_1), ALGORITHM);
    }
    
    public static String keyToString (SecretKey key) {
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }
    
    public static String encrypt (String data, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance(CIPHER_MODE_PADDING);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
    
    public static String decrypt(String encryptedData, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance(CIPHER_MODE_PADDING);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedData));
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }
}