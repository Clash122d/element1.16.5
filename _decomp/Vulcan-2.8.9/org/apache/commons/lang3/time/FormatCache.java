// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.time;

import java.util.Arrays;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.Validate;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.text.Format;

abstract class FormatCache<F extends Format>
{
    static final int NONE = -1;
    private final ConcurrentMap<ArrayKey, F> cInstanceCache;
    private static final ConcurrentMap<ArrayKey, String> cDateTimeInstanceCache;
    
    FormatCache() {
        this.cInstanceCache = new ConcurrentHashMap<ArrayKey, F>(7);
    }
    
    public F getInstance() {
        return this.getDateTimeInstance(3, 3, TimeZone.getDefault(), Locale.getDefault());
    }
    
    public F getInstance(final String s, TimeZone default1, Locale locale) {
        Validate.notNull(s, "pattern", new Object[0]);
        if (default1 == null) {
            default1 = TimeZone.getDefault();
        }
        locale = LocaleUtils.toLocale(locale);
        final ArrayKey arrayKey = new ArrayKey(new Object[] { s, default1, locale });
        Format instance = this.cInstanceCache.get(arrayKey);
        if (instance == null) {
            instance = this.createInstance(s, default1, locale);
            final Format format = this.cInstanceCache.putIfAbsent(arrayKey, (F)instance);
            if (format != null) {
                instance = format;
            }
        }
        return (F)instance;
    }
    
    protected abstract F createInstance(final String p0, final TimeZone p1, final Locale p2);
    
    private F getDateTimeInstance(final Integer n, final Integer n2, final TimeZone timeZone, Locale locale) {
        locale = LocaleUtils.toLocale(locale);
        return this.getInstance(getPatternForStyle(n, n2, locale), timeZone, locale);
    }
    
    F getDateTimeInstance(final int i, final int j, final TimeZone timeZone, final Locale locale) {
        return this.getDateTimeInstance(Integer.valueOf(i), Integer.valueOf(j), timeZone, locale);
    }
    
    F getDateInstance(final int i, final TimeZone timeZone, final Locale locale) {
        return this.getDateTimeInstance(i, null, timeZone, locale);
    }
    
    F getTimeInstance(final int i, final TimeZone timeZone, final Locale locale) {
        return this.getDateTimeInstance(null, i, timeZone, locale);
    }
    
    static String getPatternForStyle(final Integer n, final Integer n2, final Locale locale) {
        final Locale locale2 = LocaleUtils.toLocale(locale);
        final ArrayKey arrayKey = new ArrayKey(new Object[] { n, n2, locale2 });
        String pattern = FormatCache.cDateTimeInstanceCache.get(arrayKey);
        if (pattern == null) {
            try {
                DateFormat dateFormat;
                if (n == null) {
                    dateFormat = DateFormat.getTimeInstance(n2, locale2);
                }
                else if (n2 == null) {
                    dateFormat = DateFormat.getDateInstance(n, locale2);
                }
                else {
                    dateFormat = DateFormat.getDateTimeInstance(n, n2, locale2);
                }
                pattern = ((SimpleDateFormat)dateFormat).toPattern();
                final String s = FormatCache.cDateTimeInstanceCache.putIfAbsent(arrayKey, pattern);
                if (s != null) {
                    pattern = s;
                }
            }
            catch (final ClassCastException ex) {
                throw new IllegalArgumentException("No date time pattern for locale: " + locale2);
            }
        }
        return pattern;
    }
    
    static {
        cDateTimeInstanceCache = new ConcurrentHashMap<ArrayKey, String>(7);
    }
    
    private static final class ArrayKey
    {
        private final Object[] keys;
        private final int hashCode;
        
        private static int computeHashCode(final Object[] a) {
            return 31 * 1 + Arrays.hashCode(a);
        }
        
        ArrayKey(final Object... keys) {
            this.keys = keys;
            this.hashCode = computeHashCode(keys);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
        
        @Override
        public boolean equals(final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && Arrays.deepEquals(this.keys, ((ArrayKey)o).keys));
        }
    }
}
