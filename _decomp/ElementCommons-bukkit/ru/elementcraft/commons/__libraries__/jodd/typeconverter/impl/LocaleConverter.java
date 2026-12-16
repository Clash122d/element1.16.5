// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class LocaleConverter implements TypeConverter<Locale>
{
    @Override
    public Locale convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value.getClass() == Locale.class) {
            return (Locale)value;
        }
        return Locale.forLanguageTag(value.toString());
    }
}
