// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.net;

import com.twelvemonkeys.lang.DateUtil;
import java.util.TimeZone;
import java.util.Locale;
import java.text.ParseException;
import com.twelvemonkeys.lang.StringUtil;
import java.util.Date;
import java.text.SimpleDateFormat;

public class HTTPUtil
{
    private static final SimpleDateFormat HTTP_RFC1123_FORMAT;
    private static final SimpleDateFormat HTTP_RFC850_FORMAT;
    private static final SimpleDateFormat HTTP_ASCTIME_FORMAT;
    private static long sNext50YearWindowChange;
    
    private static void update50YearWindowIfNeeded() {
        final long sNext50YearWindowChange = HTTPUtil.sNext50YearWindowChange;
        if (sNext50YearWindowChange < System.currentTimeMillis()) {
            final Date date = new Date((HTTPUtil.sNext50YearWindowChange = sNext50YearWindowChange + 86400000L) - 1577847600000L);
            synchronized (HTTPUtil.HTTP_RFC850_FORMAT) {
                HTTPUtil.HTTP_RFC850_FORMAT.set2DigitYearStart(date);
            }
            synchronized (HTTPUtil.HTTP_ASCTIME_FORMAT) {
                HTTPUtil.HTTP_ASCTIME_FORMAT.set2DigitYearStart(date);
            }
        }
    }
    
    private HTTPUtil() {
    }
    
    public static String formatHTTPDate(final long date) {
        return formatHTTPDate(new Date(date));
    }
    
    public static String formatHTTPDate(final Date date) {
        synchronized (HTTPUtil.HTTP_RFC1123_FORMAT) {
            return HTTPUtil.HTTP_RFC1123_FORMAT.format(date);
        }
    }
    
    public static long parseHTTPDate(final String s) throws NumberFormatException {
        return parseHTTPDateImpl(s).getTime();
    }
    
    private static Date parseHTTPDateImpl(final String s) throws NumberFormatException {
        if (s == null) {
            throw new IllegalArgumentException("date == null");
        }
        if (StringUtil.isEmpty(s)) {
            throw new NumberFormatException("Invalid HTTP date: \"" + s + "\"");
        }
        SimpleDateFormat simpleDateFormat;
        if (s.indexOf(45) >= 0) {
            simpleDateFormat = HTTPUtil.HTTP_RFC850_FORMAT;
            update50YearWindowIfNeeded();
        }
        else if (s.indexOf(44) < 0) {
            simpleDateFormat = HTTPUtil.HTTP_ASCTIME_FORMAT;
            update50YearWindowIfNeeded();
        }
        else {
            simpleDateFormat = HTTPUtil.HTTP_RFC1123_FORMAT;
        }
        Date parse;
        try {
            synchronized (simpleDateFormat) {
                parse = simpleDateFormat.parse(s);
            }
        }
        catch (final ParseException cause) {
            final NumberFormatException ex = new NumberFormatException("Invalid HTTP date: \"" + s + "\"");
            ex.initCause(cause);
            throw ex;
        }
        if (parse == null) {
            throw new NumberFormatException("Invalid HTTP date: \"" + s + "\"");
        }
        return parse;
    }
    
    static {
        (HTTP_RFC1123_FORMAT = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US)).setTimeZone(TimeZone.getTimeZone("GMT"));
        HTTP_RFC850_FORMAT = new SimpleDateFormat("EEE, dd-MMM-yy HH:mm:ss z", Locale.US);
        HTTP_ASCTIME_FORMAT = new SimpleDateFormat("EEE MMM d HH:mm:ss yy", Locale.US);
        HTTPUtil.sNext50YearWindowChange = DateUtil.currentTimeDay();
        HTTPUtil.HTTP_RFC850_FORMAT.setTimeZone(TimeZone.getTimeZone("GMT"));
        HTTPUtil.HTTP_ASCTIME_FORMAT.setTimeZone(TimeZone.getTimeZone("GMT"));
        update50YearWindowIfNeeded();
    }
}
