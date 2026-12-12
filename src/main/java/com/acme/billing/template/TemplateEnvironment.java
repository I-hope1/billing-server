package com.acme.billing.template;

/** 编译期环境：内层费率版本变化后需要让缓存失效。 */
public final class TemplateEnvironment {
	private static int    generation = 1;
	private static double innerRate  = 0.05;

	private TemplateEnvironment() {}

	public static int generation() { return generation; }

	public static double innerRate() { return innerRate; }

	public static void upgrade(double rate) {
		generation++;
		innerRate = rate;
	}
}
