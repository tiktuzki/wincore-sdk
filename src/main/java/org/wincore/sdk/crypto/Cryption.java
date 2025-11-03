package org.wincore.sdk.crypto;


import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.spec.EncodedKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.logging.Logger;

public class Cryption {

    Logger logger;

    public static final char BELL_CHAR = 7;
    public static final String BELL = "" + BELL_CHAR;
    static final String KEY_GOTIT = "EVBjZweGARcDAVbp1k0vKvMe1M5Z27k7";
    static final String HMAC_SHA256 = "HmacSHA256";
    static final char[] HEX_ARRAY = "0123456789abcdef".toCharArray();
    static final String CRYPTION = "AES/CBC/PKCS5PADDING";
    public static Map<String, String> RSAKey = new HashMap<String, String>();
    private static KeyPair keyPair;


    public Cryption() {
    }

    public Cryption(Logger logger)
    {
        this.logger = logger;
    }

    static public String Hash(String input) throws NoSuchAlgorithmException {
      MessageDigest sha = MessageDigest.getInstance("SHA");
        sha.update(input.getBytes());
        BigInteger dis = new BigInteger(1, sha.digest());
      String result = dis.toString(16);
        return result.toUpperCase();
    }

    public static String convertPublicKeyToString(PublicKey publicKey) {
        byte[] frombyte = Base64.getEncoder().encode(publicKey.getEncoded());
        String stringPublicKey = new String(frombyte);
        return stringPublicKey;
    }

    public static String convertPrivateKeyToString(PrivateKey prk) {
        byte[] frombyte = Base64.getEncoder().encode(prk.getEncoded());
        String prkey = new String(frombyte);
        return prkey;
    }
    public String decryptRSA(String enc, String prk) throws RuntimeException{
      try {
        PrivateKey privateKey;
        byte[] privateKeyBytes = Base64.getDecoder().decode(prk);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
        privateKey = keyFactory.generatePrivate(privateKeySpec);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        return new String(cipher.doFinal(Base64.getDecoder().decode(enc)));
      } catch (NoSuchPaddingException e) {
        throw new RuntimeException(e);
      } catch (IllegalBlockSizeException e) {
        throw new RuntimeException(e);
      } catch (NoSuchAlgorithmException e) {
        throw new RuntimeException(e);
      } catch (InvalidKeySpecException e) {
        throw new RuntimeException(e);
      } catch (BadPaddingException e) {
        throw new RuntimeException(e);
      } catch (InvalidKeyException e) {
        throw new RuntimeException(e);
      }
    }
    public PublicKey convertBase64PublicKey(String publicKey) throws NoSuchAlgorithmException, InvalidKeySpecException{
      byte[] publicKeyBytes = Base64.getDecoder().decode(publicKey);
      EncodedKeySpec publicKeySpec = new X509EncodedKeySpec (publicKeyBytes);
      KeyFactory keyFactory = KeyFactory.getInstance("RSA");
      return keyFactory.generatePublic(publicKeySpec);
    }
    public String encryptRSA(byte[] inpBytes, String publicKey) throws NoSuchAlgorithmException, InvalidKeySpecException,
            NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        PublicKey publicKey1;
        byte[] publicKeyBytes = Base64.getDecoder().decode(publicKey);
        EncodedKeySpec publicKeySpec = new X509EncodedKeySpec (publicKeyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        publicKey1 = keyFactory.generatePublic(publicKeySpec);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey1);
        return new String(Base64.getEncoder().encode(cipher.doFinal(inpBytes))).replace("\r", "");
    }
    public byte[] signData(byte[] toBeSigned, String privateKey) {
        PrivateKey privateKey1;
        try {
            byte[] privateKeyBytes = Base64.getDecoder().decode(privateKey);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
            privateKey1 = keyFactory.generatePrivate(privateKeySpec);
            Signature rsa = Signature.getInstance("SHA1withRSA");
            rsa.initSign(privateKey1);
            rsa.update(toBeSigned);
            return rsa.sign();
        } catch (NoSuchAlgorithmException e) {
        } catch (InvalidKeyException e) {
        } catch (SignatureException e) {
        } catch (InvalidKeySpecException e) {
        }
        return null;
    }

    public String signDataBase64(String toBeSigned, String prk) {
        PrivateKey prvk;
        try {
            byte[] privateKeyBytes = Base64.getDecoder().decode(prk);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
            prvk = keyFactory.generatePrivate(privateKeySpec);
            Signature rsa = Signature.getInstance("SHA1withRSA");
            rsa.initSign(prvk);
            rsa.update(toBeSigned.getBytes());
            return new String(Base64.getEncoder().encode(rsa.sign())).replace("\r", "");
        } catch (NoSuchAlgorithmException e) {
        } catch (InvalidKeyException e) {
        } catch (SignatureException e) {
        } catch (InvalidKeySpecException e) {
        }
        return null;
    }

    public boolean verifySignature(byte[] signature, byte[] toBeSign, String plk) {
        try {
            PublicKey pubk;
            byte[] publicKeyBytes = Base64.getDecoder().decode(plk);
            EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(publicKeyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            pubk = keyFactory.generatePublic(publicKeySpec);
            Signature sign = Signature.getInstance("SHA1withRSA");
            sign.initVerify(pubk);
            sign.update(toBeSign);
            return sign.verify(signature);
        } catch (NoSuchAlgorithmException e) {
        } catch (InvalidKeyException e) {
        } catch (SignatureException e) {
        } catch (InvalidKeySpecException e) {
        }
        return false;
    }

    public boolean verifySignatureBase64(String signature, String toBeSign, String plk) {
        try {
            PublicKey pubk;
            byte[] publicKeyBytes = Base64.getDecoder().decode(plk);
            EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(publicKeyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            pubk = keyFactory.generatePublic(publicKeySpec);
            Signature sign = Signature.getInstance("SHA1withRSA");
            byte[] ssignature = Base64.getDecoder().decode(signature);
            sign.initVerify(pubk);
            sign.update(toBeSign.getBytes());
            return sign.verify(ssignature);
        } catch (NoSuchAlgorithmException e) {
        } catch (InvalidKeyException e) {
        } catch (SignatureException e) {
        } catch (InvalidKeySpecException e) {
        }
        return false;
    }

    public String getPublicKeyByPath(String filePath) throws FileNotFoundException, IOException {

        String keyContent = RSAKey.get(filePath);
        StringBuilder strContent = new StringBuilder("");
        if (keyContent == null) {
            try {
                File file = new File(filePath);
                FileInputStream fin = new FileInputStream(file);
                int ch;
                while ((ch = fin.read()) != -1)
                    strContent.append((char) ch);
                fin.close();
                keyContent = strContent.toString();
                RSAKey.put(filePath, keyContent);
            } catch (FileNotFoundException e) {
            } catch (IOException e) {
            }
        }
        return keyContent;
    }

    public String getPrivateKeyByPath(String filePath) {

        StringBuilder strContent = new StringBuilder("");
        String keyContent = RSAKey.get(filePath);
        if (keyContent == null) {
            try {
                File file = new File(filePath);
                FileInputStream fin = new FileInputStream(file);
                int ch;
                while ((ch = fin.read()) != -1)
                    strContent.append((char) ch);
                fin.close();
                keyContent = strContent.toString();
                RSAKey.put(filePath, keyContent);
            } catch (FileNotFoundException e) {
            } catch (IOException e) {
            }
        }
        return keyContent;
    }

    public boolean resultVerifyData(String en, String publicKey, String privateKey) throws Exception {
        boolean result = false;

        if (!publicKey.equalsIgnoreCase("") && !privateKey.equalsIgnoreCase("")) {
            byte[] digitalSignature = signData(en.getBytes(), privateKey);
            boolean verified;

            verified = verifySignature(digitalSignature, en.getBytes(), publicKey);
            result = verified;
        } else {
            result = false;
        }

        return result;

    }

    public String decryptSessionKeyData(final String encrypted,String keyString) throws IOException, InvalidAlgorithmParameterException {
        final SecretKeySpec skeySpec=new SecretKeySpec(keyString.getBytes(),"AES");
        byte[] iv = new byte[16];
        IvParameterSpec ivspec = new IvParameterSpec(iv);
        try {
            final Cipher cipher=Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, skeySpec, ivspec);
            byte[] decodedValue = Base64.getDecoder().decode(encrypted);

            return new String(cipher.doFinal(decodedValue));
        }
        catch (  final InvalidKeyException e) {
            logger.info(String.valueOf(new StringBuilder("Decrypt app data catch exception | InvalidKeyException |").append(e)));
            return "";
        }
        catch (  final IllegalBlockSizeException e) {
            logger.info(String.valueOf(new StringBuilder("Decrypt app data catch exception | IllegalBlockSizeException |").append(e)));
            return "";
        }
        catch (  final BadPaddingException e) {
            logger.info(String.valueOf(new StringBuilder("Decrypt app data catch exception | BadPaddingException |").append(e)));
            return "";
        }
        catch (  final NoSuchAlgorithmException e) {
            logger.info(String.valueOf(new StringBuilder("Decrypt app data catch exception | NoSuchAlgorithmException |").append(e)));
            return "";
        }
        catch (  final NoSuchPaddingException e) {
            logger.info(String.valueOf(new StringBuilder("Decrypt app data catch exception | NoSuchPaddingException |").append(e)));
            return "";
        }
    }

    public String hash(String value, String iv) throws Exception {
        String ivValue = iv + value;
        String hashSha256 = hmacSha256(ivValue, KEY_GOTIT);
        return hashSha256;
    }
    public String hmacSha256(String value, String key){
        try {
            Mac sha256_HMAC = Mac.getInstance(HMAC_SHA256);
            SecretKeySpec secret_key = new SecretKeySpec(key.getBytes(), HMAC_SHA256);
            sha256_HMAC.init(secret_key);
            byte[] hash = sha256_HMAC.doFinal(value.getBytes());
            return bytesToHex(hash);
        } catch (Exception e) {
            return "";
        }
    }

    public byte[] randomIv() {
        byte[] randomByteArray = new byte[getIvSize()];
        new Random().nextBytes(randomByteArray);
        return randomByteArray;
    }

    private String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 0xFF;
            hexChars[j * 2] = HEX_ARRAY[v >>> 4];
            hexChars[j * 2 + 1] = HEX_ARRAY[v & 0x0F];
        }
        return new String(hexChars);
    }
    int getIvSize() {
        return 16;
    }

}
