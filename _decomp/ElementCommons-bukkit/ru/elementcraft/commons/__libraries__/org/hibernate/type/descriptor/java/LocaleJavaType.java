// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Comparator;
import java.util.Locale;

public class LocaleJavaType extends AbstractClassJavaType<Locale>
{
    public static final LocaleJavaType INSTANCE;
    
    public LocaleJavaType() {
        super(Locale.class, ImmutableMutabilityPlan.instance(), LocaleComparator.INSTANCE);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Locale value) {
        return value.toString();
    }
    
    @Override
    public Locale fromString(final CharSequence sequence) {
        if (sequence == null) {
            return null;
        }
        String string = sequence.toString();
        if (string.isEmpty()) {
            return Locale.ROOT;
        }
        boolean separatorFound = false;
        int position = 0;
        final char[] chars = string.toCharArray();
        for (int i = 0; i < chars.length; ++i) {
            if (chars[i] == '_') {
                if (!separatorFound) {
                    string = new String(chars, position, i - position);
                    position = i + 1;
                    separatorFound = true;
                }
                else {
                    if (chars.length > i + 1) {
                        return new Locale(string, new String(chars, position, i - position), new String(chars, i + 1, chars.length - i - 1));
                    }
                    return new Locale(string, new String(chars, position, i - position), "");
                }
            }
        }
        if (!separatorFound) {
            return new Locale(string);
        }
        return new Locale(string, new String(chars, position, chars.length - position));
    }
    
    @Override
    public <X> X unwrap(final Locale value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Locale.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)value.toString();
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Locale wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Locale) {
            return (Locale)value;
        }
        if (value instanceof CharSequence) {
            return this.fromString((CharSequence)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new LocaleJavaType();
    }
    
    public static class LocaleComparator implements Comparator<Locale>
    {
        public static final LocaleComparator INSTANCE;
        
        @Override
        public int compare(final Locale o1, final Locale o2) {
            return o1.toString().compareTo(o2.toString());
        }
        
        static {
            INSTANCE = new LocaleComparator();
        }
    }
}
