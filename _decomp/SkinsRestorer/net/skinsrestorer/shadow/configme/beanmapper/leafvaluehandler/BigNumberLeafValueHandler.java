// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.math.BigInteger;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.math.BigDecimal;

public class BigNumberLeafValueHandler extends AbstractLeafValueHandler
{
    private static final BigDecimal BIG_DECIMAL_SCIENTIFIC_THRESHOLD;
    
    @Nullable
    @Override
    protected Object convert(@Nullable final Class<?> clazz, @Nullable final Object value) {
        if (clazz != BigInteger.class && clazz != BigDecimal.class) {
            return null;
        }
        if (value instanceof String) {
            return this.fromString(clazz, (String)value);
        }
        if (value instanceof Number) {
            return this.fromNumber(clazz, (Number)value);
        }
        return null;
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final Object value) {
        final Class<?> valueType = (value == null) ? null : value.getClass();
        if (valueType == BigInteger.class) {
            return value.toString();
        }
        if (valueType == BigDecimal.class) {
            final BigDecimal bigDecimal = (BigDecimal)value;
            return (bigDecimal.abs().compareTo(BigNumberLeafValueHandler.BIG_DECIMAL_SCIENTIFIC_THRESHOLD) >= 0) ? bigDecimal.toString() : bigDecimal.toPlainString();
        }
        return null;
    }
    
    @Nullable
    protected Object fromString(@NotNull final Class<?> targetClass, @NotNull final String value) {
        try {
            return (targetClass == BigInteger.class) ? new BigInteger(value) : new BigDecimal(value);
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    @NotNull
    protected Object fromNumber(@NotNull final Class<?> targetClass, @NotNull final Number value) {
        if (targetClass.isInstance(value)) {
            return value;
        }
        if (targetClass == BigInteger.class) {
            if (value instanceof Double || value instanceof Float) {
                return BigDecimal.valueOf(value.doubleValue()).toBigInteger();
            }
            return BigInteger.valueOf(value.longValue());
        }
        else {
            if (value instanceof Integer || value instanceof Long) {
                return BigDecimal.valueOf(value.longValue());
            }
            return BigDecimal.valueOf(value.doubleValue()).stripTrailingZeros();
        }
    }
    
    static {
        BIG_DECIMAL_SCIENTIFIC_THRESHOLD = new BigDecimal("1E100");
    }
}
