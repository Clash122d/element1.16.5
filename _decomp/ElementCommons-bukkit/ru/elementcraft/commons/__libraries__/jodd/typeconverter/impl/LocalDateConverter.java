// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.time.LocalTime;
import java.util.Date;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.jodd.time.TimeUtil;
import java.util.Calendar;
import java.time.LocalDateTime;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class LocalDateConverter implements TypeConverter<LocalDate>
{
    @Override
    public LocalDate convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof LocalDateTime) {
            return ((LocalDateTime)value).toLocalDate();
        }
        if (value instanceof Calendar) {
            return TimeUtil.fromCalendar((Calendar)value).toLocalDate();
        }
        if (value instanceof Timestamp) {
            return TimeUtil.fromMilliseconds(((Timestamp)value).getTime()).toLocalDate();
        }
        if (value instanceof Date) {
            return TimeUtil.fromDate((Date)value).toLocalDate();
        }
        if (value instanceof Number) {
            return TimeUtil.fromMilliseconds(((Number)value).longValue()).toLocalDate();
        }
        if (value instanceof LocalTime) {
            throw new TypeConversionException("Can't convert to date just from time: " + value);
        }
        final String stringValue = value.toString().trim();
        if (!StringUtil.containsOnlyDigits(stringValue)) {
            return LocalDate.parse(stringValue);
        }
        try {
            return TimeUtil.fromMilliseconds(Long.parseLong(stringValue)).toLocalDate();
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
