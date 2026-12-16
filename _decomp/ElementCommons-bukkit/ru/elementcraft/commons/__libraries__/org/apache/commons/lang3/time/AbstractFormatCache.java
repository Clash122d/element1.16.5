// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.time;

import java.util.Arrays;
import java.util.Objects;
import java.util.TimeZone;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.LocaleUtils;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.text.Format;

abstract class AbstractFormatCache<F extends Format>
{
    static final int NONE = -1;
    private static final ConcurrentMap<ArrayKey, String> cDateTimeInstanceCache;
    private final ConcurrentMap<ArrayKey, F> cInstanceCache;
    
    AbstractFormatCache() {
        this.cInstanceCache = new ConcurrentHashMap<ArrayKey, F>(7);
    }
    
    static String getPatternForStyle(final Integer dateStyle, final Integer timeStyle, final Locale locale) {
        final Locale safeLocale = LocaleUtils.toLocale(locale);
        final ArrayKey key = new ArrayKey(new Object[] { dateStyle, timeStyle, safeLocale });
        return AbstractFormatCache.cDateTimeInstanceCache.computeIfAbsent(key, k -> {
            try {
                DateFormat formatter;
                if (dateStyle == null) {
                    formatter = DateFormat.getTimeInstance(timeStyle, safeLocale);
                }
                else if (timeStyle == null) {
                    formatter = DateFormat.getDateInstance(dateStyle, safeLocale);
                }
                else {
                    formatter = DateFormat.getDateTimeInstance(dateStyle, timeStyle, safeLocale);
                }
                return ((SimpleDateFormat)formatter).toPattern();
            }
            catch (final ClassCastException ex) {
                new IllegalArgumentException("No date time pattern for locale: " + safeLocale);
                throw;
            }
        });
    }
    
    protected abstract F createInstance(final String p0, final TimeZone p1, final Locale p2);
    
    F getDateInstance(final int dateStyle, final TimeZone timeZone, final Locale locale) {
        return this.getDateTimeInstance(dateStyle, null, timeZone, locale);
    }
    
    F getDateTimeInstance(final int dateStyle, final int timeStyle, final TimeZone timeZone, final Locale locale) {
        return this.getDateTimeInstance(Integer.valueOf(dateStyle), Integer.valueOf(timeStyle), timeZone, locale);
    }
    
    private F getDateTimeInstance(final Integer dateStyle, final Integer timeStyle, final TimeZone timeZone, Locale locale) {
        locale = LocaleUtils.toLocale(locale);
        final String pattern = getPatternForStyle(dateStyle, timeStyle, locale);
        return this.getInstance(pattern, timeZone, locale);
    }
    
    public F getInstance() {
        return this.getDateTimeInstance(3, 3, TimeZone.getDefault(), Locale.getDefault());
    }
    
    public F getInstance(final String pattern, final TimeZone timeZone, final Locale locale) {
        Objects.requireNonNull(pattern, "pattern");
        final TimeZone actualTimeZone = TimeZones.toTimeZone(timeZone);
        final Locale actualLocale = LocaleUtils.toLocale(locale);
        final ArrayKey key = new ArrayKey(new Object[] { pattern, actualTimeZone, actualLocale });
        return this.cInstanceCache.computeIfAbsent(key, k -> this.createInstance(pattern, actualTimeZone, actualLocale));
    }
    
    F getTimeInstance(final int timeStyle, final TimeZone timeZone, final Locale locale) {
        return this.getDateTimeInstance(null, timeStyle, timeZone, locale);
    }
    
    static {
        cDateTimeInstanceCache = new ConcurrentHashMap<ArrayKey, String>(7);
    }
    
    private static final class ArrayKey
    {
        private final Object[] keys;
        private final int hashCode;
        
        private static int computeHashCode(final Object[] keys) {
            final int prime = 31;
            int result = 1;
            result = 31 * result + Arrays.hashCode(keys);
            return result;
        }
        
        ArrayKey(final Object... keys) {
            this.keys = keys;
            this.hashCode = computeHashCode(keys);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (this.getClass() != obj.getClass()) {
                return false;
            }
            final ArrayKey other = (ArrayKey)obj;
            return Arrays.deepEquals(this.keys, other.keys);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
}
