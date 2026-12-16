// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

public class Time
{
    private int time;
    public static final int SECONDS_IN_MINUTE = 60;
    
    public Time() {
        this(0);
    }
    
    public Time(final int time) {
        this.time = -1;
        this.setTime(time);
    }
    
    public void setTime(final int time) {
        if (time < 0) {
            throw new IllegalArgumentException("Time argument must be 0 or positive!");
        }
        this.time = time;
    }
    
    public int getTime() {
        return this.time;
    }
    
    public long getTimeInMillis() {
        return this.time * 1000L;
    }
    
    public void setSeconds(final int n) {
        this.time = this.getMinutes() * 60 + n;
    }
    
    public int getSeconds() {
        return this.time % 60;
    }
    
    public void setMinutes(final int n) {
        this.time = n * 60 + this.getSeconds();
    }
    
    public int getMinutes() {
        return this.time / 60;
    }
    
    @Override
    public String toString() {
        return this.getMinutes() + ":" + ((this.getSeconds() < 10) ? "0" : "") + this.getSeconds();
    }
    
    @Deprecated
    public String toString(final String s) {
        return new TimeFormat(s).format(this);
    }
    
    @Deprecated
    public static Time parseTime(final String s) {
        return TimeFormat.getInstance().parse(s);
    }
}
