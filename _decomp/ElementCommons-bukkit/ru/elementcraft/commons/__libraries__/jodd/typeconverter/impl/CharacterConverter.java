// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class CharacterConverter implements TypeConverter<Character>
{
    @Override
    public Character convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value.getClass() == Character.class) {
            return (Character)value;
        }
        if (value instanceof Number) {
            final char c = (char)((Number)value).intValue();
            return c;
        }
        try {
            String s = value.toString();
            if (s.length() != 1) {
                s = s.trim();
                if (!StringUtil.containsOnlyDigitsAndSigns(s)) {
                    throw new TypeConversionException(value);
                }
                try {
                    final char c2 = (char)Integer.parseInt(s);
                    return c2;
                }
                catch (final NumberFormatException nfex) {
                    throw new TypeConversionException(value, nfex);
                }
            }
            return s.charAt(0);
        }
        catch (final IndexOutOfBoundsException ioobex) {
            throw new TypeConversionException(value, ioobex);
        }
    }
}
