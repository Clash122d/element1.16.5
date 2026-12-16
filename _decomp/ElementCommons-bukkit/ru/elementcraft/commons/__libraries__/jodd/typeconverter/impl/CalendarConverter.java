// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.time.LocalDate;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.jodd.time.TimeUtil;
import ru.elementcraft.commons.__libraries__.jodd.time.JulianDate;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class CalendarConverter implements TypeConverter<Calendar>
{
    @Override
    public Calendar convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Calendar) {
            return (Calendar)value;
        }
        if (value instanceof Date) {
            final Calendar calendar = Calendar.getInstance();
            calendar.setTime((Date)value);
            return calendar;
        }
        if (value instanceof JulianDate) {
            return TimeUtil.toCalendar(((JulianDate)value).toLocalDateTime());
        }
        if (value instanceof LocalDateTime) {
            return TimeUtil.toCalendar((LocalDateTime)value);
        }
        if (value instanceof LocalDate) {
            return TimeUtil.toCalendar((LocalDate)value);
        }
        if (value instanceof Number) {
            final Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(((Number)value).longValue());
            return calendar;
        }
        final String stringValue = value.toString().trim();
        if (!StringUtil.containsOnlyDigits(stringValue)) {
            return TimeUtil.toCalendar(LocalDateTime.parse(stringValue));
        }
        try {
            final long milliseconds = Long.parseLong(stringValue);
            final Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(milliseconds);
            return calendar2;
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
