package com.farm.common;

import java.lang.reflect.Field;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.farm.common.constants.CommonContants;

public class CommonUtil implements CommonContants {

	public static boolean isEmptyOrNull(String str) {
		// return (null == str || str.isBlank());
		return StringUtils.isBlank(str);
	}

	public static Map<String, String> printFieldNamesAndValues(Object obj) {

		Map<String, String> map = new LinkedHashMap<>();
		Class<?> objClass = obj.getClass();
		Field[] fields = objClass.getDeclaredFields();

		for (Field field : fields) {
			field.setAccessible(true); // Allow access to private fields
			try {
				String name = field.getName();
				String value = String.valueOf(field.get(obj));
				map.put(name, value);
				System.out.println(name + ": " + value);
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			}
		}

		return map;
	}

	public static String formatId(String id) {

		return id.trim().replace(SPACE, EMPTY).toUpperCase();
	}

	public static String forwardJsp(String id) {

		String jspPage = "summary";
		String[] arr = id.split(UNDER_SQUARE, 2);
		if (arr.length > 1) {
			jspPage = arr[1];
		}
		return jspPage.replace(UNDER_SQUARE, EMPTY).toLowerCase();
	}

	public static LocalDate getStringToDate(String dateString, String dateFormat) {

		return LocalDate.parse(dateString, DateTimeFormatter.ofPattern(dateFormat));
	}

	public static String getDateToString(LocalDate date, String dateFormat) throws ParseException {

		String dateStr = EMPTY;
		if (date != null) {
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern(dateFormat);
			dateStr = dtf.format(date);
		}
		return dateStr;
	}

	public static String formatDate(String dateString, String sourceFormat, String destFormat) throws ParseException {

		String strDate = "";
		// sourceFormat = "dd MMM yyyy HH:mm:ss";
		// destFormat = "dd-MM-yyyy hh:mm:ss aa";
		Date date = new SimpleDateFormat(sourceFormat).parse(dateString);
		SimpleDateFormat format = new SimpleDateFormat(destFormat);
		strDate = format.format(date);
		return strDate;
	}

	public static String setDateTo(int days, String dtFormat) {

		DateFormat dateFormat = new SimpleDateFormat(dtFormat);
		Date dt = new Date();
		Calendar c = Calendar.getInstance();
		c.setTime(dt);
		c.add(Calendar.DATE, days);
		dt = c.getTime();

		return dateFormat.format(dt);
	}

	/**
	 * Morning 5 am to 12 pm (noon)
	 * 
	 * Afternoon 12 pm to 5 pm.
	 * 
	 * Evening 5 pm to 8 pm.
	 * 
	 * Night 8 pm to 5 am.
	 * 
	 * @return
	 */
	public static String getPartOdDay() {

		java.sql.Timestamp date = new java.sql.Timestamp(new java.util.Date().getTime());
		SimpleDateFormat format = new SimpleDateFormat("HH");
		DecimalFormat df = new DecimalFormat("#.00");
		float hour = Float.parseFloat(format.format(date));
		hour = (float) (hour == 0.0 ? 1.0 : hour);
		float div = Float.parseFloat(df.format(24 / hour));
		String msg = "";
		if (div >= 6.0f) {
			msg = "N"; // "Good Night";
		} else if (div > 2.0f) {
			msg = "M"; // "Good Morning";
		} else if (div >= 1.5f) {
			msg = "A"; // "Good Afternoon";
		} else if (div > 1.2f) {
			msg = "E"; // "Good Evening";
		} else {
			msg = "N"; // "Good Night";
		}
		// System.out.println(msg);

		return msg;
	}

	public static String convertToCamelCase(String value) {

		String[] words = value.split("[\\W_]+");

		StringBuilder builder = new StringBuilder();
		for (int i = 0; i < words.length; i++) {
			String word = words[i];
			word = word.isEmpty() ? word : Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase();
			builder.append(word).append(" ");
		}
		return builder.toString();

	}

	public static String maskValue(String value, int chars) {
		String mask = value;
		try {
			if (value.length() >= chars) {
				int i = value.length() - chars;
				mask = StringUtils.repeat("x", i) + value.substring(value.length() - chars);
			}
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		}

		return mask;
	}

	public static String getEncryptedData(String uid, String name, String secretKey) {

		String param = uid + DOUBLE_UNDER_SQUARE + name;
		return HexConverterUtil.encrypt(param, secretKey);
	}
	
	public static String getEncryptedData(String uid, String secretKey) {

		String param = uid;
		return HexConverterUtil.encrypt(param, secretKey);
	}

	public static Map<String, String> getDecryptedData(String ecryptedData, String secretKey) {

		Map<String, String> map = new HashMap<>();
		String val1 = EMPTY;
		String val2 = EMPTY;
		String pathVariable = HexConverterUtil.decrypt(ecryptedData, secretKey);
		if (pathVariable.contains(DOUBLE_UNDER_SQUARE)) {
			String[] arr = pathVariable.split(DOUBLE_UNDER_SQUARE);
			val1 = arr[0];
			val2 = arr[1];
		} else {
			val1 = pathVariable;
		}

		map.put(VAL1, val1);
		map.put(VAL2, val2);

		return map;
	}

	public static void main(String[] args) throws ParseException {
		System.out.println("DATE: " + getStringToDate("15-06-2024", "dd-MM-yyyy"));
	}
}
