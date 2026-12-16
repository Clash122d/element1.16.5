// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.datetime;

public class TimeUtils
{
    public static long unix() {
        return System.currentTimeMillis() / 1000L;
    }
    
    public static boolean isBefore(final long millis) {
        return System.currentTimeMillis() < millis;
    }
    
    public static boolean isAfter(final long millis) {
        return System.currentTimeMillis() > millis;
    }
}
