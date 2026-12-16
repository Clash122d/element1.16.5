// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public class RateLimiterConfig
{
    private RateType rateType;
    private Long rateInterval;
    private Long rate;
    
    public RateLimiterConfig(final RateType rateType, final Long rateInterval, final Long rate) {
        this.rateType = rateType;
        this.rateInterval = rateInterval;
        this.rate = rate;
    }
    
    public RateType getRateType() {
        return this.rateType;
    }
    
    public Long getRateInterval() {
        return this.rateInterval;
    }
    
    public Long getRate() {
        return this.rate;
    }
}
