// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class TimeZoneConverter implements TypeConverter<TimeZone>
{
    @Override
    public TimeZone convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value.getClass() == TimeZone.class) {
            return (TimeZone)value;
        }
        return TimeZone.getTimeZone(value.toString());
    }
}
