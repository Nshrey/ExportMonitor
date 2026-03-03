package com.monitor.export.config;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static final Properties PROPERTIES = new Properties();

    static {
        boolean loaded = false;

        // 1️⃣ Try external config (same directory as JAR)
        try (InputStream fis = new FileInputStream("config.properties")) {
            PROPERTIES.load(fis);
            loaded = true;
            System.out.println("Loaded external config.properties");
        } catch (Exception ignored) {
            // ignore and try classpath
        }

        // 2️⃣ Fallback to classpath config
        if (!loaded) {
            try (InputStream is = ConfigLoader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties")) {

                if (is == null) {
                    throw new RuntimeException("config.properties not found externally or in classpath");
                }

                PROPERTIES.load(is);
                System.out.println("Loaded internal config.properties");

            } catch (Exception e) {
                throw new RuntimeException("Failed to load config.properties", e);
            }
        }
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }
}
