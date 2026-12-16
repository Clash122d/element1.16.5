// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.time.LocalDate;
import java.util.Date;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.jodd.time.TimeUtil;
import java.util.Calendar;
import java.time.LocalDateTime;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class LocalTimeConverter implements TypeConverter<LocalTime>
{
    @Override
    public LocalTime convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof LocalDateTime) {
            return ((LocalDateTime)value).toLocalTime();
        }
        if (value instanceof Calendar) {
            return TimeUtil.fromCalendar((Calendar)value).toLocalTime();
        }
        if (value instanceof Timestamp) {
            return TimeUtil.fromMilliseconds(((Timestamp)value).getTime()).toLocalTime();
        }
        if (value instanceof Date) {
            return TimeUtil.fromDate((Date)value).toLocalTime();
        }
        if (value instanceof Number) {
            return TimeUtil.fromMilliseconds(((Number)value).longValue()).toLocalTime();
        }
        if (value instanceof LocalDate) {
            throw new TypeConversionException("Can't convert to time just from date: " + value);
        }
        final String stringValue = value.toString().trim();
        if (!StringUtil.containsOnlyDigits(stringValue)) {
            return LocalTime.parse(stringValue);
        }
        try {
            return TimeUtil.fromMilliseconds(Long.parseLong(stringValue)).toLocalTime();
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
