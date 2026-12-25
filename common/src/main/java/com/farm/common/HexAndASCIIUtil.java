package com.farm.common;

public class HexAndASCIIUtil {

	public static void main(String[] args) {

		String demoString = "//howtodoinjava.com";
		System.out.println("Original String: " + demoString);

		String hexEquivalent = asciiToHex(demoString);
		System.out.println("Hex String: " + hexEquivalent);

		String asciiEquivalent = hexToASCII(hexEquivalent);
		System.out.println("Ascii String: " + asciiEquivalent);
	}

	public static String asciiToHex(String asciiValue) {
		char[] chars = asciiValue.toCharArray();
		StringBuffer hex = new StringBuffer();
		for (int i = 0; i < chars.length; i++) {
			hex.append(Integer.toHexString((int) chars[i]));
		}
		return hex.toString();
	}

	public static String hexToASCII(String hexValue) {
		StringBuilder output = new StringBuilder("");
		for (int i = 0; i < hexValue.length(); i += 2) {
			String str = hexValue.substring(i, i + 2);
			output.append((char) Integer.parseInt(str, 16));
		}
		return output.toString();
	}
}
