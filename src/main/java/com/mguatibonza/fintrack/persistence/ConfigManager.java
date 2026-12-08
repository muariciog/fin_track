package com.mguatibonza.fintrack.persistence;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class ConfigManager {
    private static final String CONFIG_PATH = "config/config.properties";
    private static final String LANGUAGE_PATH = "languages/language";

    private static void ensureConfigFile() {
        File file = new File(CONFIG_PATH);
        if (file.exists()) {
            return;
        }
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String readConfigLanguage() {
        String result;
        Properties properties = new Properties();
        ensureConfigFile();
        try (FileReader reader = new FileReader(CONFIG_PATH)) {
            properties.load(reader);
            result = properties.getProperty("language", "");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public static void writeConfig(String language) {
        Properties properties = new Properties();
        ensureConfigFile();
        try (FileWriter writer = new FileWriter(CONFIG_PATH)) {
            properties.setProperty("language", language);
            properties.store(writer, null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static HashMap<String, String> readSelectedLanguage(Locale locale) {
        ResourceBundle languageBundle = PropertyResourceBundle.getBundle(LANGUAGE_PATH, locale);
        HashMap<String, String> result = new HashMap<>();
        for (String key : languageBundle.keySet()) {
            result.put(key, languageBundle.getString(key));
        }
        return result;
    }

    public static String readKey(String key, Locale locale) {
        ResourceBundle languageBundle = PropertyResourceBundle.getBundle(LANGUAGE_PATH, locale);
        return languageBundle.getString(key);
    }
}
