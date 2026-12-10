package com.api.constant;

public enum Waranty_Status {

	IN_WARANTY(1), OUT_WARANTY(2);

	int code;

	private Waranty_Status(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

}
