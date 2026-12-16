// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import java.util.Comparator;

public class CompareModeIcu4J extends CompareMode
{
    private final Comparator<String> collator;
    private volatile CompareModeIcu4J caseInsensitive;
    
    protected CompareModeIcu4J(final String s, final int n) {
        super(s, n);
        this.collator = getIcu4jCollator(s, n);
    }
    
    @Override
    public int compareString(final String s, final String s2, final boolean b) {
        if (b && this.getStrength() > 1) {
            CompareModeIcu4J caseInsensitive = this.caseInsensitive;
            if (caseInsensitive == null) {
                caseInsensitive = (this.caseInsensitive = new CompareModeIcu4J(this.getName(), 1));
            }
            return caseInsensitive.compareString(s, s2, false);
        }
        return this.collator.compare(s, s2);
    }
    
    @Override
    public boolean equalsChars(final String s, final int beginIndex, final String s2, final int beginIndex2, final boolean b) {
        return this.compareString(s.substring(beginIndex, beginIndex + 1), s2.substring(beginIndex2, beginIndex2 + 1), b) == 0;
    }
    
    private static Comparator<String> getIcu4jCollator(final String s, final int i) {
        try {
            Comparator obj = null;
            final Class<Object> loadUserClass = JdbcUtils.loadUserClass("com.ibm.icu.text.Collator");
            final Method method = loadUserClass.getMethod("getInstance", Locale.class);
            final int length = s.length();
            if (length == 2) {
                final Locale locale = new Locale(StringUtils.toLowerEnglish(s), "");
                if (CompareMode.compareLocaleNames(locale, s)) {
                    obj = (Comparator)method.invoke(null, locale);
                }
            }
            else if (length == 5) {
                final int index = s.indexOf(95);
                if (index >= 0) {
                    final Locale locale2 = new Locale(StringUtils.toLowerEnglish(s.substring(0, index)), s.substring(index + 1));
                    if (CompareMode.compareLocaleNames(locale2, s)) {
                        obj = (Comparator)method.invoke(null, locale2);
                    }
                }
            }
            if (obj == null) {
                for (final Locale locale3 : (Locale[])loadUserClass.getMethod("getAvailableLocales", (Class[])new Class[0]).invoke(null, new Object[0])) {
                    if (CompareMode.compareLocaleNames(locale3, s)) {
                        obj = (Comparator)method.invoke(null, locale3);
                        break;
                    }
                }
            }
            if (obj == null) {
                throw DbException.getInvalidValueException("collator", s);
            }
            loadUserClass.getMethod("setStrength", Integer.TYPE).invoke(obj, i);
            return obj;
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
    }
}
