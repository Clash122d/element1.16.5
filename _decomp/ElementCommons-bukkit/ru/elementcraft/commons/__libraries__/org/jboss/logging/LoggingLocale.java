// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.Locale;

class LoggingLocale
{
    private static final Locale LOCALE;
    
    static Locale getLocale() {
        return LoggingLocale.LOCALE;
    }
    
    private static Locale getDefaultLocale() {
        final String bcp47Tag = SecurityActions.getSystemProperty("ru.elementcraft.commons.__libraries__.org.jboss.logging.locale", "");
        if (bcp47Tag.trim().isEmpty()) {
            return Locale.getDefault();
        }
        return forLanguageTag(bcp47Tag);
    }
    
    private static Locale forLanguageTag(final String locale) {
        if ("en-CA".equalsIgnoreCase(locale)) {
            return Locale.CANADA;
        }
        if ("fr-CA".equalsIgnoreCase(locale)) {
            return Locale.CANADA_FRENCH;
        }
        if ("zh".equalsIgnoreCase(locale)) {
            return Locale.CHINESE;
        }
        if ("en".equalsIgnoreCase(locale)) {
            return Locale.ENGLISH;
        }
        if ("fr-FR".equalsIgnoreCase(locale)) {
            return Locale.FRANCE;
        }
        if ("fr".equalsIgnoreCase(locale)) {
            return Locale.FRENCH;
        }
        if ("de".equalsIgnoreCase(locale)) {
            return Locale.GERMAN;
        }
        if ("de-DE".equalsIgnoreCase(locale)) {
            return Locale.GERMANY;
        }
        if ("it".equalsIgnoreCase(locale)) {
            return Locale.ITALIAN;
        }
        if ("it-IT".equalsIgnoreCase(locale)) {
            return Locale.ITALY;
        }
        if ("ja-JP".equalsIgnoreCase(locale)) {
            return Locale.JAPAN;
        }
        if ("ja".equalsIgnoreCase(locale)) {
            return Locale.JAPANESE;
        }
        if ("ko-KR".equalsIgnoreCase(locale)) {
            return Locale.KOREA;
        }
        if ("ko".equalsIgnoreCase(locale)) {
            return Locale.KOREAN;
        }
        if ("zh-CN".equalsIgnoreCase(locale)) {
            return Locale.SIMPLIFIED_CHINESE;
        }
        if ("zh-TW".equalsIgnoreCase(locale)) {
            return Locale.TRADITIONAL_CHINESE;
        }
        if ("en-UK".equalsIgnoreCase(locale)) {
            return Locale.UK;
        }
        if ("en-US".equalsIgnoreCase(locale)) {
            return Locale.US;
        }
        final String[] parts = locale.split("-");
        final int len = parts.length;
        int index = 0;
        int count = 0;
        final String language = parts[index++];
        String region = "";
        String variant = "";
        while (index < len && count++ != 2 && isAlpha(parts[index], 3, 3)) {
            ++index;
        }
        if (index != len && isAlpha(parts[index], 4, 4)) {
            ++index;
        }
        if (index != len && (isAlpha(parts[index], 2, 2) || isNumeric(parts[index], 3, 3))) {
            region = parts[index++];
        }
        if (index != len && isAlphaOrNumeric(parts[index], 5, 8)) {
            variant = parts[index];
        }
        return new Locale(language, region, variant);
    }
    
    private static boolean isAlpha(final String value, final int minLen, final int maxLen) {
        final int len = value.length();
        if (len < minLen || len > maxLen) {
            return false;
        }
        for (int i = 0; i < len; ++i) {
            if (!Character.isLetter(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean isNumeric(final String value, final int minLen, final int maxLen) {
        final int len = value.length();
        if (len < minLen || len > maxLen) {
            return false;
        }
        for (int i = 0; i < len; ++i) {
            if (!Character.isDigit(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean isAlphaOrNumeric(final String value, final int minLen, final int maxLen) {
        final int len = value.length();
        if (len < minLen || len > maxLen) {
            return false;
        }
        for (int i = 0; i < len; ++i) {
            if (!Character.isLetterOrDigit(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    static {
        LOCALE = getDefaultLocale();
    }
}
