// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.GregorianCalendar;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.util.TimeZone;
import java.sql.Date;

public final class LegacyDateTimeUtils
{
    public static final Date PROLEPTIC_GREGORIAN_CHANGE;
    public static final TimeZone UTC;
    
    private LegacyDateTimeUtils() {
    }
    
    public static ValueDate fromDate(final CastDataProvider castDataProvider, final TimeZone timeZone, final Date date) {
        final long time = date.getTime();
        return ValueDate.fromDateValue(dateValueFromLocalMillis(time + ((timeZone == null) ? getTimeZoneOffsetMillis(castDataProvider, time) : timeZone.getOffset(time))));
    }
    
    public static ValueTime fromTime(final CastDataProvider castDataProvider, final TimeZone timeZone, final Time time) {
        final long time2 = time.getTime();
        return ValueTime.fromNanos(nanosFromLocalMillis(time2 + ((timeZone == null) ? getTimeZoneOffsetMillis(castDataProvider, time2) : timeZone.getOffset(time2))));
    }
    
    public static ValueTimestamp fromTimestamp(final CastDataProvider castDataProvider, final TimeZone timeZone, final Timestamp timestamp) {
        final long time = timestamp.getTime();
        return timestampFromLocalMillis(time + ((timeZone == null) ? getTimeZoneOffsetMillis(castDataProvider, time) : timeZone.getOffset(time)), timestamp.getNanos() % 1000000);
    }
    
    public static ValueTimestamp fromTimestamp(final CastDataProvider castDataProvider, final long n, final int n2) {
        return timestampFromLocalMillis(n + getTimeZoneOffsetMillis(castDataProvider, n), n2);
    }
    
    private static ValueTimestamp timestampFromLocalMillis(final long n, final int n2) {
        return ValueTimestamp.fromDateValueAndNanos(dateValueFromLocalMillis(n), n2 + nanosFromLocalMillis(n));
    }
    
    public static long dateValueFromLocalMillis(final long n) {
        long n2 = n / 86400000L;
        if (n < 0L && n2 * 86400000L != n) {
            --n2;
        }
        return DateTimeUtils.dateValueFromAbsoluteDay(n2);
    }
    
    public static long nanosFromLocalMillis(long n) {
        n %= 86400000L;
        if (n < 0L) {
            n += 86400000L;
        }
        return n * 1000000L;
    }
    
    public static Date toDate(final CastDataProvider castDataProvider, final TimeZone timeZone, final Value value) {
        return (value != ValueNull.INSTANCE) ? new Date(getMillis(castDataProvider, timeZone, value.convertToDate(castDataProvider).getDateValue(), 0L)) : null;
    }
    
    public static Time toTime(final CastDataProvider castDataProvider, final TimeZone timeZone, Value convertTo) {
        switch (convertTo.getValueType()) {
            case 0: {
                return null;
            }
            default: {
                convertTo = convertTo.convertTo(TypeInfo.TYPE_TIME, castDataProvider);
                return new Time(getMillis(castDataProvider, timeZone, 1008673L, ((ValueTime)convertTo).getNanos()));
            }
            case 18: {
                return new Time(getMillis(castDataProvider, timeZone, 1008673L, ((ValueTime)convertTo).getNanos()));
            }
        }
    }
    
    public static Timestamp toTimestamp(final CastDataProvider castDataProvider, final TimeZone timeZone, Value convertTo) {
        switch (convertTo.getValueType()) {
            case 0: {
                return null;
            }
            default: {
                convertTo = convertTo.convertTo(TypeInfo.TYPE_TIMESTAMP, castDataProvider);
            }
            case 20: {
                final ValueTimestamp valueTimestamp = (ValueTimestamp)convertTo;
                final long timeNanos = valueTimestamp.getTimeNanos();
                final Timestamp timestamp = new Timestamp(getMillis(castDataProvider, timeZone, valueTimestamp.getDateValue(), timeNanos));
                timestamp.setNanos((int)(timeNanos % 1000000000L));
                return timestamp;
            }
            case 21: {
                final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)convertTo;
                final long timeNanos2 = valueTimestampTimeZone.getTimeNanos();
                final Timestamp timestamp2 = new Timestamp(DateTimeUtils.absoluteDayFromDateValue(valueTimestampTimeZone.getDateValue()) * 86400000L + timeNanos2 / 1000000L - valueTimestampTimeZone.getTimeZoneOffsetSeconds() * 1000);
                timestamp2.setNanos((int)(timeNanos2 % 1000000000L));
                return timestamp2;
            }
        }
    }
    
    public static long getMillis(final CastDataProvider castDataProvider, final TimeZone timeZone, final long n, final long n2) {
        return ((timeZone == null) ? ((castDataProvider != null) ? castDataProvider.currentTimeZone() : DateTimeUtils.getTimeZone()) : TimeZoneProvider.ofId(timeZone.getID())).getEpochSecondsFromLocal(n, n2) * 1000L + n2 / 1000000L % 1000L;
    }
    
    public static int getTimeZoneOffsetMillis(final CastDataProvider castDataProvider, final long n) {
        long n2 = n / 1000L;
        if (n < 0L && n2 * 1000L != n) {
            --n2;
        }
        return ((castDataProvider != null) ? castDataProvider.currentTimeZone() : DateTimeUtils.getTimeZone()).getTimeZoneOffsetUTC(n2) * 1000;
    }
    
    public static Value legacyObjectToValue(final CastDataProvider castDataProvider, final Object o) {
        if (o instanceof Date) {
            return fromDate(castDataProvider, null, (Date)o);
        }
        if (o instanceof Time) {
            return fromTime(castDataProvider, null, (Time)o);
        }
        if (o instanceof Timestamp) {
            return fromTimestamp(castDataProvider, null, (Timestamp)o);
        }
        if (o instanceof java.util.Date) {
            return fromTimestamp(castDataProvider, ((java.util.Date)o).getTime(), 0);
        }
        if (o instanceof Calendar) {
            final Calendar calendar = (Calendar)o;
            final long timeInMillis = calendar.getTimeInMillis();
            return timestampFromLocalMillis(timeInMillis + calendar.getTimeZone().getOffset(timeInMillis), 0);
        }
        return null;
    }
    
    public static <T> T valueToLegacyType(final Class<T> clazz, final Value value, final CastDataProvider castDataProvider) {
        if (clazz == Date.class) {
            return (T)toDate(castDataProvider, null, value);
        }
        if (clazz == Time.class) {
            return (T)toTime(castDataProvider, null, value);
        }
        if (clazz == Timestamp.class) {
            return (T)toTimestamp(castDataProvider, null, value);
        }
        if (clazz == java.util.Date.class) {
            return (T)new java.util.Date(toTimestamp(castDataProvider, null, value).getTime());
        }
        if (clazz == Calendar.class) {
            final GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setGregorianChange(LegacyDateTimeUtils.PROLEPTIC_GREGORIAN_CHANGE);
            gregorianCalendar.setTime(toTimestamp(castDataProvider, gregorianCalendar.getTimeZone(), value));
            return (T)gregorianCalendar;
        }
        return null;
    }
    
    public static TypeInfo legacyClassToType(final Class<?> clazz) {
        if (Date.class.isAssignableFrom(clazz)) {
            return TypeInfo.TYPE_DATE;
        }
        if (Time.class.isAssignableFrom(clazz)) {
            return TypeInfo.TYPE_TIME;
        }
        if (java.util.Date.class.isAssignableFrom(clazz) || Calendar.class.isAssignableFrom(clazz)) {
            return TypeInfo.TYPE_TIMESTAMP;
        }
        return null;
    }
    
    static {
        PROLEPTIC_GREGORIAN_CHANGE = new Date(Long.MIN_VALUE);
        UTC = TimeZone.getTimeZone("UTC");
    }
}
