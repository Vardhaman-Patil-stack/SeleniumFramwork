package com.qa.opencart.utils;

public class TimeUtil {
	
	private final static int DEFAULT_TIME = 500;
	private final static int DEFAULT_SHORT_TIME = 2000;
	private final static int DEFAULT_Medium_TIME = 5000;
	private final static int DEFAULT_Long_TIME = 10000;
	private final static int MAX_TIME = 15000;
	
	public static void applywiat(int waittime) {
		try {
			Thread.sleep(waittime * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void ShortTime() {
		try {
			Thread.sleep(DEFAULT_TIME);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void defaulttime() {
		try {
			Thread.sleep(DEFAULT_SHORT_TIME);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void mediumtime() {
		try {
			Thread.sleep(DEFAULT_Medium_TIME);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void longtime() {
		try {
			Thread.sleep(DEFAULT_Long_TIME);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void maxtime() {
		try {
			Thread.sleep(MAX_TIME);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	
	
	

	
	


}
