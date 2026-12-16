// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

import org.apache.pdfbox.cos.COSString;
import java.util.GregorianCalendar;
import java.text.ParsePosition;
import java.util.Date;
import java.util.TimeZone;
import java.util.SimpleTimeZone;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Calendar;

public final class DateConverter
{
    private static final int MINUTES_PER_HOUR = 60;
    private static final int SECONDS_PER_MINUTE = 60;
    private static final int MILLIS_PER_MINUTE = 60000;
    private static final int MILLIS_PER_HOUR = 3600000;
    private static final int HALF_DAY = 43200000;
    private static final int DAY = 86400000;
    private static final String[] ALPHA_START_FORMATS;
    private static final String[] DIGIT_START_FORMATS;
    
    private DateConverter() {
    }
    
    public static String toString(final Calendar cal) {
        if (cal == null) {
            return null;
        }
        final String offset = formatTZoffset(cal.get(15) + cal.get(16), "'");
        return String.format(Locale.US, "D:%1$4tY%1$2tm%1$2td%1$2tH%1$2tM%1$2tS%2$s'", cal, offset);
    }
    
    public static String toISO8601(final Calendar cal) {
        final String offset = formatTZoffset(cal.get(15) + cal.get(16), ":");
        return String.format(Locale.US, "%1$4tY-%1$2tm-%1$2tdT%1$2tH:%1$2tM:%1$2tS%2$s", cal, offset);
    }
    
    private static int restrainTZoffset(long proposedOffset) {
        if (proposedOffset <= 50400000L && proposedOffset >= -50400000L) {
            return (int)proposedOffset;
        }
        proposedOffset = ((proposedOffset + 43200000L) % 86400000L + 86400000L) % 86400000L;
        if (proposedOffset == 0L) {
            return 43200000;
        }
        proposedOffset = (proposedOffset - 43200000L) % 43200000L;
        return (int)proposedOffset;
    }
    
    static String formatTZoffset(final long millis, final String sep) {
        final SimpleDateFormat sdf = new SimpleDateFormat("Z");
        sdf.setTimeZone(new SimpleTimeZone(restrainTZoffset(millis), "unknown"));
        final String tz = sdf.format(new Date());
        return tz.substring(0, 3) + sep + tz.substring(3);
    }
    
    private static int parseTimeField(final String text, final ParsePosition where, final int maxlen, final int remedy) {
        if (text == null) {
            return remedy;
        }
        int retval = 0;
        int index = where.getIndex();
        for (int limit = index + Math.min(maxlen, text.length() - index); index < limit; ++index) {
            final int cval = text.charAt(index) - '0';
            if (cval < 0) {
                break;
            }
            if (cval > 9) {
                break;
            }
            retval = retval * 10 + cval;
        }
        if (index == where.getIndex()) {
            return remedy;
        }
        where.setIndex(index);
        return retval;
    }
    
    private static char skipOptionals(final String text, final ParsePosition where, final String optionals) {
        char retval = ' ';
        char currch;
        while (where.getIndex() < text.length() && optionals.indexOf(currch = text.charAt(where.getIndex())) >= 0) {
            retval = ((currch != ' ') ? currch : retval);
            where.setIndex(where.getIndex() + 1);
        }
        return retval;
    }
    
    private static boolean skipString(final String text, final String victim, final ParsePosition where) {
        if (text.startsWith(victim, where.getIndex())) {
            where.setIndex(where.getIndex() + victim.length());
            return true;
        }
        return false;
    }
    
    static GregorianCalendar newGreg() {
        final GregorianCalendar retCal = new GregorianCalendar(Locale.ENGLISH);
        retCal.setTimeZone(new SimpleTimeZone(0, "UTC"));
        retCal.setLenient(false);
        retCal.set(14, 0);
        return retCal;
    }
    
    private static void adjustTimeZoneNicely(final GregorianCalendar cal, final TimeZone tz) {
        cal.setTimeZone(tz);
        final int offset = (cal.get(15) + cal.get(16)) / 60000;
        cal.add(12, -offset);
    }
    
    static boolean parseTZoffset(final String text, final GregorianCalendar cal, final ParsePosition initialWhere) {
        final ParsePosition where = new ParsePosition(initialWhere.getIndex());
        TimeZone tz = new SimpleTimeZone(0, "GMT");
        char sign = skipOptionals(text, where, "Z+- ");
        final boolean hadGMT = sign == 'Z' || skipString(text, "GMT", where) || skipString(text, "UTC", where);
        sign = (hadGMT ? skipOptionals(text, where, "+- ") : sign);
        final int tzHours = parseTimeField(text, where, 2, -999);
        skipOptionals(text, where, "': ");
        final int tzMin = parseTimeField(text, where, 2, 0);
        skipOptionals(text, where, "' ");
        if (tzHours != -999) {
            final int hrSign = (sign == '-') ? -1 : 1;
            tz.setRawOffset(restrainTZoffset(hrSign * (tzHours * 3600000 + tzMin * 60000L)));
            updateZoneId(tz);
        }
        else if (!hadGMT) {
            final String tzText = text.substring(initialWhere.getIndex()).trim();
            tz = TimeZone.getTimeZone(tzText);
            if ("GMT".equals(tz.getID())) {
                return false;
            }
            where.setIndex(text.length());
        }
        adjustTimeZoneNicely(cal, tz);
        initialWhere.setIndex(where.getIndex());
        return true;
    }
    
    private static void updateZoneId(final TimeZone tz) {
        int offset = tz.getRawOffset();
        char pm = '+';
        if (offset < 0) {
            pm = '-';
            offset = -offset;
        }
        final int hh = offset / 3600000;
        final int mm = offset % 3600000 / 60000;
        if (offset == 0) {
            tz.setID("GMT");
        }
        else if (pm == '+' && hh <= 12) {
            tz.setID(String.format(Locale.US, "GMT+%02d:%02d", hh, mm));
        }
        else if (pm == '-' && hh <= 14) {
            tz.setID(String.format(Locale.US, "GMT-%02d:%02d", hh, mm));
        }
        else {
            tz.setID("unknown");
        }
    }
    
    private static GregorianCalendar parseBigEndianDate(final String text, final ParsePosition initialWhere) {
        final ParsePosition where = new ParsePosition(initialWhere.getIndex());
        final int year = parseTimeField(text, where, 4, 0);
        if (where.getIndex() != 4 + initialWhere.getIndex()) {
            return null;
        }
        skipOptionals(text, where, "/- ");
        final int month = parseTimeField(text, where, 2, 1) - 1;
        skipOptionals(text, where, "/- ");
        final int day = parseTimeField(text, where, 2, 1);
        skipOptionals(text, where, " T");
        final int hour = parseTimeField(text, where, 2, 0);
        skipOptionals(text, where, ": ");
        final int minute = parseTimeField(text, where, 2, 0);
        skipOptionals(text, where, ": ");
        final int second = parseTimeField(text, where, 2, 0);
        final char nextC = skipOptionals(text, where, ".");
        if (nextC == '.') {
            parseTimeField(text, where, 19, 0);
        }
        final GregorianCalendar dest = newGreg();
        try {
            dest.set(year, month, day, hour, minute, second);
            dest.getTimeInMillis();
        }
        catch (final IllegalArgumentException ill) {
            return null;
        }
        initialWhere.setIndex(where.getIndex());
        skipOptionals(text, initialWhere, " ");
        return dest;
    }
    
    private static GregorianCalendar parseSimpleDate(final String text, final String[] fmts, final ParsePosition initialWhere) {
        for (final String fmt : fmts) {
            final ParsePosition where = new ParsePosition(initialWhere.getIndex());
            final SimpleDateFormat sdf = new SimpleDateFormat(fmt, Locale.ENGLISH);
            final GregorianCalendar retCal = newGreg();
            sdf.setCalendar(retCal);
            if (sdf.parse(text, where) != null) {
                initialWhere.setIndex(where.getIndex());
                skipOptionals(text, initialWhere, " ");
                return retCal;
            }
        }
        return null;
    }
    
    private static Calendar parseDate(final String text, final ParsePosition initialWhere) {
        if (text == null || text.isEmpty() || "D:".equals(text.trim())) {
            return null;
        }
        int longestLen = -999999;
        GregorianCalendar longestDate = null;
        final ParsePosition where = new ParsePosition(initialWhere.getIndex());
        skipOptionals(text, where, " ");
        final int startPosition = where.getIndex();
        GregorianCalendar retCal = parseBigEndianDate(text, where);
        if (retCal != null && (where.getIndex() == text.length() || parseTZoffset(text, retCal, where))) {
            final int whereLen = where.getIndex();
            if (whereLen == text.length()) {
                initialWhere.setIndex(whereLen);
                return retCal;
            }
            longestLen = whereLen;
            longestDate = retCal;
        }
        where.setIndex(startPosition);
        final String[] formats = Character.isDigit(text.charAt(startPosition)) ? DateConverter.DIGIT_START_FORMATS : DateConverter.ALPHA_START_FORMATS;
        retCal = parseSimpleDate(text, formats, where);
        if (retCal != null && (where.getIndex() == text.length() || parseTZoffset(text, retCal, where))) {
            final int whereLen = where.getIndex();
            if (whereLen == text.length()) {
                initialWhere.setIndex(whereLen);
                return retCal;
            }
            if (whereLen > longestLen) {
                longestLen = whereLen;
                longestDate = retCal;
            }
        }
        if (longestDate != null) {
            initialWhere.setIndex(longestLen);
            return longestDate;
        }
        return retCal;
    }
    
    public static Calendar toCalendar(final COSString text) {
        if (text == null) {
            return null;
        }
        return toCalendar(text.getString());
    }
    
    public static Calendar toCalendar(final String text) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        final ParsePosition where = new ParsePosition(0);
        skipOptionals(text, where, " ");
        skipString(text, "D:", where);
        final Calendar calendar = parseDate(text, where);
        if (calendar == null || where.getIndex() != text.length()) {
            return null;
        }
        return calendar;
    }
    
    static {
        ALPHA_START_FORMATS = new String[] { "EEEE, dd MMM yy hh:mm:ss a", "EEEE, MMM dd, yy hh:mm:ss a", "EEEE, MMM dd, yy 'at' hh:mma", "EEEE, MMM dd, yy", "EEEE MMM dd, yy HH:mm:ss", "EEEE MMM dd HH:mm:ss z yy", "EEEE MMM dd HH:mm:ss yy" };
        DIGIT_START_FORMATS = new String[] { "dd MMM yy HH:mm:ss", "dd MMM yy HH:mm", "yyyy MMM d", "yyyymmddhh:mm:ss", "H:m M/d/yy", "M/d/yy HH:mm:ss", "M/d/yy HH:mm", "M/d/yy" };
    }
}
