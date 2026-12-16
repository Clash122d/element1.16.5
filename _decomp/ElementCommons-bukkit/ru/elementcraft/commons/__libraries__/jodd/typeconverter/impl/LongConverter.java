// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class LongConverter implements TypeConverter<Long>
{
    @Override
    public Long convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value.getClass() == Long.class) {
            return (Long)value;
        }
        if (value instanceof Number) {
            return ((Number)value).longValue();
        }
        if (value instanceof Boolean) {
            return value ? Long.valueOf(1L) : Long.valueOf(0L);
        }
        try {
            String stringValue = value.toString().trim();
            if (StringUtil.startsWithChar(stringValue, '+')) {
                stringValue = stringValue.substring(1);
            }
            return Long.valueOf(stringValue);
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
