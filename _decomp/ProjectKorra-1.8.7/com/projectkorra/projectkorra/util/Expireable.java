// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.io.Serializable;

public class Expireable implements Serializable
{
    long time;
    long expires;
    
    public Expireable() {
        this.time = 0L;
        this.expires = 0L;
    }
    
    public Expireable(final long ms, final long lastTime) {
        this(ms);
        this.time = lastTime;
    }
    
    public Expireable(final long ms) {
        this.time = 0L;
        this.expires = 0L;
        this.expires = ms;
    }
    
    public boolean isExpiredAndReset() {
        if (this.isExpired()) {
            this.reset();
            return true;
        }
        return false;
    }
    
    public boolean isExpired() {
        return this.time + this.expires < System.currentTimeMillis();
    }
    
    public void reset() {
        this.time = System.currentTimeMillis();
    }
    
    public void expireAfter(final long ms) {
        this.expires = ms;
    }
    
    public long getLastTime() {
        return this.time;
    }
    
    public long getExpiresTime() {
        return this.expires;
    }
    
    public long getExpireAfterTime() {
        return this.time + this.expires - System.currentTimeMillis();
    }
    
    public double getPercent() {
        return (System.currentTimeMillis() - this.time) / (double)this.expires;
    }
    
    public double getPercentBounded() {
        return Math.min(1.0, (System.currentTimeMillis() - this.time) / (double)this.expires);
    }
    
    public double getRevertPercentBounded() {
        return 1.0 - this.getPercentBounded();
    }
}
