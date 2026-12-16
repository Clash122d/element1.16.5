// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.util.Date;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.jodd.time.TimeUtil;
import java.util.Calendar;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class LocalDateTimeConverter implements TypeConverter<LocalDateTime>
{
    @Override
    public LocalDateTime convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof LocalDate) {
            return LocalDateTime.of((LocalDate)value, LocalTime.MIDNIGHT);
        }
        if (value instanceof Calendar) {
            return TimeUtil.fromCalendar((Calendar)value);
        }
        if (value instanceof Timestamp) {
            return TimeUtil.fromMilliseconds(((Timestamp)value).getTime());
        }
        if (value instanceof Date) {
            return TimeUtil.fromDate((Date)value);
        }
        if (value instanceof Number) {
            return TimeUtil.fromMilliseconds(((Number)value).longValue());
        }
        if (value instanceof LocalTime) {
            throw new TypeConversionException("Can't convert to date just from time: " + value);
        }
        final String stringValue = value.toString().trim();
        if (!StringUtil.containsOnlyDigits(stringValue)) {
            return LocalDateTime.parse(stringValue);
        }
        try {
            return TimeUtil.fromMilliseconds(Long.parseLong(stringValue));
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
