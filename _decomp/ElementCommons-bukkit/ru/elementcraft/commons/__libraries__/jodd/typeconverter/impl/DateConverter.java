// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.jodd.time.TimeUtil;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.jodd.time.JulianDate;
import java.util.Calendar;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class DateConverter implements TypeConverter<Date>
{
    @Override
    public Date convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Date) {
            return (Date)value;
        }
        if (value instanceof Calendar) {
            return new Date(((Calendar)value).getTimeInMillis());
        }
        if (value instanceof JulianDate) {
            return new Date(((JulianDate)value).toMilliseconds());
        }
        if (value instanceof LocalDateTime) {
            return TimeUtil.toDate((LocalDateTime)value);
        }
        if (value instanceof LocalDate) {
            return TimeUtil.toDate((LocalDate)value);
        }
        if (value instanceof Number) {
            return new Date(((Number)value).longValue());
        }
        final String stringValue = value.toString().trim();
        if (!StringUtil.containsOnlyDigits(stringValue)) {
            return TimeUtil.toDate(LocalDateTime.parse(stringValue));
        }
        try {
            final long milliseconds = Long.parseLong(stringValue);
            return new Date(milliseconds);
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
