// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class BooleanConverter implements TypeConverter<Boolean>
{
    @Override
    public Boolean convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value.getClass() == Boolean.class) {
            return (Boolean)value;
        }
        String stringValue = value.toString();
        if (stringValue.isEmpty()) {
            return Boolean.FALSE;
        }
        stringValue = stringValue.trim().toLowerCase();
        if (stringValue.equals("yes") || stringValue.equals("y") || stringValue.equals("true") || stringValue.equals("on") || stringValue.equals("1")) {
            return Boolean.TRUE;
        }
        if (stringValue.equals("no") || stringValue.equals("n") || stringValue.equals("false") || stringValue.equals("off") || stringValue.equals("0")) {
            return Boolean.FALSE;
        }
        throw new TypeConversionException(value);
    }
}
