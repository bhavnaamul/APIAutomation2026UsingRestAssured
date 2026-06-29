package com.base.api;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
	private static Properties properties;

	static {

		properties = new Properties();

		try {

			InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties");

			properties.load(input);

		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public static String getBaseUrl() {

		return properties.getProperty("base.url");
	}
}
