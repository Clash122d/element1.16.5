// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.text.Collator;
import java.util.Objects;
import java.util.Locale;
import java.util.Comparator;

public class CompareMode implements Comparator<Value>
{
    public static final String OFF = "OFF";
    public static final String DEFAULT = "DEFAULT_";
    public static final String ICU4J = "ICU4J_";
    public static final String CHARSET = "CHARSET_";
    private static Locale[] LOCALES;
    private static volatile CompareMode lastUsed;
    private static final boolean CAN_USE_ICU4J;
    private final String name;
    private final int strength;
    
    protected CompareMode(final String name, final int strength) {
        this.name = name;
        this.strength = strength;
    }
    
    public static CompareMode getInstance(String b, final int n) {
        final CompareMode lastUsed = CompareMode.lastUsed;
        if (lastUsed != null && Objects.equals(lastUsed.name, b) && lastUsed.strength == n) {
            return lastUsed;
        }
        CompareMode lastUsed2;
        if (b == null || b.equals("OFF")) {
            lastUsed2 = new CompareMode(b, n);
        }
        else {
            boolean b2;
            if (b.startsWith("ICU4J_")) {
                b2 = true;
                b = b.substring("ICU4J_".length());
            }
            else if (b.startsWith("DEFAULT_")) {
                b2 = false;
                b = b.substring("DEFAULT_".length());
            }
            else {
                b2 = (!b.startsWith("CHARSET_") && CompareMode.CAN_USE_ICU4J);
            }
            if (b2) {
                lastUsed2 = new CompareModeIcu4J(b, n);
            }
            else {
                lastUsed2 = new CompareModeDefault(b, n);
            }
        }
        return CompareMode.lastUsed = lastUsed2;
    }
    
    public static Locale[] getCollationLocales(final boolean b) {
        Locale[] locales = CompareMode.LOCALES;
        if (locales == null && !b) {
            locales = (CompareMode.LOCALES = Collator.getAvailableLocales());
        }
        return locales;
    }
    
    public boolean equalsChars(final String s, final int index, final String s2, final int index2, final boolean b) {
        final char char1 = s.charAt(index);
        final char char2 = s2.charAt(index2);
        return char1 == char2 || (b && (Character.toUpperCase(char1) == Character.toUpperCase(char2) || Character.toLowerCase(char1) == Character.toLowerCase(char2)));
    }
    
    public int compareString(final String s, final String s2, final boolean b) {
        if (b) {
            return s.compareToIgnoreCase(s2);
        }
        return s.compareTo(s2);
    }
    
    public static String getName(final Locale locale) {
        final Locale english = Locale.ENGLISH;
        return StringUtils.toUpperEnglish((locale.getDisplayLanguage(english) + ' ' + locale.getDisplayCountry(english) + ' ' + locale.getVariant()).trim().replace(' ', '_'));
    }
    
    static boolean compareLocaleNames(final Locale locale, final String s) {
        return s.equalsIgnoreCase(locale.toString()) || s.equalsIgnoreCase(locale.toLanguageTag()) || s.equalsIgnoreCase(getName(locale));
    }
    
    public static Collator getCollator(String languageTag) {
        Collator collator = null;
        if (languageTag.startsWith("ICU4J_")) {
            languageTag = languageTag.substring("ICU4J_".length());
        }
        else if (languageTag.startsWith("DEFAULT_")) {
            languageTag = languageTag.substring("DEFAULT_".length());
        }
        else if (languageTag.startsWith("CHARSET_")) {
            return new CharsetCollator(Charset.forName(languageTag.substring("CHARSET_".length())));
        }
        final int length = languageTag.length();
        if (length == 2) {
            final Locale desiredLocale = new Locale(StringUtils.toLowerEnglish(languageTag), "");
            if (compareLocaleNames(desiredLocale, languageTag)) {
                collator = Collator.getInstance(desiredLocale);
            }
        }
        else if (length == 5) {
            final int index = languageTag.indexOf(95);
            if (index >= 0) {
                final Locale desiredLocale2 = new Locale(StringUtils.toLowerEnglish(languageTag.substring(0, index)), languageTag.substring(index + 1));
                if (compareLocaleNames(desiredLocale2, languageTag)) {
                    collator = Collator.getInstance(desiredLocale2);
                }
            }
        }
        else if (languageTag.indexOf(45) > 0) {
            final Locale forLanguageTag = Locale.forLanguageTag(languageTag);
            if (!forLanguageTag.getLanguage().isEmpty()) {
                return Collator.getInstance(forLanguageTag);
            }
        }
        if (collator == null) {
            for (final Locale desiredLocale3 : getCollationLocales(false)) {
                if (compareLocaleNames(desiredLocale3, languageTag)) {
                    collator = Collator.getInstance(desiredLocale3);
                    break;
                }
            }
        }
        return collator;
    }
    
    public String getName() {
        return (this.name == null) ? "OFF" : this.name;
    }
    
    public int getStrength() {
        return this.strength;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CompareMode)) {
            return false;
        }
        final CompareMode compareMode = (CompareMode)o;
        return this.getName().equals(compareMode.getName()) && this.strength == compareMode.strength;
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * 1 + this.getName().hashCode()) + this.strength;
    }
    
    @Override
    public int compare(final Value value, final Value value2) {
        return value.compareTo(value2, null, this);
    }
    
    static {
        boolean can_USE_ICU4J = false;
        try {
            Class.forName("com.ibm.icu.text.Collator");
            can_USE_ICU4J = true;
        }
        catch (final Exception ex) {}
        CAN_USE_ICU4J = can_USE_ICU4J;
    }
}
