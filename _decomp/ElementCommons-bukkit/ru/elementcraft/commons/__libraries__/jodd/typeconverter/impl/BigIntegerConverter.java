// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class BigIntegerConverter implements TypeConverter<BigInteger>
{
    @Override
    public BigInteger convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof BigInteger) {
            return (BigInteger)value;
        }
        if (value instanceof Number) {
            return new BigInteger(String.valueOf(((Number)value).longValue()));
        }
        try {
            return new BigInteger(value.toString().trim());
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
