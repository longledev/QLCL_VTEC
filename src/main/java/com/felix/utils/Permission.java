package com.felix.utils;

public enum Permission {
	ADD(1),
	EDIT(2),
	DELETE(4),
	VIEW(8);
	private int value;
	private Permission(int value) {
		this.value = value;
	}
	public int getValue() {
		return value;
	}
	
}
