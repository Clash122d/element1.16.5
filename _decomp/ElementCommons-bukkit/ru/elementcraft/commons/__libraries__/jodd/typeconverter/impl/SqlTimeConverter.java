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
import java.util.Date;
import java.util.Calendar;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class SqlTimeConverter implements TypeConverter<Time>
{
    @Override
    public Time convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Time) {
            return (Time)value;
        }
        if (value instanceof Calendar) {
            return new Time(((Calendar)value).getTimeInMillis());
        }
        if (value instanceof Date) {
            return new Time(((Date)value).getTime());
        }
        if (value instanceof JulianDate) {
            return new Time(((JulianDate)value).toMilliseconds());
        }
        if (value instanceof LocalDateTime) {
            return new Time(TimeUtil.toMilliseconds((LocalDateTime)value));
        }
        if (value instanceof LocalDate) {
            return new Time(TimeUtil.toMilliseconds((LocalDate)value));
        }
        if (value instanceof Number) {
            return new Time(((Number)value).longValue());
        }
        final String stringValue = value.toString().trim();
        if (!StringUtil.containsOnlyDigits(stringValue)) {
            try {
                return Time.valueOf(stringValue);
            }
            catch (final IllegalArgumentException iaex) {
                throw new TypeConversionException(value, iaex);
            }
        }
        try {
            final long milliseconds = Long.parseLong(stringValue);
            return new Time(milliseconds);
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
