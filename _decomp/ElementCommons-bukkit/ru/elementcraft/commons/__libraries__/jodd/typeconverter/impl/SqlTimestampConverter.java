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
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class SqlTimestampConverter implements TypeConverter<Timestamp>
{
    @Override
    public Timestamp convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Timestamp) {
            return (Timestamp)value;
        }
        if (value instanceof Calendar) {
            final Calendar calendar = (Calendar)value;
            return new Timestamp(calendar.getTimeInMillis());
        }
        if (value instanceof Date) {
            final Date date = (Date)value;
            return new Timestamp(date.getTime());
        }
        if (value instanceof JulianDate) {
            return new Timestamp(((JulianDate)value).toMilliseconds());
        }
        if (value instanceof LocalDateTime) {
            return new Timestamp(TimeUtil.toMilliseconds((LocalDateTime)value));
        }
        if (value instanceof LocalDate) {
            return new Timestamp(TimeUtil.toMilliseconds((LocalDate)value));
        }
        if (value instanceof Number) {
            return new Timestamp(((Number)value).longValue());
        }
        final String stringValue = value.toString().trim();
        if (!StringUtil.containsOnlyDigits(stringValue)) {
            try {
                return Timestamp.valueOf(stringValue);
            }
            catch (final IllegalArgumentException iaex) {
                throw new TypeConversionException(value, iaex);
            }
        }
        try {
            final long milliseconds = Long.parseLong(stringValue);
            return new Timestamp(milliseconds);
        }
        catch (final NumberFormatException nfex) {
            throw new TypeConversionException(value, nfex);
        }
    }
}
