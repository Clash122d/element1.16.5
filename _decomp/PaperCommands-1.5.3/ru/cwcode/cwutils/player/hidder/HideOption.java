// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.player.hidder;

import java.util.Objects;
import java.time.Duration;

public class HideOption
{
    private HideType type;
    private long expire;
    
    protected HideOption() {
    }
    
    public HideOption(final HideType type, final long expire) {
        this.type = type;
        this.expire = expire;
    }
    
    public HideOption(final HideType type, final Duration duration) {
        this(type, System.currentTimeMillis() + duration.toMillis());
    }
    
    public HideType getType() {
        return this.type;
    }
    
    public boolean isExpired() {
        return System.currentTimeMillis() > this.expire;
    }
    
    public boolean isValid() {
        return !this.isExpired();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        final HideOption that = (HideOption)obj;
        return Objects.equals(this.type, that.type) && this.expire == that.expire;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.expire);
    }
    
    @Override
    public String toString() {
        return "HideOption[type=" + this.type + ", expire=" + this.expire;
    }
}
