// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.data.time;

import java.time.temporal.TemporalUnit;
import java.time.temporal.ChronoUnit;
import java.time.LocalTime;

public class TimeData
{
    protected String time;
    transient LocalTime cached;
    
    private TimeData() {
    }
    
    public TimeData(final String time) {
        this.time = time;
    }
    
    public LocalTime getLocalTime() {
        return (this.cached == null) ? (this.cached = LocalTime.parse(this.time)) : this.cached;
    }
    
    public String getTime() {
        return this.time;
    }
    
    public boolean isCurrentTimeMatch(final long precisionMs) {
        final LocalTime now = LocalTime.now();
        return now.isAfter(this.getLocalTime()) && now.isBefore(this.getLocalTime().plus(precisionMs, (TemporalUnit)ChronoUnit.MILLIS));
    }
}
