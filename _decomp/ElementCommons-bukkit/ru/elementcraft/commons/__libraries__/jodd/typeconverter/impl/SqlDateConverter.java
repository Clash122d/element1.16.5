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
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class SqlDateConverter implements TypeConverter<Date>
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
        if (value instanceof java.util.Date) {
            return new Date(((java.util.Date)value).getTime());
        }
        if (value instanceof JulianDate) {
            return new Date(((JulianDate)value).toMilliseconds());
        }
        if (value instanceof LocalDateTime) {
            return new Date(TimeUtil.toMilliseconds((LocalDateTime)value));
        }
        if (value instanceof LocalDate) {
            return new Date(TimeUtil.toMilliseconds((LocalDate)value));
        }
        if (value instanceof Number) {
            return new Date(((Number)value).longValue());
        }
        final String stringValue = value.toString().trim();
        if (!StringUtil.containsOnlyDigits(stringValue)) {
            try {
                return Date.valueOf(stringValue);
            }
            catch (final IllegalArgumentException iaex) {
                throw new TypeConversionException(value, iaex);
            }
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
