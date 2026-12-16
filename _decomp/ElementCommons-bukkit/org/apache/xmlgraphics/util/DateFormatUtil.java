// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

import java.text.ParseException;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.text.DateFormat;
import java.util.TimeZone;
import java.util.Date;

public final class DateFormatUtil
{
    private static final String ISO_8601_DATE_PATTERN = "yyyy-MM-dd'T'HH:mm:ss";
    
    private DateFormatUtil() {
    }
    
    public static String formatPDFDate(final Date date, final TimeZone timeZone) {
        final DateFormat dateFormat = createDateFormat("'D:'yyyyMMddHHmmss", timeZone);
        return formatDate(date, dateFormat, '\'', true);
    }
    
    public static String formatISO8601(final Date date, final TimeZone timeZone) {
        final DateFormat dateFormat = createDateFormat("yyyy-MM-dd'T'HH:mm:ss", timeZone);
        return formatDate(date, dateFormat, ':', false);
    }
    
    private static DateFormat createDateFormat(final String format, final TimeZone timeZone) {
        final DateFormat dateFormat = new SimpleDateFormat(format, Locale.ENGLISH);
        dateFormat.setTimeZone(timeZone);
        return dateFormat;
    }
    
    private static String formatDate(final Date date, final DateFormat dateFormat, final char delimiter, final boolean endWithDelimiter) {
        final Calendar cal = Calendar.getInstance(dateFormat.getTimeZone(), Locale.ENGLISH);
        cal.setTime(date);
        final int offset = getOffsetInMinutes(cal);
        final StringBuilder sb = new StringBuilder(dateFormat.format(date));
        appendOffset(sb, delimiter, offset, endWithDelimiter);
        return sb.toString();
    }
    
    private static int getOffsetInMinutes(final Calendar cal) {
        int offset = cal.get(15);
        offset += cal.get(16);
        offset /= 60000;
        return offset;
    }
    
    private static void appendOffset(final StringBuilder sb, final char delimiter, final int offset, final boolean endWithDelimiter) {
        if (offset == 0) {
            appendOffsetUTC(sb);
        }
        else {
            appendOffsetNoUTC(sb, delimiter, offset, endWithDelimiter);
        }
    }
    
    private static void appendOffsetUTC(final StringBuilder sb) {
        sb.append('Z');
    }
    
    private static void appendOffsetNoUTC(final StringBuilder sb, final char delimiter, final int offset, final boolean endWithDelimiter) {
        final int zoneOffsetHours = offset / 60;
        appendOffsetSign(sb, zoneOffsetHours);
        appendPaddedNumber(sb, Math.abs(zoneOffsetHours));
        sb.append(delimiter);
        appendPaddedNumber(sb, Math.abs(offset % 60));
        if (endWithDelimiter) {
            sb.append(delimiter);
        }
    }
    
    private static void appendOffsetSign(final StringBuilder sb, final int zoneOffsetHours) {
        if (zoneOffsetHours >= 0) {
            sb.append('+');
        }
        else {
            sb.append('-');
        }
    }
    
    private static void appendPaddedNumber(final StringBuilder sb, final int number) {
        if (number < 10) {
            sb.append('0');
        }
        sb.append(number);
    }
    
    public static Date parseISO8601Date(String date) {
        final String errorMessage = "Invalid ISO 8601 date format: ";
        date = formatDateToParse(date, "Invalid ISO 8601 date format: ");
        final DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ");
        try {
            return dateFormat.parse(date);
        }
        catch (final ParseException ex) {
            throw new IllegalArgumentException("Invalid ISO 8601 date format: " + date);
        }
    }
    
    private static String formatDateToParse(String date, final String errorMessage) {
        if (!date.contains("Z")) {
            final int lastColonIndex = date.lastIndexOf(":");
            if (lastColonIndex < 0) {
                throw new IllegalArgumentException(errorMessage + date);
            }
            date = date.substring(0, lastColonIndex) + date.substring(lastColonIndex + 1, date.length());
        }
        else {
            date = date.replace("Z", "+0000");
        }
        return date;
    }
}
