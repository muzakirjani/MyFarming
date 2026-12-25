package com.farm.common;

import java.nio.charset.StandardCharsets;

public class HexConverterUtil {

	public static String textToHex(String text) {
		StringBuilder hex = new StringBuilder();
		byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
		for (byte b : bytes) {
			hex.append(String.format("%02x", b));
		}
		return hex.toString();
	}

	public static String hexToText(String hex) {
		StringBuilder text = new StringBuilder();
		for (int i = 0; i < hex.length(); i += 2) {
			String str = hex.substring(i, i + 2);
			text.append((char) Integer.parseInt(str, 16));
		}
		return text.toString();
	}

	public static String encrypt(String text, String password) {
		return textToHex(xorWithPassword(text, password));
	}

	public static String decrypt(String hex, String password) {
		String text = hexToText(hex);
		return xorWithPassword(text, password);
	}

	private static String xorWithPassword(String text, String password) {
		StringBuilder result = new StringBuilder();
		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);
			char p = password.charAt(i % password.length());
			result.append((char) (c ^ p));
		}
		return result.toString();
	}

	public static void main(String[] args) {
		String originalText = "Hello, World!";
		String password = "mypassword";

		// Encrypt
		String hex = encrypt(originalText, password);
		System.out.println("Hex: " + hex);

		// Decrypt
		String decryptedText = decrypt(hex, password);
		System.out.println("Decrypted: " + decryptedText);
	}
}
