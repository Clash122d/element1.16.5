// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import java.math.BigInteger;

public class IntervalUtils
{
    private static final BigInteger NANOS_PER_SECOND_BI;
    private static final BigInteger NANOS_PER_MINUTE_BI;
    private static final BigInteger NANOS_PER_HOUR_BI;
    public static final BigInteger NANOS_PER_DAY_BI;
    private static final BigInteger MONTHS_PER_YEAR_BI;
    private static final BigInteger HOURS_PER_DAY_BI;
    private static final BigInteger MINUTES_PER_DAY_BI;
    private static final BigInteger MINUTES_PER_HOUR_BI;
    private static final BigInteger LEADING_MIN;
    private static final BigInteger LEADING_MAX;
    
    private IntervalUtils() {
    }
    
    public static ValueInterval parseFormattedInterval(final IntervalQualifier intervalQualifier, final String s) {
        final int skipWS = skipWS(s, 0);
        if (!s.regionMatches(true, skipWS, "INTERVAL", 0, 8)) {
            return parseInterval(intervalQualifier, false, s);
        }
        int i = skipWS(s, skipWS + 8);
        boolean b = false;
        char c = s.charAt(i);
        if (c == '-') {
            b = true;
            i = skipWS(s, i + 1);
            c = s.charAt(i);
        }
        else if (c == '+') {
            i = skipWS(s, i + 1);
            c = s.charAt(i);
        }
        if (c != '\'') {
            throw new IllegalArgumentException(s);
        }
        final int beginIndex = ++i;
        final int length = s.length();
        while (i != length) {
            if (s.charAt(i) == '\'') {
                final String substring = s.substring(beginIndex, i);
                int toffset = skipWS(s, i + 1);
                if (s.regionMatches(true, toffset, "YEAR", 0, 4)) {
                    toffset += 4;
                    int skipWSEnd = skipWSEnd(s, toffset);
                    if (skipWSEnd == length) {
                        return parseInterval(IntervalQualifier.YEAR, b, substring);
                    }
                    if (skipWSEnd > toffset && s.regionMatches(true, skipWSEnd, "TO", 0, 2)) {
                        skipWSEnd += 2;
                        toffset = skipWS(s, skipWSEnd);
                        if (toffset > skipWSEnd && s.regionMatches(true, toffset, "MONTH", 0, 5) && skipWSEnd(s, toffset + 5) == length) {
                            return parseInterval(IntervalQualifier.YEAR_TO_MONTH, b, substring);
                        }
                    }
                }
                else if (s.regionMatches(true, toffset, "MONTH", 0, 5) && skipWSEnd(s, toffset + 5) == length) {
                    return parseInterval(IntervalQualifier.MONTH, b, substring);
                }
                if (s.regionMatches(true, toffset, "DAY", 0, 3)) {
                    toffset += 3;
                    int skipWSEnd2 = skipWSEnd(s, toffset);
                    if (skipWSEnd2 == length) {
                        return parseInterval(IntervalQualifier.DAY, b, substring);
                    }
                    if (skipWSEnd2 > toffset && s.regionMatches(true, skipWSEnd2, "TO", 0, 2)) {
                        skipWSEnd2 += 2;
                        toffset = skipWS(s, skipWSEnd2);
                        if (toffset > skipWSEnd2) {
                            if (s.regionMatches(true, toffset, "HOUR", 0, 4)) {
                                if (skipWSEnd(s, toffset + 4) == length) {
                                    return parseInterval(IntervalQualifier.DAY_TO_HOUR, b, substring);
                                }
                            }
                            else if (s.regionMatches(true, toffset, "MINUTE", 0, 6)) {
                                if (skipWSEnd(s, toffset + 6) == length) {
                                    return parseInterval(IntervalQualifier.DAY_TO_MINUTE, b, substring);
                                }
                            }
                            else if (s.regionMatches(true, toffset, "SECOND", 0, 6) && skipWSEnd(s, toffset + 6) == length) {
                                return parseInterval(IntervalQualifier.DAY_TO_SECOND, b, substring);
                            }
                        }
                    }
                }
                if (s.regionMatches(true, toffset, "HOUR", 0, 4)) {
                    toffset += 4;
                    int skipWSEnd3 = skipWSEnd(s, toffset);
                    if (skipWSEnd3 == length) {
                        return parseInterval(IntervalQualifier.HOUR, b, substring);
                    }
                    if (skipWSEnd3 > toffset && s.regionMatches(true, skipWSEnd3, "TO", 0, 2)) {
                        skipWSEnd3 += 2;
                        toffset = skipWS(s, skipWSEnd3);
                        if (toffset > skipWSEnd3) {
                            if (s.regionMatches(true, toffset, "MINUTE", 0, 6)) {
                                if (skipWSEnd(s, toffset + 6) == length) {
                                    return parseInterval(IntervalQualifier.HOUR_TO_MINUTE, b, substring);
                                }
                            }
                            else if (s.regionMatches(true, toffset, "SECOND", 0, 6) && skipWSEnd(s, toffset + 6) == length) {
                                return parseInterval(IntervalQualifier.HOUR_TO_SECOND, b, substring);
                            }
                        }
                    }
                }
                if (s.regionMatches(true, toffset, "MINUTE", 0, 6)) {
                    toffset += 6;
                    int skipWSEnd4 = skipWSEnd(s, toffset);
                    if (skipWSEnd4 == length) {
                        return parseInterval(IntervalQualifier.MINUTE, b, substring);
                    }
                    if (skipWSEnd4 > toffset && s.regionMatches(true, skipWSEnd4, "TO", 0, 2)) {
                        skipWSEnd4 += 2;
                        toffset = skipWS(s, skipWSEnd4);
                        if (toffset > skipWSEnd4 && s.regionMatches(true, toffset, "SECOND", 0, 6) && skipWSEnd(s, toffset + 6) == length) {
                            return parseInterval(IntervalQualifier.MINUTE_TO_SECOND, b, substring);
                        }
                    }
                }
                if (s.regionMatches(true, toffset, "SECOND", 0, 6) && skipWSEnd(s, toffset + 6) == length) {
                    return parseInterval(IntervalQualifier.SECOND, b, substring);
                }
                throw new IllegalArgumentException(s);
            }
            else {
                ++i;
            }
        }
        throw new IllegalArgumentException(s);
    }
    
    private static int skipWS(final String s, int i) {
        while (i != s.length()) {
            if (!Character.isWhitespace(s.charAt(i))) {
                return i;
            }
            ++i;
        }
        throw new IllegalArgumentException(s);
    }
    
    private static int skipWSEnd(final String s, int i) {
        while (i != s.length()) {
            if (!Character.isWhitespace(s.charAt(i))) {
                return i;
            }
            ++i;
        }
        return i;
    }
    
    public static ValueInterval parseInterval(final IntervalQualifier intervalQualifier, final boolean b, final String s) {
        long n = 0L;
        long intervalRemainingSeconds = 0L;
        switch (intervalQualifier) {
            case YEAR:
            case MONTH:
            case DAY:
            case HOUR:
            case MINUTE: {
                n = parseIntervalLeading(s, 0, s.length(), b);
                intervalRemainingSeconds = 0L;
                break;
            }
            case SECOND: {
                final int index = s.indexOf(46);
                if (index < 0) {
                    n = parseIntervalLeading(s, 0, s.length(), b);
                    intervalRemainingSeconds = 0L;
                    break;
                }
                n = parseIntervalLeading(s, 0, index, b);
                intervalRemainingSeconds = DateTimeUtils.parseNanos(s, index + 1, s.length());
                break;
            }
            case YEAR_TO_MONTH: {
                return parseInterval2(intervalQualifier, s, '-', 11, b);
            }
            case DAY_TO_HOUR: {
                return parseInterval2(intervalQualifier, s, ' ', 23, b);
            }
            case DAY_TO_MINUTE: {
                final int index2 = s.indexOf(32);
                if (index2 < 0) {
                    n = parseIntervalLeading(s, 0, s.length(), b);
                    intervalRemainingSeconds = 0L;
                    break;
                }
                n = parseIntervalLeading(s, 0, index2, b);
                final int index3 = s.indexOf(58, index2 + 1);
                if (index3 < 0) {
                    intervalRemainingSeconds = parseIntervalRemaining(s, index2 + 1, s.length(), 23) * 60L;
                }
                else {
                    intervalRemainingSeconds = parseIntervalRemaining(s, index2 + 1, index3, 23) * 60L + parseIntervalRemaining(s, index3 + 1, s.length(), 59);
                }
                break;
            }
            case DAY_TO_SECOND: {
                final int index4 = s.indexOf(32);
                if (index4 < 0) {
                    n = parseIntervalLeading(s, 0, s.length(), b);
                    intervalRemainingSeconds = 0L;
                    break;
                }
                n = parseIntervalLeading(s, 0, index4, b);
                final int index5 = s.indexOf(58, index4 + 1);
                if (index5 < 0) {
                    intervalRemainingSeconds = parseIntervalRemaining(s, index4 + 1, s.length(), 23) * 3600000000000L;
                }
                else {
                    final int index6 = s.indexOf(58, index5 + 1);
                    if (index6 < 0) {
                        intervalRemainingSeconds = parseIntervalRemaining(s, index4 + 1, index5, 23) * 3600000000000L + parseIntervalRemaining(s, index5 + 1, s.length(), 59) * 60000000000L;
                    }
                    else {
                        intervalRemainingSeconds = parseIntervalRemaining(s, index4 + 1, index5, 23) * 3600000000000L + parseIntervalRemaining(s, index5 + 1, index6, 59) * 60000000000L + parseIntervalRemainingSeconds(s, index6 + 1);
                    }
                }
                break;
            }
            case HOUR_TO_MINUTE: {
                return parseInterval2(intervalQualifier, s, ':', 59, b);
            }
            case HOUR_TO_SECOND: {
                final int index7 = s.indexOf(58);
                if (index7 < 0) {
                    n = parseIntervalLeading(s, 0, s.length(), b);
                    intervalRemainingSeconds = 0L;
                    break;
                }
                n = parseIntervalLeading(s, 0, index7, b);
                final int index8 = s.indexOf(58, index7 + 1);
                if (index8 < 0) {
                    intervalRemainingSeconds = parseIntervalRemaining(s, index7 + 1, s.length(), 59) * 60000000000L;
                }
                else {
                    intervalRemainingSeconds = parseIntervalRemaining(s, index7 + 1, index8, 59) * 60000000000L + parseIntervalRemainingSeconds(s, index8 + 1);
                }
                break;
            }
            case MINUTE_TO_SECOND: {
                final int index9 = s.indexOf(58);
                if (index9 < 0) {
                    n = parseIntervalLeading(s, 0, s.length(), b);
                    intervalRemainingSeconds = 0L;
                    break;
                }
                n = parseIntervalLeading(s, 0, index9, b);
                intervalRemainingSeconds = parseIntervalRemainingSeconds(s, index9 + 1);
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        final boolean b2 = n < 0L;
        if (b2) {
            if (n != Long.MIN_VALUE) {
                n = -n;
            }
            else {
                n = 0L;
            }
        }
        return ValueInterval.from(intervalQualifier, b2, n, intervalRemainingSeconds);
    }
    
    private static ValueInterval parseInterval2(final IntervalQualifier intervalQualifier, final String s, final char ch, final int n, final boolean b) {
        final int index = s.indexOf(ch, 1);
        long n2;
        long intervalRemaining;
        if (index < 0) {
            n2 = parseIntervalLeading(s, 0, s.length(), b);
            intervalRemaining = 0L;
        }
        else {
            n2 = parseIntervalLeading(s, 0, index, b);
            intervalRemaining = parseIntervalRemaining(s, index + 1, s.length(), n);
        }
        final boolean b2 = n2 < 0L;
        if (b2) {
            if (n2 != Long.MIN_VALUE) {
                n2 = -n2;
            }
            else {
                n2 = 0L;
            }
        }
        return ValueInterval.from(intervalQualifier, b2, n2, intervalRemaining);
    }
    
    private static long parseIntervalLeading(final String s, final int n, final int endIndex, final boolean b) {
        final long long1 = Long.parseLong(s.substring(n, endIndex));
        if (long1 == 0L) {
            return (b ^ s.charAt(n) == '-') ? Long.MIN_VALUE : 0L;
        }
        return b ? (-long1) : long1;
    }
    
    private static long parseIntervalRemaining(final String s, final int n, final int n2, final int n3) {
        final int uInt31 = StringUtils.parseUInt31(s, n, n2);
        if (uInt31 > n3) {
            throw new IllegalArgumentException(s);
        }
        return uInt31;
    }
    
    private static long parseIntervalRemainingSeconds(final String s, final int n) {
        final int index = s.indexOf(46, n + 1);
        int n2;
        int nanos;
        if (index < 0) {
            n2 = StringUtils.parseUInt31(s, n, s.length());
            nanos = 0;
        }
        else {
            n2 = StringUtils.parseUInt31(s, n, index);
            nanos = DateTimeUtils.parseNanos(s, index + 1, s.length());
        }
        if (n2 > 59) {
            throw new IllegalArgumentException(s);
        }
        return n2 * 1000000000L + nanos;
    }
    
    public static StringBuilder appendInterval(final StringBuilder sb, final IntervalQualifier obj, final boolean b, final long lng, final long lng2) {
        sb.append("INTERVAL '");
        if (b) {
            sb.append('-');
        }
        switch (obj) {
            case YEAR:
            case MONTH:
            case DAY:
            case HOUR:
            case MINUTE: {
                sb.append(lng);
                break;
            }
            case SECOND: {
                DateTimeUtils.appendNanos(sb.append(lng), (int)lng2);
                break;
            }
            case YEAR_TO_MONTH: {
                sb.append(lng).append('-').append(lng2);
                break;
            }
            case DAY_TO_HOUR: {
                sb.append(lng).append(' ');
                StringUtils.appendTwoDigits(sb, (int)lng2);
                break;
            }
            case DAY_TO_MINUTE: {
                sb.append(lng).append(' ');
                final int n = (int)lng2;
                StringUtils.appendTwoDigits(sb, n / 60).append(':');
                StringUtils.appendTwoDigits(sb, n % 60);
                break;
            }
            case DAY_TO_SECOND: {
                final long n2 = lng2 % 60000000000L;
                final int n3 = (int)(lng2 / 60000000000L);
                sb.append(lng).append(' ');
                StringUtils.appendTwoDigits(sb, n3 / 60).append(':');
                StringUtils.appendTwoDigits(sb, n3 % 60).append(':');
                StringUtils.appendTwoDigits(sb, (int)(n2 / 1000000000L));
                DateTimeUtils.appendNanos(sb, (int)(n2 % 1000000000L));
                break;
            }
            case HOUR_TO_MINUTE: {
                sb.append(lng).append(':');
                StringUtils.appendTwoDigits(sb, (int)lng2);
                break;
            }
            case HOUR_TO_SECOND: {
                sb.append(lng).append(':');
                StringUtils.appendTwoDigits(sb, (int)(lng2 / 60000000000L)).append(':');
                final long n4 = lng2 % 60000000000L;
                StringUtils.appendTwoDigits(sb, (int)(n4 / 1000000000L));
                DateTimeUtils.appendNanos(sb, (int)(n4 % 1000000000L));
                break;
            }
            case MINUTE_TO_SECOND: {
                sb.append(lng).append(':');
                StringUtils.appendTwoDigits(sb, (int)(lng2 / 1000000000L));
                DateTimeUtils.appendNanos(sb, (int)(lng2 % 1000000000L));
                break;
            }
        }
        return sb.append("' ").append(obj);
    }
    
    public static BigInteger intervalToAbsolute(final ValueInterval valueInterval) {
        BigInteger bigInteger = null;
        switch (valueInterval.getQualifier()) {
            case YEAR: {
                bigInteger = BigInteger.valueOf(valueInterval.getLeading()).multiply(IntervalUtils.MONTHS_PER_YEAR_BI);
                break;
            }
            case MONTH: {
                bigInteger = BigInteger.valueOf(valueInterval.getLeading());
                break;
            }
            case DAY: {
                bigInteger = BigInteger.valueOf(valueInterval.getLeading()).multiply(IntervalUtils.NANOS_PER_DAY_BI);
                break;
            }
            case HOUR: {
                bigInteger = BigInteger.valueOf(valueInterval.getLeading()).multiply(IntervalUtils.NANOS_PER_HOUR_BI);
                break;
            }
            case MINUTE: {
                bigInteger = BigInteger.valueOf(valueInterval.getLeading()).multiply(IntervalUtils.NANOS_PER_MINUTE_BI);
                break;
            }
            case SECOND: {
                bigInteger = intervalToAbsolute(valueInterval, IntervalUtils.NANOS_PER_SECOND_BI);
                break;
            }
            case YEAR_TO_MONTH: {
                bigInteger = intervalToAbsolute(valueInterval, IntervalUtils.MONTHS_PER_YEAR_BI);
                break;
            }
            case DAY_TO_HOUR: {
                bigInteger = intervalToAbsolute(valueInterval, IntervalUtils.HOURS_PER_DAY_BI, IntervalUtils.NANOS_PER_HOUR_BI);
                break;
            }
            case DAY_TO_MINUTE: {
                bigInteger = intervalToAbsolute(valueInterval, IntervalUtils.MINUTES_PER_DAY_BI, IntervalUtils.NANOS_PER_MINUTE_BI);
                break;
            }
            case DAY_TO_SECOND: {
                bigInteger = intervalToAbsolute(valueInterval, IntervalUtils.NANOS_PER_DAY_BI);
                break;
            }
            case HOUR_TO_MINUTE: {
                bigInteger = intervalToAbsolute(valueInterval, IntervalUtils.MINUTES_PER_HOUR_BI, IntervalUtils.NANOS_PER_MINUTE_BI);
                break;
            }
            case HOUR_TO_SECOND: {
                bigInteger = intervalToAbsolute(valueInterval, IntervalUtils.NANOS_PER_HOUR_BI);
                break;
            }
            case MINUTE_TO_SECOND: {
                bigInteger = intervalToAbsolute(valueInterval, IntervalUtils.NANOS_PER_MINUTE_BI);
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        return valueInterval.isNegative() ? bigInteger.negate() : bigInteger;
    }
    
    private static BigInteger intervalToAbsolute(final ValueInterval valueInterval, final BigInteger bigInteger, final BigInteger val) {
        return intervalToAbsolute(valueInterval, bigInteger).multiply(val);
    }
    
    private static BigInteger intervalToAbsolute(final ValueInterval valueInterval, final BigInteger val) {
        return BigInteger.valueOf(valueInterval.getLeading()).multiply(val).add(BigInteger.valueOf(valueInterval.getRemaining()));
    }
    
    public static ValueInterval intervalFromAbsolute(final IntervalQualifier intervalQualifier, final BigInteger bigInteger) {
        switch (intervalQualifier) {
            case YEAR: {
                return ValueInterval.from(intervalQualifier, bigInteger.signum() < 0, leadingExact(bigInteger.divide(IntervalUtils.MONTHS_PER_YEAR_BI)), 0L);
            }
            case MONTH: {
                return ValueInterval.from(intervalQualifier, bigInteger.signum() < 0, leadingExact(bigInteger), 0L);
            }
            case DAY: {
                return ValueInterval.from(intervalQualifier, bigInteger.signum() < 0, leadingExact(bigInteger.divide(IntervalUtils.NANOS_PER_DAY_BI)), 0L);
            }
            case HOUR: {
                return ValueInterval.from(intervalQualifier, bigInteger.signum() < 0, leadingExact(bigInteger.divide(IntervalUtils.NANOS_PER_HOUR_BI)), 0L);
            }
            case MINUTE: {
                return ValueInterval.from(intervalQualifier, bigInteger.signum() < 0, leadingExact(bigInteger.divide(IntervalUtils.NANOS_PER_MINUTE_BI)), 0L);
            }
            case SECOND: {
                return intervalFromAbsolute(intervalQualifier, bigInteger, IntervalUtils.NANOS_PER_SECOND_BI);
            }
            case YEAR_TO_MONTH: {
                return intervalFromAbsolute(intervalQualifier, bigInteger, IntervalUtils.MONTHS_PER_YEAR_BI);
            }
            case DAY_TO_HOUR: {
                return intervalFromAbsolute(intervalQualifier, bigInteger.divide(IntervalUtils.NANOS_PER_HOUR_BI), IntervalUtils.HOURS_PER_DAY_BI);
            }
            case DAY_TO_MINUTE: {
                return intervalFromAbsolute(intervalQualifier, bigInteger.divide(IntervalUtils.NANOS_PER_MINUTE_BI), IntervalUtils.MINUTES_PER_DAY_BI);
            }
            case DAY_TO_SECOND: {
                return intervalFromAbsolute(intervalQualifier, bigInteger, IntervalUtils.NANOS_PER_DAY_BI);
            }
            case HOUR_TO_MINUTE: {
                return intervalFromAbsolute(intervalQualifier, bigInteger.divide(IntervalUtils.NANOS_PER_MINUTE_BI), IntervalUtils.MINUTES_PER_HOUR_BI);
            }
            case HOUR_TO_SECOND: {
                return intervalFromAbsolute(intervalQualifier, bigInteger, IntervalUtils.NANOS_PER_HOUR_BI);
            }
            case MINUTE_TO_SECOND: {
                return intervalFromAbsolute(intervalQualifier, bigInteger, IntervalUtils.NANOS_PER_MINUTE_BI);
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    private static ValueInterval intervalFromAbsolute(final IntervalQualifier intervalQualifier, final BigInteger bigInteger, final BigInteger val) {
        final BigInteger[] divideAndRemainder = bigInteger.divideAndRemainder(val);
        return ValueInterval.from(intervalQualifier, bigInteger.signum() < 0, leadingExact(divideAndRemainder[0]), Math.abs(divideAndRemainder[1].longValue()));
    }
    
    private static long leadingExact(final BigInteger bigInteger) {
        if (bigInteger.compareTo(IntervalUtils.LEADING_MAX) > 0 || bigInteger.compareTo(IntervalUtils.LEADING_MIN) < 0) {
            throw DbException.get(22003, bigInteger.toString());
        }
        return Math.abs(bigInteger.longValue());
    }
    
    public static boolean validateInterval(final IntervalQualifier intervalQualifier, final boolean b, final long i, final long j) {
        if (intervalQualifier == null) {
            throw new NullPointerException();
        }
        if (i == 0L && j == 0L) {
            return false;
        }
        long n = 0L;
        switch (intervalQualifier) {
            case YEAR:
            case MONTH:
            case DAY:
            case HOUR:
            case MINUTE: {
                n = 1L;
                break;
            }
            case SECOND: {
                n = 1000000000L;
                break;
            }
            case YEAR_TO_MONTH: {
                n = 12L;
                break;
            }
            case DAY_TO_HOUR: {
                n = 24L;
                break;
            }
            case DAY_TO_MINUTE: {
                n = 1440L;
                break;
            }
            case DAY_TO_SECOND: {
                n = 86400000000000L;
                break;
            }
            case HOUR_TO_MINUTE: {
                n = 60L;
                break;
            }
            case HOUR_TO_SECOND: {
                n = 3600000000000L;
                break;
            }
            case MINUTE_TO_SECOND: {
                n = 60000000000L;
                break;
            }
            default: {
                throw DbException.getInvalidValueException("interval", intervalQualifier);
            }
        }
        if (i < 0L || i >= 1000000000000000000L) {
            throw DbException.getInvalidValueException("interval", Long.toString(i));
        }
        if (j < 0L || j >= n) {
            throw DbException.getInvalidValueException("interval", Long.toString(j));
        }
        return b;
    }
    
    public static long yearsFromInterval(final IntervalQualifier intervalQualifier, final boolean b, final long n, final long n2) {
        if (intervalQualifier == IntervalQualifier.YEAR || intervalQualifier == IntervalQualifier.YEAR_TO_MONTH) {
            long n3 = n;
            if (b) {
                n3 = -n3;
            }
            return n3;
        }
        return 0L;
    }
    
    public static long monthsFromInterval(final IntervalQualifier intervalQualifier, final boolean b, final long n, final long n2) {
        long n3;
        if (intervalQualifier == IntervalQualifier.MONTH) {
            n3 = n;
        }
        else {
            if (intervalQualifier != IntervalQualifier.YEAR_TO_MONTH) {
                return 0L;
            }
            n3 = n2;
        }
        if (b) {
            n3 = -n3;
        }
        return n3;
    }
    
    public static long daysFromInterval(final IntervalQualifier intervalQualifier, final boolean b, final long n, final long n2) {
        switch (intervalQualifier) {
            case DAY:
            case DAY_TO_HOUR:
            case DAY_TO_MINUTE:
            case DAY_TO_SECOND: {
                long n3 = n;
                if (b) {
                    n3 = -n3;
                }
                return n3;
            }
            default: {
                return 0L;
            }
        }
    }
    
    public static long hoursFromInterval(final IntervalQualifier intervalQualifier, final boolean b, final long n, final long n2) {
        long n3 = 0L;
        switch (intervalQualifier) {
            case HOUR:
            case HOUR_TO_MINUTE:
            case HOUR_TO_SECOND: {
                n3 = n;
                break;
            }
            case DAY_TO_HOUR: {
                n3 = n2;
                break;
            }
            case DAY_TO_MINUTE: {
                n3 = n2 / 60L;
                break;
            }
            case DAY_TO_SECOND: {
                n3 = n2 / 3600000000000L;
                break;
            }
            default: {
                return 0L;
            }
        }
        if (b) {
            n3 = -n3;
        }
        return n3;
    }
    
    public static long minutesFromInterval(final IntervalQualifier intervalQualifier, final boolean b, final long n, final long n2) {
        long n3 = 0L;
        switch (intervalQualifier) {
            case MINUTE:
            case MINUTE_TO_SECOND: {
                n3 = n;
                break;
            }
            case DAY_TO_MINUTE: {
                n3 = n2 % 60L;
                break;
            }
            case DAY_TO_SECOND: {
                n3 = n2 / 60000000000L % 60L;
                break;
            }
            case HOUR_TO_MINUTE: {
                n3 = n2;
                break;
            }
            case HOUR_TO_SECOND: {
                n3 = n2 / 60000000000L;
                break;
            }
            default: {
                return 0L;
            }
        }
        if (b) {
            n3 = -n3;
        }
        return n3;
    }
    
    public static long nanosFromInterval(final IntervalQualifier intervalQualifier, final boolean b, final long n, final long n2) {
        long n3 = 0L;
        switch (intervalQualifier) {
            case SECOND: {
                n3 = n * 1000000000L + n2;
                break;
            }
            case DAY_TO_SECOND:
            case HOUR_TO_SECOND: {
                n3 = n2 % 60000000000L;
                break;
            }
            case MINUTE_TO_SECOND: {
                n3 = n2;
                break;
            }
            default: {
                return 0L;
            }
        }
        if (b) {
            n3 = -n3;
        }
        return n3;
    }
    
    static {
        NANOS_PER_SECOND_BI = BigInteger.valueOf(1000000000L);
        NANOS_PER_MINUTE_BI = BigInteger.valueOf(60000000000L);
        NANOS_PER_HOUR_BI = BigInteger.valueOf(3600000000000L);
        NANOS_PER_DAY_BI = BigInteger.valueOf(86400000000000L);
        MONTHS_PER_YEAR_BI = BigInteger.valueOf(12L);
        HOURS_PER_DAY_BI = BigInteger.valueOf(24L);
        MINUTES_PER_DAY_BI = BigInteger.valueOf(1440L);
        MINUTES_PER_HOUR_BI = BigInteger.valueOf(60L);
        LEADING_MIN = BigInteger.valueOf(-999999999999999999L);
        LEADING_MAX = BigInteger.valueOf(999999999999999999L);
    }
}
