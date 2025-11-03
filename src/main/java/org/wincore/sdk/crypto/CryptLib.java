package org.wincore.sdk.crypto;


import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.*;
import java.util.Base64;

public class CryptLib {
    private enum EncryptMode {
        ENCRYPT, DECRYPT;
    }

    Cipher _cx;

    byte[] _key, _iv;

    public CryptLib() throws NoSuchAlgorithmException, NoSuchPaddingException {
        _cx = Cipher.getInstance("AES/CBC/PKCS5Padding");
        _key = new byte[32]; //256 bit key space
        _iv = new byte[16]; //128 bit IV
    }

    // Method to generate a random IV (16 bytes)
    public static byte[] generateIV() {
      SecureRandom secureRandom = new SecureRandom();
      byte[] iv = new byte[16]; // AES block size is 16 bytes
      secureRandom.nextBytes(iv);
      return iv;
    }

    // AES encryption method
    public static String encrypt(String plaintext, String aesKey, byte[] iv) throws Exception {
      Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
      SecretKeySpec keySpec = new SecretKeySpec(aesKey.getBytes(), "AES");
      IvParameterSpec ivSpec = new IvParameterSpec(iv);

      cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);

      byte[] encryptedBytes = cipher.doFinal(plaintext.getBytes());
      return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    // AES decryption method
    public static String decrypt(String encryptedText, String aesKey, byte[] iv) throws Exception {
      Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
      SecretKeySpec keySpec = new SecretKeySpec(aesKey.getBytes(), "AES");
      IvParameterSpec ivSpec = new IvParameterSpec(iv);

      cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);

      byte[] decodedBytes = Base64.getDecoder().decode(encryptedText);
      byte[] decryptedBytes = cipher.doFinal(decodedBytes);
      return new String(decryptedBytes);
    }
    public static final String md5(final String inputString) {
        final String MD5 = "MD5";
        try {
            MessageDigest digest = MessageDigest
                    .getInstance(MD5);
            digest.update(inputString.getBytes());
            byte messageDigest[] = digest.digest();

            StringBuilder hexString = new StringBuilder();
            for (byte aMessageDigest : messageDigest) {
                String h = Integer.toHexString(0xFF & aMessageDigest);
                while (h.length() < 2)
                    h = "0" + h;
                hexString.append(h);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return "";
    }

    private String encryptDecrypt(String _inputText, String _encryptionKey,
                                  EncryptMode _mode, String _initVector) throws IOException,
            InvalidKeyException, InvalidAlgorithmParameterException,
            IllegalBlockSizeException, BadPaddingException {
      StringBuilder _out = new StringBuilder();

        int len = _encryptionKey.getBytes("UTF-8").length;
        if (_encryptionKey.getBytes("UTF-8").length > _key.length)
            len = _key.length;
        int ivlen = _initVector.getBytes("UTF-8").length;
        if(_initVector.getBytes("UTF-8").length > _iv.length)
            ivlen = _iv.length;
        System.arraycopy(_encryptionKey.getBytes("UTF-8"), 0, _key, 0, len);
        System.arraycopy(_initVector.getBytes("UTF-8"), 0, _iv, 0, ivlen);
        SecretKeySpec keySpec = new SecretKeySpec(_key, "AES");

        IvParameterSpec ivSpec = new IvParameterSpec(_iv);
        if (_mode.equals(EncryptMode.DECRYPT)) {
            _cx.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);

            byte[] decodedValue = Base64.getDecoder().decode(_inputText);
            byte[] decryptedVal = _cx.doFinal(decodedValue);
            _out = _out.append(new String(decryptedVal));
        }
        return _out.toString();
    }

    public static String SHA256(String text, int length) throws NoSuchAlgorithmException, UnsupportedEncodingException {

        String resultStr;
        MessageDigest md = MessageDigest.getInstance("SHA-256");

        md.update(text.getBytes("UTF-8"));
        byte[] digest = md.digest();
        StringBuilder result = new StringBuilder();
        for (byte b : digest) {
            result.append(String.format("%02x", b));
        }

        if(length > result.toString().length()) {
            resultStr = result.toString();
        }
        else {
            resultStr = result.toString().substring(0, length);
        }
        return resultStr;

    }

    public String encrypt(String _plainText, String _key, String _iv)
            throws InvalidKeyException, IOException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException,
            BadPaddingException {
        return encryptDecrypt(_plainText, _key, EncryptMode.ENCRYPT, _iv);
    }

    public String decrypt(String _encryptedText, String _key, String _iv)
            throws InvalidKeyException, IOException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException,
            BadPaddingException {
        return encryptDecrypt(_encryptedText, _key, EncryptMode.DECRYPT, _iv);
    }

    public static String generateRandomIV(int length)
    {
        SecureRandom ranGen = new SecureRandom();
        byte[] aesKey = new byte[16];
        ranGen.nextBytes(aesKey);
        StringBuilder result = new StringBuilder();
        for (byte b : aesKey) {
            result.append(String.format("%02x", b)); //convert to hex
        }
        if(length> result.toString().length()) {
            return result.toString();
        }
        else {
            return result.toString().substring(0, length);
        }
    }
}
