package com.farm.common;

public enum DayPartEnum {

	M("Good Morning"), A("Good Afternoon"), E("Good Evening"), N("Good Night");

	private String action;

	DayPartEnum(String action) {
		this.action = action;
	}

	public String getAction() {
		return this.action;
	}

	public static String getValue(String key) {

		String value = "";
		DayPartEnum[] actions = DayPartEnum.values();
		for (DayPartEnum action : actions) {
			if (action.name().equals(key)) {
				value = action.getAction();
				break;
			}
		}
		return value;
	}

	public static void main(String[] args) {
		// System.out.println(DayPartEnum.M.getAction());
		// System.out.println(getValue("N"));
		System.out.println(getValue("N"));
	}
}
