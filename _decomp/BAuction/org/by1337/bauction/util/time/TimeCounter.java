// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.time;

public class TimeCounter
{
    private long time;
    private final long timeStart;
    
    public TimeCounter() {
        this.time = System.currentTimeMillis();
        this.timeStart = System.currentTimeMillis();
    }
    
    public long getTime() {
        return System.currentTimeMillis() - this.time;
    }
    
    public String getTimeColored() {
        return this.getColored(this.getTime());
    }
    
    private String getColored(final long x) {
        if (x < 50L) {
            return "&a" + x;
        }
        if (x < 100L) {
            return "&e" + x;
        }
        if (x < 150L) {
            return "&4" + x;
        }
        return "&c" + x;
    }
    
    public long getTotalTime() {
        return System.currentTimeMillis() - this.timeStart;
    }
    
    public String getTotalTimeColored() {
        return this.getColored(this.getTotalTime());
    }
    
    public void reset() {
        this.time = System.currentTimeMillis();
    }
}
