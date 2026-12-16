// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import java.util.concurrent.TimeUnit;

public class Cooldown
{
    private final long timeAdded;
    private double cooldown;
    
    public Cooldown(final double cooldown) {
        this.timeAdded = System.currentTimeMillis();
        this.cooldown = cooldown;
    }
    
    public long getCooldownInSeconds() {
        return (long)this.cooldown / 20L;
    }
    
    public boolean takeCooldown(final double cooldown) {
        this.cooldown -= cooldown;
        return this.cooldown <= 0.0;
    }
    
    public long getCooldownInMiliseconds() {
        return TimeUnit.SECONDS.toMillis(this.getCooldownInSeconds());
    }
    
    @Generated
    public long getTimeAdded() {
        return this.timeAdded;
    }
    
    @Generated
    public double getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public void setCooldown(final double cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Cooldown)) {
            return false;
        }
        final Cooldown other = (Cooldown)o;
        return other.canEqual(this) && this.getTimeAdded() == other.getTimeAdded() && Double.compare(this.getCooldown(), other.getCooldown()) == 0;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Cooldown;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $timeAdded = this.getTimeAdded();
        result = result * 59 + (int)($timeAdded >>> 32 ^ $timeAdded);
        final long $cooldown = Double.doubleToLongBits(this.getCooldown());
        result = result * 59 + (int)($cooldown >>> 32 ^ $cooldown);
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Cooldown(timeAdded=" + this.getTimeAdded() + ", cooldown=" + this.getCooldown();
    }
}
