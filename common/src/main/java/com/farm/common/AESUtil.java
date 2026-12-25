package com.farm.common;

import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class AESUtil {

	/* Private variable declaration */
	// private static final String SECRET_KEY = "123456789";
	private static final String SALTVALUE = "password123";

	/* Encryption Method */
	public static String encrypt(String strToEncrypt, String SECRET_KEY) {
		try {
			/* Declare a byte array. */
			byte[] iv = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0, 0, 0 };
			IvParameterSpec ivspec = new IvParameterSpec(iv);
			/* Create factory for secret keys. */
			SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
			/* PBEKeySpec class implements KeySpec interface. */
			KeySpec spec = new PBEKeySpec(SECRET_KEY.toCharArray(), SALTVALUE.getBytes(), 65536, 256);
			SecretKey tmp = factory.generateSecret(spec);
			SecretKeySpec secretKey = new SecretKeySpec(tmp.getEncoded(), "AES");
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivspec);
			/* Retruns encrypted value. */
			String enc = HexAndASCIIUtil
					.asciiToHex(Base64.getEncoder().encodeToString(cipher.doFinal(strToEncrypt.getBytes(StandardCharsets.UTF_8))));
			// System.out.println("Base64 encde:: " + enc);

			return enc;

		} catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | BadPaddingException
				| IllegalBlockSizeException | NoSuchPaddingException e) {
			System.out.println("Error occured during encryption: " + e.toString());
		}
		return null;
	}

	/* Decryption Method */
	public static String decrypt(String strToDecrypt, String SECRET_KEY) {
		String dec = null;
		try {
			/* Declare a byte array. */
			byte[] iv = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0, 0, 0 };
			IvParameterSpec ivspec = new IvParameterSpec(iv);
			/* Create factory for secret keys. */
			SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
			/* PBEKeySpec class implements KeySpec interface. */
			KeySpec spec = new PBEKeySpec(SECRET_KEY.toCharArray(), SALTVALUE.getBytes(), 65536, 256);
			SecretKey tmp = factory.generateSecret(spec);
			SecretKeySpec secretKey = new SecretKeySpec(tmp.getEncoded(), "AES");
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.DECRYPT_MODE, secretKey, ivspec);

			dec = new String(cipher.doFinal(Base64.getDecoder().decode(HexAndASCIIUtil.hexToASCII(strToDecrypt))));

		} catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | BadPaddingException
				| IllegalBlockSizeException | NoSuchPaddingException e) {
			System.out.println("Error occured during decryption: " + e.toString());
			dec = strToDecrypt;
		}
		return dec;
	}

	/* Driver Code */
	public static void main(String[] args) {

		String SECRET_KEY = "123456789";

		String encryptedval = "646b4c6461776552622b4c59376c4e6b4863586659304747456f326a6b36564f4c337a6e7535366e37646b4b5364316677312b754f4d5063465a71506c324f4a";
		/* Call the decrypt() method and store result of decryption. */
		String decryptedval = decrypt(encryptedval, SECRET_KEY);
		System.out.println("Decrypted value: " + decryptedval);
	}
}