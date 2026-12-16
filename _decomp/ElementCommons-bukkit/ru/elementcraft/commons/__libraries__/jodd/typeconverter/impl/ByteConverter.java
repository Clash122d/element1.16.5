// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class ByteConverter implements TypeConverter<Byte>
{
    @Override
    public Byte convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value.getClass() == Byte.class) {
            return (Byte)value;
        }
        if (value instanceof Number) {
            return ((Number)value).byteValue();
        }
        if (value instanceof Boolean) {
            return value ? ((Byte)1) : ((Byte)0);
        }
        try {
            String stringValue = value.toString().trim();
            if (StringUtil.startsWithChar(stringValue, '+')) {
                stringValue = stringValue.substring(1);
            }
            return Byte.valueOf(stringValue);
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
