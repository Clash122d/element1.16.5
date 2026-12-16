// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;

public class BooleanJavaType extends AbstractClassJavaType<Boolean> implements PrimitiveJavaType<Boolean>
{
    public static final BooleanJavaType INSTANCE;
    private final char characterValueTrue;
    private final char characterValueFalse;
    private final char characterValueTrueLC;
    private final String stringValueTrue;
    private final String stringValueFalse;
    
    public BooleanJavaType() {
        this('Y', 'N');
    }
    
    public BooleanJavaType(final char characterValueTrue, final char characterValueFalse) {
        super(Boolean.class);
        this.characterValueTrue = Character.toUpperCase(characterValueTrue);
        this.characterValueFalse = Character.toUpperCase(characterValueFalse);
        this.characterValueTrueLC = Character.toLowerCase(characterValueTrue);
        this.stringValueTrue = String.valueOf(characterValueTrue);
        this.stringValueFalse = String.valueOf(characterValueFalse);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Boolean value) {
        return (value == null) ? null : value.toString();
    }
    
    @Override
    public Boolean fromString(final CharSequence string) {
        return Boolean.valueOf(string.toString());
    }
    
    @Override
    public Boolean fromEncodedString(final CharSequence charSequence, final int start, final int end) {
        switch (charSequence.charAt(start)) {
            case 'T':
            case 't': {
                return CharSequenceHelper.regionMatchesIgnoreCase(charSequence, start + 1, "rue", 0, 3);
            }
            case 'Y':
            case 'y': {
                return end == start + 1;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public <X> X unwrap(final Boolean value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Boolean.class.isAssignableFrom(type) || type == Object.class) {
            return (X)value;
        }
        if (Byte.class.isAssignableFrom(type)) {
            return (X)this.toByte(value);
        }
        if (Short.class.isAssignableFrom(type)) {
            return (X)this.toShort(value);
        }
        if (Integer.class.isAssignableFrom(type)) {
            return (X)this.toInteger(value);
        }
        if (Long.class.isAssignableFrom(type)) {
            return (X)this.toLong(value);
        }
        if (Character.class.isAssignableFrom(type)) {
            return (X)Character.valueOf(value ? this.characterValueTrue : this.characterValueFalse);
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)(value ? this.stringValueTrue : this.stringValueFalse);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Boolean wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Boolean) {
            return (Boolean)value;
        }
        if (value instanceof Number) {
            final int intValue = ((Number)value).intValue();
            return intValue != 0;
        }
        if (value instanceof Character) {
            return this.isTrue((char)value);
        }
        if (value instanceof String) {
            return this.isTrue((String)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    private boolean isTrue(final String strValue) {
        return strValue != null && !strValue.isEmpty() && this.isTrue(strValue.charAt(0));
    }
    
    private boolean isTrue(final char charValue) {
        return charValue == this.characterValueTrue || charValue == this.characterValueTrueLC;
    }
    
    public int toInt(final Boolean value) {
        return ((boolean)value) ? 1 : 0;
    }
    
    public Byte toByte(final Boolean value) {
        return (byte)this.toInt(value);
    }
    
    public Short toShort(final Boolean value) {
        return (short)this.toInt(value);
    }
    
    public Integer toInteger(final Boolean value) {
        return this.toInt(value);
    }
    
    public Long toLong(final Boolean value) {
        return (long)this.toInt(value);
    }
    
    @Override
    public Class<?> getPrimitiveClass() {
        return Boolean.TYPE;
    }
    
    @Override
    public Class<Boolean[]> getArrayClass() {
        return Boolean[].class;
    }
    
    @Override
    public Class<?> getPrimitiveArrayClass() {
        return boolean[].class;
    }
    
    @Override
    public Boolean getDefaultValue() {
        return false;
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 1L;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return 1;
    }
    
    @Override
    public int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return 0;
    }
    
    @Override
    public String getCheckCondition(final String columnName, final JdbcType jdbcType, final BasicValueConverter<?, ?> converter, final Dialect dialect) {
        if (converter != null) {
            if (jdbcType.isString()) {
                final BasicValueConverter<Boolean, ?> stringConverter = (BasicValueConverter<Boolean, ?>)converter;
                final Object falseValue = stringConverter.toRelationalValue(false);
                final Object trueValue = stringConverter.toRelationalValue(true);
                final String[] values = getPossibleStringValues(stringConverter, falseValue, trueValue);
                return dialect.getCheckCondition(columnName, values);
            }
            if (jdbcType.isInteger()) {
                final BasicValueConverter<Boolean, ? extends Number> numericConverter = (BasicValueConverter<Boolean, ? extends Number>)converter;
                final Number falseValue2 = (Number)numericConverter.toRelationalValue(false);
                final Number trueValue2 = (Number)numericConverter.toRelationalValue(true);
                final Long[] values2 = getPossibleNumericValues(numericConverter, falseValue2, trueValue2);
                return dialect.getCheckCondition(columnName, values2);
            }
        }
        return null;
    }
    
    private static Long[] getPossibleNumericValues(final BasicValueConverter<Boolean, ? extends Number> numericConverter, final Number falseValue, final Number trueValue) {
        Number nullValue = null;
        try {
            nullValue = (Number)numericConverter.toRelationalValue(null);
        }
        catch (final NullPointerException ex) {}
        final Long[] values = new Long[(nullValue != null) ? 3 : 2];
        values[0] = ((falseValue != null) ? Long.valueOf(falseValue.longValue()) : null);
        values[1] = ((trueValue != null) ? Long.valueOf(trueValue.longValue()) : null);
        if (nullValue != null) {
            values[2] = nullValue.longValue();
        }
        return values;
    }
    
    private static String[] getPossibleStringValues(final BasicValueConverter<Boolean, ?> stringConverter, final Object falseValue, final Object trueValue) {
        Object nullValue = null;
        try {
            nullValue = stringConverter.toRelationalValue(null);
        }
        catch (final NullPointerException ex) {}
        final String[] values = new String[(nullValue != null) ? 3 : 2];
        values[0] = ((falseValue != null) ? falseValue.toString() : null);
        values[1] = ((trueValue != null) ? trueValue.toString() : null);
        if (nullValue != null) {
            values[2] = nullValue.toString();
        }
        return values;
    }
    
    static {
        INSTANCE = new BooleanJavaType();
    }
}
