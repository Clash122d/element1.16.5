// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;

public class DateTimeUtils
{
    public static final long MILLIS_PER_DAY = 86400000L;
    public static final long SECONDS_PER_DAY = 86400L;
    public static final long NANOS_PER_SECOND = 1000000000L;
    public static final long NANOS_PER_MINUTE = 60000000000L;
    public static final long NANOS_PER_HOUR = 3600000000000L;
    public static final long NANOS_PER_DAY = 86400000000000L;
    public static final int SHIFT_YEAR = 9;
    public static final int SHIFT_MONTH = 5;
    public static final int EPOCH_DATE_VALUE = 1008673;
    public static final long MIN_DATE_VALUE = -511999999967L;
    public static final long MAX_DATE_VALUE = 512000000415L;
    private static final int[] NORMAL_DAYS_PER_MONTH;
    private static final int[] FRACTIONAL_SECONDS_TABLE;
    private static volatile TimeZoneProvider LOCAL;
    
    private DateTimeUtils() {
    }
    
    public static void resetCalendar() {
        DateTimeUtils.LOCAL = null;
    }
    
    public static TimeZoneProvider getTimeZone() {
        TimeZoneProvider local = DateTimeUtils.LOCAL;
        if (local == null) {
            local = (DateTimeUtils.LOCAL = TimeZoneProvider.getDefault());
        }
        return local;
    }
    
    public static ValueTimestampTimeZone currentTimestamp(final TimeZoneProvider timeZoneProvider) {
        return currentTimestamp(timeZoneProvider, Instant.now());
    }
    
    public static ValueTimestampTimeZone currentTimestamp(final TimeZoneProvider timeZoneProvider, final Instant instant) {
        final long epochSecond = instant.getEpochSecond();
        final int timeZoneOffsetUTC = timeZoneProvider.getTimeZoneOffsetUTC(epochSecond);
        final long n = epochSecond + timeZoneOffsetUTC;
        return ValueTimestampTimeZone.fromDateValueAndNanos(dateValueFromAbsoluteDay(n / 86400L), n % 86400L * 1000000000L + instant.getNano(), timeZoneOffsetUTC);
    }
    
    public static long parseDateValue(final String s, int n, final int n2) {
        if (s.charAt(n) == '+') {
            ++n;
        }
        int index = s.indexOf(45, n + 1);
        int fromIndex;
        int index2;
        int n3;
        if (index > 0) {
            fromIndex = index + 1;
            index2 = s.indexOf(45, fromIndex);
            if (index2 <= fromIndex) {
                throw new IllegalArgumentException(s);
            }
            n3 = index2 + 1;
        }
        else {
            n3 = (index2 = n2 - 2);
            fromIndex = (index = index2 - 2);
            if (index < n + 3) {
                throw new IllegalArgumentException(s);
            }
        }
        final int int1 = Integer.parseInt(s.substring(n, index));
        final int uInt31 = StringUtils.parseUInt31(s, fromIndex, index2);
        final int uInt32 = StringUtils.parseUInt31(s, n3, n2);
        if (!isValidDate(int1, uInt31, uInt32)) {
            throw new IllegalArgumentException(int1 + "-" + uInt31 + "-" + uInt32);
        }
        return dateValue(int1, uInt31, uInt32);
    }
    
    public static long parseTimeNanos(final String s, final int n, final int n2) {
        int index = s.indexOf(58, n);
        int n3;
        int n4;
        int n5;
        int n6;
        if (index > 0) {
            n3 = index + 1;
            n4 = s.indexOf(58, n3);
            if (n4 >= n3) {
                n5 = n4 + 1;
                n6 = s.indexOf(46, n5);
            }
            else {
                n4 = n2;
                n6 = (n5 = -1);
            }
        }
        else {
            final int index2 = s.indexOf(46, n);
            if (index2 < 0) {
                n3 = (index = n + 2);
                n4 = n3 + 2;
                final int n7 = n2 - n;
                if (n7 == 6) {
                    n5 = n4;
                    n6 = -1;
                }
                else {
                    if (n7 != 4) {
                        throw new IllegalArgumentException(s);
                    }
                    n6 = (n5 = -1);
                }
            }
            else if (index2 >= n + 6) {
                if (index2 - n != 6) {
                    throw new IllegalArgumentException(s);
                }
                n3 = (index = n + 2);
                n5 = (n4 = n3 + 2);
                n6 = index2;
            }
            else {
                index = index2;
                n3 = index + 1;
                n4 = s.indexOf(46, n3);
                if (n4 <= n3) {
                    throw new IllegalArgumentException(s);
                }
                n5 = n4 + 1;
                n6 = s.indexOf(46, n5);
            }
        }
        final int uInt31 = StringUtils.parseUInt31(s, n, index);
        if (uInt31 >= 24) {
            throw new IllegalArgumentException(s);
        }
        final int uInt32 = StringUtils.parseUInt31(s, n3, n4);
        int n8;
        int nanos;
        if (n5 > 0) {
            if (n6 < 0) {
                n8 = StringUtils.parseUInt31(s, n5, n2);
                nanos = 0;
            }
            else {
                n8 = StringUtils.parseUInt31(s, n5, n6);
                nanos = parseNanos(s, n6 + 1, n2);
            }
        }
        else {
            nanos = (n8 = 0);
        }
        if (uInt32 >= 60 || n8 >= 60) {
            throw new IllegalArgumentException(s);
        }
        return ((uInt31 * 60L + uInt32) * 60L + n8) * 1000000000L + nanos;
    }
    
    static int parseNanos(final String s, int index, final int n) {
        if (index >= n) {
            throw new IllegalArgumentException(s);
        }
        int n2 = 0;
        int n3 = 100000000;
        do {
            final char char1 = s.charAt(index);
            if (char1 < '0' || char1 > '9') {
                throw new IllegalArgumentException(s);
            }
            n2 += n3 * (char1 - '0');
            n3 /= 10;
        } while (++index < n);
        return n2;
    }
    
    public static Value parseTimestamp(final String s, final CastDataProvider castDataProvider, final boolean b) {
        int fromIndex = s.indexOf(32);
        if (fromIndex < 0) {
            fromIndex = s.indexOf(84);
            if (fromIndex < 0 && castDataProvider != null && castDataProvider.getMode().allowDB2TimestampFormat) {
                fromIndex = s.indexOf(45, s.indexOf(45, s.indexOf(45) + 1) + 1);
            }
        }
        int n;
        if (fromIndex < 0) {
            fromIndex = s.length();
            n = -1;
        }
        else {
            n = fromIndex + 1;
        }
        long n2 = parseDateValue(s, 0, fromIndex);
        TimeZoneProvider timeZoneProvider = null;
        long timeNanos;
        if (n < 0) {
            timeNanos = 0L;
        }
        else {
            ++fromIndex;
            int length;
            if (s.endsWith("Z")) {
                timeZoneProvider = TimeZoneProvider.UTC;
                length = s.length() - 1;
            }
            else {
                int beginIndex = s.indexOf(43, fromIndex);
                if (beginIndex < 0) {
                    beginIndex = s.indexOf(45, fromIndex);
                }
                if (beginIndex >= 0) {
                    int endIndex = s.indexOf(91, beginIndex + 1);
                    if (endIndex < 0) {
                        endIndex = s.length();
                    }
                    timeZoneProvider = TimeZoneProvider.ofId(s.substring(beginIndex, endIndex));
                    if (s.charAt(beginIndex - 1) == ' ') {
                        --beginIndex;
                    }
                    length = beginIndex;
                }
                else {
                    final int index = s.indexOf(32, fromIndex);
                    if (index > 0) {
                        timeZoneProvider = TimeZoneProvider.ofId(s.substring(index + 1));
                        length = index;
                    }
                    else {
                        length = s.length();
                    }
                }
            }
            timeNanos = parseTimeNanos(s, fromIndex, length);
        }
        if (b) {
            if (timeZoneProvider == null) {
                timeZoneProvider = ((castDataProvider != null) ? castDataProvider.currentTimeZone() : getTimeZone());
            }
            int timeZoneOffsetUTC;
            if (timeZoneProvider != TimeZoneProvider.UTC) {
                timeZoneOffsetUTC = timeZoneProvider.getTimeZoneOffsetUTC(timeZoneProvider.getEpochSecondsFromLocal(n2, timeNanos));
            }
            else {
                timeZoneOffsetUTC = 0;
            }
            return ValueTimestampTimeZone.fromDateValueAndNanos(n2, timeNanos, timeZoneOffsetUTC);
        }
        if (timeZoneProvider != null) {
            final long epochSecondsFromLocal = timeZoneProvider.getEpochSecondsFromLocal(n2, timeNanos);
            final long n3 = epochSecondsFromLocal + ((castDataProvider != null) ? castDataProvider.currentTimeZone() : getTimeZone()).getTimeZoneOffsetUTC(epochSecondsFromLocal);
            n2 = dateValueFromLocalSeconds(n3);
            timeNanos = timeNanos % 1000000000L + nanosFromLocalSeconds(n3);
        }
        return ValueTimestamp.fromDateValueAndNanos(n2, timeNanos);
    }
    
    public static ValueTimeTimeZone parseTimeWithTimeZone(final String s, final CastDataProvider castDataProvider) {
        TimeZoneProvider timeZoneProvider;
        int n;
        if (s.endsWith("Z")) {
            timeZoneProvider = TimeZoneProvider.UTC;
            n = s.length() - 1;
        }
        else {
            int beginIndex = s.indexOf(43, 1);
            if (beginIndex < 0) {
                beginIndex = s.indexOf(45, 1);
            }
            if (beginIndex >= 0) {
                timeZoneProvider = TimeZoneProvider.ofId(s.substring(beginIndex));
                if (s.charAt(beginIndex - 1) == ' ') {
                    --beginIndex;
                }
                n = beginIndex;
            }
            else {
                final int index = s.indexOf(32, 1);
                if (index <= 0) {
                    throw DbException.get(22007, "TIME WITH TIME ZONE", s);
                }
                timeZoneProvider = TimeZoneProvider.ofId(s.substring(index + 1));
                n = index;
            }
            if (!timeZoneProvider.hasFixedOffset()) {
                throw DbException.get(22007, "TIME WITH TIME ZONE", s);
            }
        }
        return ValueTimeTimeZone.fromNanos(parseTimeNanos(s, 0, n), timeZoneProvider.getTimeZoneOffsetUTC(0L));
    }
    
    public static long getEpochSeconds(final long n, final long n2, final int n3) {
        return absoluteDayFromDateValue(n) * 86400L + n2 / 1000000000L - n3;
    }
    
    public static long[] dateAndTimeFromValue(final Value value, final CastDataProvider castDataProvider) {
        long n = 1008673L;
        long n2 = 0L;
        if (value instanceof ValueTimestamp) {
            final ValueTimestamp valueTimestamp = (ValueTimestamp)value;
            n = valueTimestamp.getDateValue();
            n2 = valueTimestamp.getTimeNanos();
        }
        else if (value instanceof ValueDate) {
            n = ((ValueDate)value).getDateValue();
        }
        else if (value instanceof ValueTime) {
            n2 = ((ValueTime)value).getNanos();
        }
        else if (value instanceof ValueTimestampTimeZone) {
            final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value;
            n = valueTimestampTimeZone.getDateValue();
            n2 = valueTimestampTimeZone.getTimeNanos();
        }
        else if (value instanceof ValueTimeTimeZone) {
            n2 = ((ValueTimeTimeZone)value).getNanos();
        }
        else {
            final ValueTimestamp valueTimestamp2 = (ValueTimestamp)value.convertTo(TypeInfo.TYPE_TIMESTAMP, castDataProvider);
            n = valueTimestamp2.getDateValue();
            n2 = valueTimestamp2.getTimeNanos();
        }
        return new long[] { n, n2 };
    }
    
    public static Value dateTimeToValue(final Value value, final long n, final long n2) {
        switch (value.getValueType()) {
            case 17: {
                return ValueDate.fromDateValue(n);
            }
            case 18: {
                return ValueTime.fromNanos(n2);
            }
            case 19: {
                return ValueTimeTimeZone.fromNanos(n2, ((ValueTimeTimeZone)value).getTimeZoneOffsetSeconds());
            }
            default: {
                return ValueTimestamp.fromDateValueAndNanos(n, n2);
            }
            case 21: {
                return ValueTimestampTimeZone.fromDateValueAndNanos(n, n2, ((ValueTimestampTimeZone)value).getTimeZoneOffsetSeconds());
            }
        }
    }
    
    public static int getDayOfWeek(final long n, final int n2) {
        return getDayOfWeekFromAbsolute(absoluteDayFromDateValue(n), n2);
    }
    
    public static int getDayOfWeekFromAbsolute(final long n, final int n2) {
        return (n >= 0L) ? ((int)((n - n2 + 11L) % 7L) + 1) : ((int)((n - n2 - 2L) % 7L) + 7);
    }
    
    public static int getDayOfYear(final long n) {
        final int monthFromDateValue = monthFromDateValue(n);
        int n2 = (367 * monthFromDateValue - 362) / 12 + dayFromDateValue(n);
        if (monthFromDateValue > 2) {
            --n2;
            final long n3 = yearFromDateValue(n);
            if ((n3 & 0x3L) != 0x0L || (n3 % 100L == 0L && n3 % 400L != 0L)) {
                --n2;
            }
        }
        return n2;
    }
    
    public static int getIsoDayOfWeek(final long n) {
        return getDayOfWeek(n, 1);
    }
    
    public static int getIsoWeekOfYear(final long n) {
        return getWeekOfYear(n, 1, 4);
    }
    
    public static int getIsoWeekYear(final long n) {
        return getWeekYear(n, 1, 4);
    }
    
    public static int getSundayDayOfWeek(final long n) {
        return getDayOfWeek(n, 0);
    }
    
    public static int getWeekOfYear(final long n, final int n2, final int n3) {
        final long absoluteDayFromDateValue = absoluteDayFromDateValue(n);
        final int yearFromDateValue = yearFromDateValue(n);
        long n4 = getWeekYearAbsoluteStart(yearFromDateValue, n2, n3);
        if (absoluteDayFromDateValue - n4 < 0L) {
            n4 = getWeekYearAbsoluteStart(yearFromDateValue - 1, n2, n3);
        }
        else if (monthFromDateValue(n) == 12 && 24 + n3 < dayFromDateValue(n) && absoluteDayFromDateValue >= getWeekYearAbsoluteStart(yearFromDateValue + 1, n2, n3)) {
            return 1;
        }
        return (int)((absoluteDayFromDateValue - n4) / 7L) + 1;
    }
    
    public static long getWeekYearAbsoluteStart(final int n, final int n2, final int n3) {
        final long absoluteDayFromYear = absoluteDayFromYear(n);
        final int n4 = 8 - getDayOfWeekFromAbsolute(absoluteDayFromYear, n2);
        long n5 = absoluteDayFromYear + n4;
        if (n4 >= n3) {
            n5 -= 7L;
        }
        return n5;
    }
    
    public static int getWeekYear(final long n, final int n2, final int n3) {
        final long absoluteDayFromDateValue = absoluteDayFromDateValue(n);
        final int yearFromDateValue = yearFromDateValue(n);
        if (absoluteDayFromDateValue < getWeekYearAbsoluteStart(yearFromDateValue, n2, n3)) {
            return yearFromDateValue - 1;
        }
        if (monthFromDateValue(n) == 12 && 24 + n3 < dayFromDateValue(n) && absoluteDayFromDateValue >= getWeekYearAbsoluteStart(yearFromDateValue + 1, n2, n3)) {
            return yearFromDateValue + 1;
        }
        return yearFromDateValue;
    }
    
    public static int getDaysInMonth(final int n, final int n2) {
        if (n2 != 2) {
            return DateTimeUtils.NORMAL_DAYS_PER_MONTH[n2];
        }
        return ((n & 0x3) == 0x0 && (n % 100 != 0 || n % 400 == 0)) ? 29 : 28;
    }
    
    public static boolean isValidDate(final int n, final int n2, final int n3) {
        return n2 >= 1 && n2 <= 12 && n3 >= 1 && n3 <= getDaysInMonth(n, n2);
    }
    
    public static int yearFromDateValue(final long n) {
        return (int)(n >>> 9);
    }
    
    public static int monthFromDateValue(final long n) {
        return (int)(n >>> 5) & 0xF;
    }
    
    public static int dayFromDateValue(final long n) {
        return (int)(n & 0x1FL);
    }
    
    public static long dateValue(final long n, final int n2, final int n3) {
        return n << 9 | (long)(n2 << 5) | (long)n3;
    }
    
    public static long dateValueFromDenormalizedDate(final long n, final long n2, int n3) {
        final long n4 = n2 - 1L;
        long n5 = n4 / 12L;
        if (n4 < 0L && n5 * 12L != n4) {
            --n5;
        }
        final int n6 = (int)(n + n5);
        final int n7 = (int)(n2 - n5 * 12L);
        if (n3 < 1) {
            n3 = 1;
        }
        else {
            final int daysInMonth = getDaysInMonth(n6, n7);
            if (n3 > daysInMonth) {
                n3 = daysInMonth;
            }
        }
        return dateValue(n6, n7, n3);
    }
    
    public static long dateValueFromLocalSeconds(final long n) {
        long n2 = n / 86400L;
        if (n < 0L && n2 * 86400L != n) {
            --n2;
        }
        return dateValueFromAbsoluteDay(n2);
    }
    
    public static long nanosFromLocalSeconds(long n) {
        n %= 86400L;
        if (n < 0L) {
            n += 86400L;
        }
        return n * 1000000000L;
    }
    
    public static long normalizeNanosOfDay(long n) {
        n %= 86400000000000L;
        if (n < 0L) {
            n += 86400000000000L;
        }
        return n;
    }
    
    public static long absoluteDayFromYear(final long n) {
        final long n2 = 365L * n - 719528L;
        long n3;
        if (n >= 0L) {
            n3 = n2 + ((n + 3L) / 4L - (n + 99L) / 100L + (n + 399L) / 400L);
        }
        else {
            n3 = n2 - (n / -4L - n / -100L + n / -400L);
        }
        return n3;
    }
    
    public static long absoluteDayFromDateValue(final long n) {
        return absoluteDay(yearFromDateValue(n), monthFromDateValue(n), dayFromDateValue(n));
    }
    
    static long absoluteDay(final long n, final int n2, final int n3) {
        long n4 = absoluteDayFromYear(n) + (367 * n2 - 362) / 12 + n3 - 1L;
        if (n2 > 2) {
            --n4;
            if ((n & 0x3L) != 0x0L || (n % 100L == 0L && n % 400L != 0L)) {
                --n4;
            }
        }
        return n4;
    }
    
    public static long dateValueFromAbsoluteDay(final long n) {
        long n2 = n + 719468L;
        long n3 = 0L;
        if (n2 < 0L) {
            final long n4 = (n2 + 1L) / 146097L - 1L;
            n2 -= n4 * 146097L;
            n3 = n4 * 400L;
        }
        long n5 = (400L * n2 + 591L) / 146097L;
        int n6 = (int)(n2 - (365L * n5 + n5 / 4L - n5 / 100L + n5 / 400L));
        if (n6 < 0) {
            --n5;
            n6 = (int)(n2 - (365L * n5 + n5 / 4L - n5 / 100L + n5 / 400L));
        }
        long n7 = n5 + n3;
        int n8 = (n6 * 5 + 2) / 153;
        final int n9 = n6 - ((n8 * 306 + 5) / 10 - 1);
        if (n8 >= 10) {
            ++n7;
            n8 -= 12;
        }
        return dateValue(n7, n8 + 3, n9);
    }
    
    public static long incrementDateValue(final long n) {
        final int dayFromDateValue = dayFromDateValue(n);
        if (dayFromDateValue < 28) {
            return n + 1L;
        }
        int yearFromDateValue = yearFromDateValue(n);
        int monthFromDateValue = monthFromDateValue(n);
        if (dayFromDateValue < getDaysInMonth(yearFromDateValue, monthFromDateValue)) {
            return n + 1L;
        }
        if (monthFromDateValue < 12) {
            ++monthFromDateValue;
        }
        else {
            monthFromDateValue = 1;
            ++yearFromDateValue;
        }
        return dateValue(yearFromDateValue, monthFromDateValue, 1);
    }
    
    public static long decrementDateValue(final long n) {
        if (dayFromDateValue(n) > 1) {
            return n - 1L;
        }
        int yearFromDateValue = yearFromDateValue(n);
        int monthFromDateValue = monthFromDateValue(n);
        if (monthFromDateValue > 1) {
            --monthFromDateValue;
        }
        else {
            monthFromDateValue = 12;
            --yearFromDateValue;
        }
        return dateValue(yearFromDateValue, monthFromDateValue, getDaysInMonth(yearFromDateValue, monthFromDateValue));
    }
    
    public static StringBuilder appendDate(final StringBuilder sb, final long n) {
        int yearFromDateValue = yearFromDateValue(n);
        if (yearFromDateValue < 1000 && yearFromDateValue > -1000) {
            if (yearFromDateValue < 0) {
                sb.append('-');
                yearFromDateValue = -yearFromDateValue;
            }
            StringUtils.appendZeroPadded(sb, 4, yearFromDateValue);
        }
        else {
            sb.append(yearFromDateValue);
        }
        StringUtils.appendTwoDigits(sb.append('-'), monthFromDateValue(n)).append('-');
        return StringUtils.appendTwoDigits(sb, dayFromDateValue(n));
    }
    
    public static StringBuilder appendTime(final StringBuilder sb, long n) {
        if (n < 0L) {
            sb.append('-');
            n = -n;
        }
        final long n2 = -n / -1000000000L;
        n -= n2 * 1000000000L;
        final int n3 = (int)(n2 / 60L);
        final long n4 = n2 - n3 * 60;
        final int n5 = n3 / 60;
        final int n6 = n3 - n5 * 60;
        StringUtils.appendTwoDigits(sb, n5).append(':');
        StringUtils.appendTwoDigits(sb, n6).append(':');
        StringUtils.appendTwoDigits(sb, (int)n4);
        return appendNanos(sb, (int)n);
    }
    
    static StringBuilder appendNanos(final StringBuilder sb, int i) {
        if (i > 0) {
            sb.append('.');
            for (int n = 1; i < DateTimeUtils.FRACTIONAL_SECONDS_TABLE[n]; ++n) {
                sb.append('0');
            }
            if (i % 1000 == 0) {
                i /= 1000;
                if (i % 1000 == 0) {
                    i /= 1000;
                }
            }
            if (i % 10 == 0) {
                i /= 10;
                if (i % 10 == 0) {
                    i /= 10;
                }
            }
            sb.append(i);
        }
        return sb;
    }
    
    public static StringBuilder appendTimeZone(final StringBuilder sb, int n) {
        if (n < 0) {
            sb.append('-');
            n = -n;
        }
        else {
            sb.append('+');
        }
        final int n2 = n / 3600;
        StringUtils.appendTwoDigits(sb, n2);
        n -= n2 * 3600;
        if (n != 0) {
            final int n3 = n / 60;
            StringUtils.appendTwoDigits(sb.append(':'), n3);
            n -= n3 * 60;
            if (n != 0) {
                StringUtils.appendTwoDigits(sb.append(':'), n);
            }
        }
        return sb;
    }
    
    public static String timeZoneNameFromOffsetSeconds(int n) {
        if (n == 0) {
            return "UTC";
        }
        final StringBuilder sb = new StringBuilder(12);
        sb.append("GMT");
        if (n < 0) {
            sb.append('-');
            n = -n;
        }
        else {
            sb.append('+');
        }
        StringUtils.appendTwoDigits(sb, n / 3600).append(':');
        n %= 3600;
        StringUtils.appendTwoDigits(sb, n / 60);
        n %= 60;
        if (n != 0) {
            sb.append(':');
            StringUtils.appendTwoDigits(sb, n);
        }
        return sb.toString();
    }
    
    public static long convertScale(long n, final int n2, final long n3) {
        if (n2 >= 9) {
            return n;
        }
        final int n4 = DateTimeUtils.FRACTIONAL_SECONDS_TABLE[n2];
        final long n5 = n % n4;
        if (n5 >= n4 >>> 1) {
            n += n4;
        }
        long n6 = n - n5;
        if (n6 >= n3) {
            n6 = n3 - n4;
        }
        return n6;
    }
    
    public static ValueTimestampTimeZone timestampTimeZoneAtOffset(long n, long n2, final int n3, final int n4) {
        n2 += (n4 - n3) * 1000000000L;
        if (n2 < 0L) {
            n2 += 86400000000000L;
            n = decrementDateValue(n);
            if (n2 < 0L) {
                n2 += 86400000000000L;
                n = decrementDateValue(n);
            }
        }
        else if (n2 >= 86400000000000L) {
            n2 -= 86400000000000L;
            n = incrementDateValue(n);
            if (n2 >= 86400000000000L) {
                n2 -= 86400000000000L;
                n = incrementDateValue(n);
            }
        }
        return ValueTimestampTimeZone.fromDateValueAndNanos(n, n2, n4);
    }
    
    static {
        NORMAL_DAYS_PER_MONTH = new int[] { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
        FRACTIONAL_SECONDS_TABLE = new int[] { 1000000000, 100000000, 10000000, 1000000, 100000, 10000, 1000, 100, 10, 1 };
    }
}
