// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Time;

public class TimeInfo
{
    private int hours;
    private int minutes;
    private int seconds;
    private int ticks;
    private boolean byTicks;
    
    public TimeInfo() {
        this.hours = -1;
        this.minutes = 0;
        this.seconds = 0;
        this.ticks = -1;
        this.byTicks = false;
    }
    
    public boolean isByTicks() {
        return this.byTicks;
    }
    
    public void setByTicks() {
        this.byTicks = true;
    }
    
    public int getHours() {
        return this.hours;
    }
    
    public void setHours(final int hours) {
        this.hours = hours;
    }
    
    public int getMinutes() {
        return this.minutes;
    }
    
    public void setMinutes(final int minutes) {
        this.minutes = minutes;
    }
    
    public int getSeconds() {
        return this.seconds;
    }
    
    public void setSeconds(final int seconds) {
        this.seconds = seconds;
    }
    
    public int getTicks() {
        return this.ticks;
    }
    
    public void setTicks(final int ticks) {
        this.ticks = ticks;
    }
}
