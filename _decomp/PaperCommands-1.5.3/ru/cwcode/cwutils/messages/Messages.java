// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.messages;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Locale;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

public class Messages<MessageInheritor extends Message>
{
    private static final HashSet<String> locales;
    private static String default_locale;
    private final HashMap<String, MessageInheritor> messages;
    private final MessageInheritor defaultMessage;
    
    public Messages(String locale, final MessageInheritor defaultMessage) {
        this.messages = new HashMap<String, MessageInheritor>();
        this.defaultMessage = defaultMessage;
        locale = formatLocale(locale);
        this.messages.put(locale, defaultMessage);
    }
    
    public Messages(final MessageInheritor defaultMessage) {
        this(getDefaultLocale(), defaultMessage);
    }
    
    public static HashSet<String> getAvailableLocales() {
        return Messages.locales;
    }
    
    public static boolean isAvailableLocale(final String locale) {
        return Messages.locales.contains(locale.toLowerCase());
    }
    
    public static String formatLocale(String locale) {
        if (!isAvailableLocale(locale)) {
            locale = Messages.default_locale;
        }
        return locale;
    }
    
    public static String getDefaultLocale() {
        return Messages.default_locale;
    }
    
    public static boolean setDefaultLocale(final String locale) {
        if (isAvailableLocale(locale)) {
            Messages.default_locale = locale;
            return true;
        }
        return false;
    }
    
    public Messages add(String locale, final MessageInheritor message) {
        locale = formatLocale(locale);
        this.messages.put(locale, message);
        return this;
    }
    
    public Messages add(final MessageInheritor message) {
        return this.add(getDefaultLocale(), message);
    }
    
    public MessageInheritor get(final String locale) {
        return this.messages.getOrDefault(locale.toLowerCase(), this.defaultMessage);
    }
    
    public MessageInheritor get() {
        return this.get(getDefaultLocale());
    }
    
    static {
        locales = new HashSet<String>((Collection<? extends String>)Arrays.stream(Locale.getAvailableLocales()).map((Function<? super Locale, ?>)Locale::toString).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        Messages.default_locale = "en";
    }
}
