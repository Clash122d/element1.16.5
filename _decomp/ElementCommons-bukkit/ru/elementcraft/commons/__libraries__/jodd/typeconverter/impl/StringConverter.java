// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.util.ArraysUtil;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class StringConverter implements TypeConverter<String>
{
    @Override
    public String convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof CharSequence) {
            return value.toString();
        }
        final Class type = value.getClass();
        if (type == Class.class) {
            return ((Class)value).getName();
        }
        if (!type.isArray()) {
            if (value instanceof Clob) {
                final Clob clob = (Clob)value;
                try {
                    final long length = clob.length();
                    if (length > 2147483647L) {
                        throw new TypeConversionException("Clob is too big.");
                    }
                    return clob.getSubString(1L, (int)length);
                }
                catch (final SQLException sex) {
                    throw new TypeConversionException(value, sex);
                }
            }
            return value.toString();
        }
        if (type == char[].class) {
            final char[] charArray = (char[])value;
            return new String(charArray);
        }
        if (type == int[].class) {
            return ArraysUtil.toString((int[])value);
        }
        if (type == long[].class) {
            return ArraysUtil.toString((long[])value);
        }
        if (type == byte[].class) {
            return ArraysUtil.toString((byte[])value);
        }
        if (type == float[].class) {
            return ArraysUtil.toString((float[])value);
        }
        if (type == double[].class) {
            return ArraysUtil.toString((double[])value);
        }
        if (type == short[].class) {
            return ArraysUtil.toString((short[])value);
        }
        if (type == boolean[].class) {
            return ArraysUtil.toString((boolean[])value);
        }
        return ArraysUtil.toString((Object[])value);
    }
}
