package com.acme.billing.config;

/** 配置键：名字 + 声明类型。 */
public record ConfigKey<T>(String name, Class<T> type) {
}
