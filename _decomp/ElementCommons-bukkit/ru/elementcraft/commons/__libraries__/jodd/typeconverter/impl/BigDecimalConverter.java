// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class BigDecimalConverter implements TypeConverter<BigDecimal>
{
    @Override
    public BigDecimal convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal)value;
        }
        try {
            return new BigDecimal(value.toString().trim());
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
