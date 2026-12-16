// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import java.math.BigInteger;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import java.time.Period;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import java.time.OffsetTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.ZoneOffset;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import java.time.LocalTime;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public class JSR310Utils
{
    private static final long MIN_DATE_VALUE = -511999999455L;
    private static final long MAX_DATE_VALUE = 511999999903L;
    private static final long MIN_INSTANT_SECOND = -31557014167219200L;
    private static final long MAX_INSTANT_SECOND = 31556889864403199L;
    
    private JSR310Utils() {
    }
    
    public static LocalDate valueToLocalDate(final Value value, final CastDataProvider castDataProvider) {
        final long dateValue = value.convertToDate(castDataProvider).getDateValue();
        if (dateValue > 511999999903L) {
            return LocalDate.MAX;
        }
        if (dateValue < -511999999455L) {
            return LocalDate.MIN;
        }
        return LocalDate.of(DateTimeUtils.yearFromDateValue(dateValue), DateTimeUtils.monthFromDateValue(dateValue), DateTimeUtils.dayFromDateValue(dateValue));
    }
    
    public static LocalTime valueToLocalTime(final Value value, final CastDataProvider castDataProvider) {
        return LocalTime.ofNanoOfDay(((ValueTime)value.convertTo(TypeInfo.TYPE_TIME, castDataProvider)).getNanos());
    }
    
    public static LocalDateTime valueToLocalDateTime(final Value value, final CastDataProvider castDataProvider) {
        final ValueTimestamp valueTimestamp = (ValueTimestamp)value.convertTo(TypeInfo.TYPE_TIMESTAMP, castDataProvider);
        return localDateTimeFromDateNanos(valueTimestamp.getDateValue(), valueTimestamp.getTimeNanos());
    }
    
    public static Instant valueToInstant(final Value value, final CastDataProvider castDataProvider) {
        final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value.convertTo(TypeInfo.TYPE_TIMESTAMP_TZ, castDataProvider);
        final long timeNanos = valueTimestampTimeZone.getTimeNanos();
        final long epochSecond = DateTimeUtils.absoluteDayFromDateValue(valueTimestampTimeZone.getDateValue()) * 86400L + timeNanos / 1000000000L - valueTimestampTimeZone.getTimeZoneOffsetSeconds();
        if (epochSecond > 31556889864403199L) {
            return Instant.MAX;
        }
        if (epochSecond < -31557014167219200L) {
            return Instant.MIN;
        }
        return Instant.ofEpochSecond(epochSecond, timeNanos % 1000000000L);
    }
    
    public static OffsetDateTime valueToOffsetDateTime(final Value value, final CastDataProvider castDataProvider) {
        final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value.convertTo(TypeInfo.TYPE_TIMESTAMP_TZ, castDataProvider);
        return OffsetDateTime.of(localDateTimeFromDateNanos(valueTimestampTimeZone.getDateValue(), valueTimestampTimeZone.getTimeNanos()), ZoneOffset.ofTotalSeconds(valueTimestampTimeZone.getTimeZoneOffsetSeconds()));
    }
    
    public static ZonedDateTime valueToZonedDateTime(final Value value, final CastDataProvider castDataProvider) {
        final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value.convertTo(TypeInfo.TYPE_TIMESTAMP_TZ, castDataProvider);
        return ZonedDateTime.of(localDateTimeFromDateNanos(valueTimestampTimeZone.getDateValue(), valueTimestampTimeZone.getTimeNanos()), ZoneOffset.ofTotalSeconds(valueTimestampTimeZone.getTimeZoneOffsetSeconds()));
    }
    
    public static OffsetTime valueToOffsetTime(final Value value, final CastDataProvider castDataProvider) {
        final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value.convertTo(TypeInfo.TYPE_TIME_TZ, castDataProvider);
        return OffsetTime.of(LocalTime.ofNanoOfDay(valueTimeTimeZone.getNanos()), ZoneOffset.ofTotalSeconds(valueTimeTimeZone.getTimeZoneOffsetSeconds()));
    }
    
    public static Period valueToPeriod(Value convertTo) {
        if (!(convertTo instanceof ValueInterval)) {
            convertTo = convertTo.convertTo(TypeInfo.TYPE_INTERVAL_YEAR_TO_MONTH);
        }
        if (!DataType.isYearMonthIntervalType(convertTo.getValueType())) {
            throw DbException.get(22018, (Throwable)null, convertTo.getString());
        }
        final ValueInterval valueInterval = (ValueInterval)convertTo;
        final IntervalQualifier qualifier = valueInterval.getQualifier();
        final boolean negative = valueInterval.isNegative();
        final long leading = valueInterval.getLeading();
        final long remaining = valueInterval.getRemaining();
        return Period.of(Value.convertToInt(IntervalUtils.yearsFromInterval(qualifier, negative, leading, remaining), null), Value.convertToInt(IntervalUtils.monthsFromInterval(qualifier, negative, leading, remaining), null), 0);
    }
    
    public static Duration valueToDuration(Value convertTo) {
        if (!(convertTo instanceof ValueInterval)) {
            convertTo = convertTo.convertTo(TypeInfo.TYPE_INTERVAL_DAY_TO_SECOND);
        }
        if (DataType.isYearMonthIntervalType(convertTo.getValueType())) {
            throw DbException.get(22018, (Throwable)null, convertTo.getString());
        }
        final BigInteger[] divideAndRemainder = IntervalUtils.intervalToAbsolute((ValueInterval)convertTo).divideAndRemainder(BigInteger.valueOf(1000000000L));
        return Duration.ofSeconds(divideAndRemainder[0].longValue(), divideAndRemainder[1].longValue());
    }
    
    public static ValueDate localDateToValue(final LocalDate localDate) {
        return ValueDate.fromDateValue(DateTimeUtils.dateValue(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()));
    }
    
    public static ValueTime localTimeToValue(final LocalTime localTime) {
        return ValueTime.fromNanos(localTime.toNanoOfDay());
    }
    
    public static ValueTimestamp localDateTimeToValue(final LocalDateTime localDateTime) {
        final LocalDate localDate = localDateTime.toLocalDate();
        return ValueTimestamp.fromDateValueAndNanos(DateTimeUtils.dateValue(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()), localDateTime.toLocalTime().toNanoOfDay());
    }
    
    public static ValueTimestampTimeZone instantToValue(final Instant instant) {
        final long epochSecond = instant.getEpochSecond();
        final int nano = instant.getNano();
        long n = epochSecond / 86400L;
        if (epochSecond < 0L && n * 86400L != epochSecond) {
            --n;
        }
        return ValueTimestampTimeZone.fromDateValueAndNanos(DateTimeUtils.dateValueFromAbsoluteDay(n), (epochSecond - n * 86400L) * 1000000000L + nano, 0);
    }
    
    public static ValueTimestampTimeZone offsetDateTimeToValue(final OffsetDateTime offsetDateTime) {
        final LocalDateTime localDateTime = offsetDateTime.toLocalDateTime();
        final LocalDate localDate = localDateTime.toLocalDate();
        return ValueTimestampTimeZone.fromDateValueAndNanos(DateTimeUtils.dateValue(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()), localDateTime.toLocalTime().toNanoOfDay(), offsetDateTime.getOffset().getTotalSeconds());
    }
    
    public static ValueTimestampTimeZone zonedDateTimeToValue(final ZonedDateTime zonedDateTime) {
        final LocalDateTime localDateTime = zonedDateTime.toLocalDateTime();
        final LocalDate localDate = localDateTime.toLocalDate();
        return ValueTimestampTimeZone.fromDateValueAndNanos(DateTimeUtils.dateValue(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()), localDateTime.toLocalTime().toNanoOfDay(), zonedDateTime.getOffset().getTotalSeconds());
    }
    
    public static ValueTimeTimeZone offsetTimeToValue(final OffsetTime offsetTime) {
        return ValueTimeTimeZone.fromNanos(offsetTime.toLocalTime().toNanoOfDay(), offsetTime.getOffset().getTotalSeconds());
    }
    
    private static LocalDateTime localDateTimeFromDateNanos(final long n, final long nanoOfDay) {
        if (n > 511999999903L) {
            return LocalDateTime.MAX;
        }
        if (n < -511999999455L) {
            return LocalDateTime.MIN;
        }
        return LocalDateTime.of(LocalDate.of(DateTimeUtils.yearFromDateValue(n), DateTimeUtils.monthFromDateValue(n), DateTimeUtils.dayFromDateValue(n)), LocalTime.ofNanoOfDay(nanoOfDay));
    }
    
    public static ValueInterval periodToValue(final Period period) {
        final int days = period.getDays();
        if (days != 0) {
            throw DbException.getInvalidValueException("Period.days", days);
        }
        final int years = period.getYears();
        final int months = period.getMonths();
        boolean b = false;
        long n = 0L;
        long n2 = 0L;
        IntervalQualifier intervalQualifier;
        if (years == 0) {
            if (months == 0L) {
                intervalQualifier = IntervalQualifier.YEAR_TO_MONTH;
            }
            else {
                intervalQualifier = IntervalQualifier.MONTH;
                n = months;
                if (n < 0L) {
                    n = -n;
                    b = true;
                }
            }
        }
        else if (months == 0L) {
            intervalQualifier = IntervalQualifier.YEAR;
            n = years;
            if (n < 0L) {
                n = -n;
                b = true;
            }
        }
        else {
            intervalQualifier = IntervalQualifier.YEAR_TO_MONTH;
            long n3 = years * 12 + months;
            if (n3 < 0L) {
                n3 = -n3;
                b = true;
            }
            n2 = n3 % 12L;
            n = n3 / 12L;
        }
        return ValueInterval.from(intervalQualifier, b, n, n2);
    }
    
    public static ValueInterval durationToValue(final Duration duration) {
        final long seconds = duration.getSeconds();
        int nano = duration.getNano();
        final boolean b = seconds < 0L;
        long abs = Math.abs(seconds);
        if (b && nano != 0) {
            nano = 1000000000 - nano;
            --abs;
        }
        return ValueInterval.from(IntervalQualifier.SECOND, b, abs, nano);
    }
}
