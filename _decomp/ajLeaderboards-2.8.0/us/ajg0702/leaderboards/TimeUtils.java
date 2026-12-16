// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards;

import us.ajg0702.leaderboards.libs.utils.common.Messages;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;

public class TimeUtils
{
    private static String w;
    private static String d;
    private static String h;
    private static String m;
    private static String s;
    public static final long SECOND = 1000L;
    public static final long MINUTE = 60000L;
    public static final long HOUR = 3600000L;
    public static final long DAY = 86400000L;
    public static final long WEEK = 604800000L;
    
    public static void setStrings(final String w, final String d, final String h, final String m, final String s) {
        TimeUtils.w = w;
        TimeUtils.d = d;
        TimeUtils.h = h;
        TimeUtils.m = m;
        TimeUtils.s = s;
    }
    
    public static String formatTimeSeconds(final long timeSeconds) {
        return formatTimeMs(timeSeconds * 1000L, true);
    }
    
    public static String formatTimeSeconds(final long timeSeconds, final boolean withSeconds) {
        return formatTimeMs(timeSeconds * 1000L, withSeconds);
    }
    
    public static String formatTimeMs(final long timeMs, final boolean withSeconds) {
        final int weeks = (int)(timeMs / 604800000L);
        final int days = (int)(timeMs % 604800000L / 86400000L);
        final int hours = (int)(timeMs % 86400000L / 3600000L);
        final int minutes = (int)(timeMs % 3600000L / 60000L);
        final int seconds = (int)(timeMs % 60000L / 1000L);
        final String weekss = (weeks != 0) ? (weeks + TimeUtils.w) : "";
        final String dayss = (days != 0) ? (days + TimeUtils.d) : "";
        final String hourss = (hours != 0) ? (hours + TimeUtils.h) : "";
        final String minutess = (minutes != 0) ? (minutes + TimeUtils.m) : "";
        final String secondss = withSeconds ? (seconds + TimeUtils.s) : "";
        return weekss + dayss + hourss + minutess + secondss;
    }
    
    public static ZoneOffset getDefaultZoneOffset() {
        return convertToZoneOffset(ZoneId.systemDefault());
    }
    
    public static ZoneOffset convertToZoneOffset(final ZoneId zoneId) {
        return zoneId.getRules().getOffset(Instant.now());
    }
    
    public static void setStrings(final Messages messages) {
        setStrings(messages.getString("time.w", new String[0]), messages.getString("time.d", new String[0]), messages.getString("time.h", new String[0]), messages.getString("time.m", new String[0]), messages.getString("time.s", new String[0]));
    }
    
    static {
        TimeUtils.w = "w ";
        TimeUtils.d = "d ";
        TimeUtils.h = "h ";
        TimeUtils.m = "m ";
        TimeUtils.s = "s";
    }
}
