// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.util;

import java.util.Scanner;
import java.net.URL;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.serializeddata.DataStorage;
import java.util.HashMap;

public class Lang
{
    public static final Lang instance;
    private final HashMap<String, String> languageMap;
    private String negativePrefix;
    private String positivePrefix;
    @Inject
    private DataStorage dataStorage;
    @Inject
    private InfoLogger infoLogger;
    public static final String DEFAULT_LANG = "en_GB";
    
    public Lang() {
        this.languageMap = new HashMap<String, String>();
    }
    
    public static void loadLanguage(final String fileName) {
        if (!"en_GB".equals(fileName)) {
            Lang.instance.injectTranslations("en_GB");
        }
        Lang.instance.injectTranslations(fileName);
        Lang.instance.negativePrefix = translate("messageprefix.negative");
        Lang.instance.positivePrefix = translate("messageprefix.positive");
    }
    
    public static String getNegativePrefix() {
        return Lang.instance.negativePrefix;
    }
    
    public static String getPositivePrefix() {
        return Lang.instance.positivePrefix;
    }
    
    public static String translate(final String s) {
        if (Lang.instance.languageMap.containsKey(s)) {
            String translation = Lang.instance.languageMap.get(s);
            translation = convertColors(translation);
            return translation;
        }
        return s;
    }
    
    public static String convertColors(final String s) {
        return s.replaceAll("&#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])", "&x&$1&$2&$3&$4&$5&$6").replaceAll("&([0-9a-fA-Fdwrk-ox#])", "§$1");
    }
    
    public static String translateInsertVariables(final String s, final Object... args) {
        String translation = translate(s);
        for (int i = 1; i <= args.length; ++i) {
            translation = translation.replaceAll("%" + i + "\\$s", args[i - 1].toString());
        }
        return translation;
    }
    
    public Map<String, String> getLanguageMap(final String fileName) {
        final InputStream stream = this.dataStorage.loadResource("lang/" + fileName + ".lang");
        if (stream != null) {
            return parseLang(stream);
        }
        return Collections.emptyMap();
    }
    
    public Map<String, String> getInternalLanguageMap(final String fileName) {
        final InputStream stream = this.getClass().getClassLoader().getResourceAsStream("lang/" + fileName + ".lang");
        if (stream != null) {
            return parseLang(stream);
        }
        return Collections.emptyMap();
    }
    
    public static int textLength(final String text) {
        int length = 0;
        for (int i = 0; i < text.length(); ++i) {
            final char c = text.charAt(i);
            if (c == '§') {
                ++i;
            }
            else {
                ++length;
            }
        }
        return length;
    }
    
    public static String centeredTitle(final String title) {
        final int titleLength = 54 - textLength(title);
        final int eachSide = titleLength / 2;
        return "§e" + "=".repeat(eachSide) + " " + title + " §e" + "=".repeat(eachSide);
    }
    
    private void injectTranslations(final String fileName) {
        try {
            final URL url = Lang.instance.getClass().getClassLoader().getResource("lang/" + fileName + ".lang");
            if (url != null) {
                final Map<String, String> initialMap = parseLang(url.openStream());
                Lang.instance.languageMap.putAll(initialMap);
            }
            else {
                this.infoLogger.warning("Could not load " + fileName + ".lang from within Advanced Portals as it doesn't exist.");
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
            this.infoLogger.warning("Could not load " + fileName + ".lang from within Advanced Portals.");
        }
        final Map<String, String> newLangMap = this.getLanguageMap(fileName);
        Lang.instance.languageMap.putAll(newLangMap);
    }
    
    public static Map<String, String> parseLang(final InputStream inputStream) {
        final Scanner scanner = new Scanner(inputStream, "UTF-8");
        String line = getNextLine(scanner);
        final HashMap<String, String> newMap = new HashMap<String, String>();
        while (line != null) {
            if (!line.startsWith("#") && line.indexOf(61) > -1) {
                final int split = line.indexOf(61);
                final String key = line.substring(0, split);
                final String value = line.substring(split + 1);
                newMap.put(key, value);
            }
            line = getNextLine(scanner);
        }
        try {
            inputStream.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return newMap;
    }
    
    private static String getNextLine(final Scanner scanner) {
        if (scanner.hasNextLine()) {
            return scanner.nextLine();
        }
        return null;
    }
    
    static {
        instance = new Lang();
    }
}
