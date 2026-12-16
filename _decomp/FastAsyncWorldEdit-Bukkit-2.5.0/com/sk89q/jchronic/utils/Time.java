// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.utils;

import java.util.Calendar;
import java.util.TimeZone;

public class Time
{
    protected static TimeZone tz;
    
    static {
        Time.tz = TimeZone.getDefault();
    }
    
    public static void setTimeZone(final TimeZone tz) {
        Time.tz = tz;
    }
    
    public static TimeZone getTimeZone() {
        return Time.tz;
    }
    
    public static Calendar construct(final int year, final int month) {
        if (year <= 1900) {
            throw new IllegalArgumentException("Illegal year '" + year + "'");
        }
        final Calendar cal = Calendar.getInstance(Time.tz);
        cal.clear();
        cal.set(1, year);
        cal.set(2, month - 1);
        return cal;
    }
    
    public static Calendar construct(final int year, final int month, final int day) {
        final Calendar cal = construct(year, month);
        cal.set(5, day);
        return cal;
    }
    
    public static Calendar construct(final int year, final int month, final int day, final int hour) {
        final Calendar cal = construct(year, month, day);
        cal.set(11, hour);
        return cal;
    }
    
    public static Calendar construct(final int year, final int month, final int day, final int hour, final int minute) {
        final Calendar cal = construct(year, month, day, hour);
        cal.set(12, minute);
        return cal;
    }
    
    public static Calendar construct(final int year, final int month, final int day, final int hour, final int minute, final int second) {
        final Calendar cal = construct(year, month, day, hour, minute);
        cal.set(13, second);
        return cal;
    }
    
    public static Calendar construct(final int year, final int month, final int day, final int hour, final int minute, final int second, final int millisecond) {
        final Calendar cal = construct(year, month, day, hour, minute, second);
        cal.set(14, millisecond);
        return cal;
    }
    
    public static Calendar y(final Calendar basis) {
        final Calendar clone = Calendar.getInstance(Time.tz);
        clone.clear();
        clone.set(1, basis.get(1));
        return clone;
    }
    
    public static Calendar yJan1(final Calendar basis) {
        final Calendar clone = y(basis, 1, 1);
        return clone;
    }
    
    public static Calendar y(final Calendar basis, final int month) {
        final Calendar clone = y(basis);
        clone.set(2, month - 1);
        return clone;
    }
    
    public static Calendar y(final Calendar basis, final int month, final int day) {
        final Calendar clone = y(basis, month);
        clone.set(5, day);
        return clone;
    }
    
    public static Calendar ym(final Calendar basis) {
        final Calendar clone = y(basis);
        clone.set(2, basis.get(2));
        return clone;
    }
    
    public static Calendar ymd(final Calendar basis) {
        final Calendar clone = ym(basis);
        clone.set(5, basis.get(5));
        return clone;
    }
    
    public static Calendar ymdh(final Calendar basis) {
        final Calendar clone = ymd(basis);
        clone.set(11, basis.get(11));
        return clone;
    }
    
    public static Calendar ymdhm(final Calendar basis) {
        final Calendar clone = ymdh(basis);
        clone.set(12, basis.get(12));
        return clone;
    }
    
    public static Calendar cloneAndAdd(final Calendar basis, final int field, final long amount) {
        final Calendar next = (Calendar)basis.clone();
        next.add(field, (int)amount);
        return next;
    }
}
