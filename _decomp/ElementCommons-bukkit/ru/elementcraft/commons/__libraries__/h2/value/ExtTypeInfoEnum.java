// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.util.Arrays;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class ExtTypeInfoEnum extends ExtTypeInfo
{
    private final String[] enumerators;
    private final String[] cleaned;
    private TypeInfo type;
    
    public static ExtTypeInfoEnum getEnumeratorsForBinaryOperation(final Value value, final Value value2) {
        if (value.getValueType() == 36) {
            return ((ValueEnum)value).getEnumerators();
        }
        if (value2.getValueType() == 36) {
            return ((ValueEnum)value2).getEnumerators();
        }
        throw DbException.get(50004, "type1=" + value.getValueType() + ", type2=" + value2.getValueType());
    }
    
    private static String sanitize(final String s) {
        if (s == null) {
            return null;
        }
        final int length = s.length();
        if (length > 1000000000) {
            throw DbException.getValueTooLongException("ENUM", s, length);
        }
        return s.trim().toUpperCase(Locale.ENGLISH);
    }
    
    private static StringBuilder toSQL(final StringBuilder sb, final String[] array) {
        sb.append('(');
        for (int i = 0; i < array.length; ++i) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append('\'');
            final String s = array[i];
            for (int j = 0; j < s.length(); ++j) {
                final char char1 = s.charAt(j);
                if (char1 == '\'') {
                    sb.append('\'');
                }
                sb.append(char1);
            }
            sb.append('\'');
        }
        return sb.append(')');
    }
    
    public ExtTypeInfoEnum(final String[] array) {
        final int length;
        if (array == null || (length = array.length) == 0) {
            throw DbException.get(22032);
        }
        if (length > 65536) {
            throw DbException.getValueTooLongException("ENUM", "(" + length + " elements)", length);
        }
        final String[] a = new String[length];
        for (int i = 0; i < length; ++i) {
            final String sanitize = sanitize(array[i]);
            if (sanitize == null || sanitize.isEmpty()) {
                throw DbException.get(22032);
            }
            for (int j = 0; j < i; ++j) {
                if (sanitize.equals(a[j])) {
                    throw DbException.get(22033, toSQL(new StringBuilder(), array).toString());
                }
            }
            a[i] = sanitize;
        }
        this.enumerators = array;
        this.cleaned = (Arrays.equals(a, array) ? array : a);
    }
    
    TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            int n = 0;
            final String[] enumerators = this.enumerators;
            for (int length = enumerators.length, i = 0; i < length; ++i) {
                final int length2 = enumerators[i].length();
                if (length2 > n) {
                    n = length2;
                }
            }
            type = (this.type = new TypeInfo(36, n, 0, this));
        }
        return type;
    }
    
    public int getCount() {
        return this.enumerators.length;
    }
    
    public String getEnumerator(final int n) {
        return this.enumerators[n];
    }
    
    public ValueEnum getValue(final int n, final CastDataProvider castDataProvider) {
        String s;
        if (castDataProvider == null || !castDataProvider.zeroBasedEnums()) {
            if (n < 1 || n > this.enumerators.length) {
                throw DbException.get(22030, this.getTraceSQL(), Integer.toString(n));
            }
            s = this.enumerators[n - 1];
        }
        else {
            if (n < 0 || n >= this.enumerators.length) {
                throw DbException.get(22030, this.getTraceSQL(), Integer.toString(n));
            }
            s = this.enumerators[n];
        }
        return new ValueEnum(this, s, n);
    }
    
    public ValueEnum getValue(final String s, final CastDataProvider castDataProvider) {
        final ValueEnum valueOrNull = this.getValueOrNull(s, castDataProvider);
        if (valueOrNull == null) {
            throw DbException.get(22030, this.toString(), s);
        }
        return valueOrNull;
    }
    
    private ValueEnum getValueOrNull(final String s, final CastDataProvider castDataProvider) {
        final String sanitize = sanitize(s);
        if (sanitize != null) {
            for (int i = 0, n = (castDataProvider == null || !castDataProvider.zeroBasedEnums()) ? 1 : 0; i < this.cleaned.length; ++i, ++n) {
                if (sanitize.equals(this.cleaned[i])) {
                    return new ValueEnum(this, this.enumerators[i], n);
                }
            }
        }
        return null;
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.enumerators) + 203117;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && o.getClass() == ExtTypeInfoEnum.class && Arrays.equals(this.enumerators, ((ExtTypeInfoEnum)o).enumerators));
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return toSQL(sb, this.enumerators);
    }
}
