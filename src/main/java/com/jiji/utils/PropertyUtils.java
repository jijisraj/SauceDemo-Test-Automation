package com.jiji.utils;

import java.io.InputStream;
import java.util.Properties;

public class PropertyUtils {
	private static Properties prop=new Properties();
	static {
		try {
			InputStream fis=PropertyUtils.class.getClassLoader().getResourceAsStream("config.properties");
			if(fis==null) {
				throw new RuntimeException("config.properties not found on classpath");
			}
			prop.load(fis);
		}catch(Exception e) {
			throw new RuntimeException("Failed to load config.properties",e);
		}
	}
private PropertyUtils() {}
	
	public static String get(String key) {
		return prop.getProperty(key);
	}
}
