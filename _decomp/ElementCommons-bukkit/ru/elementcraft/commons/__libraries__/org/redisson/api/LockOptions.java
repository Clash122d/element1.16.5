// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.ThreadLocalRandom;

public class LockOptions
{
    public static BackOff defaults() {
        return new ExponentialBackOff();
    }
    
    public static class ExponentialBackOff implements BackOff
    {
        private long maxDelay;
        private long initialDelay;
        private int multiplier;
        
        public ExponentialBackOff() {
            this.maxDelay = 128L;
            this.initialDelay = 1L;
            this.multiplier = 2;
        }
        
        @Override
        public BackOffPolicy create() {
            return new ExponentialBackOffPolicy(this.initialDelay, this.maxDelay, this.multiplier);
        }
        
        public ExponentialBackOff maxDelay(final long maxDelay) {
            if (maxDelay <= 0L) {
                throw new IllegalArgumentException("maxDelay should be positive");
            }
            this.maxDelay = maxDelay;
            return this;
        }
        
        public long getMaxDelay() {
            return this.maxDelay;
        }
        
        public ExponentialBackOff initialDelay(final long initialDelay) {
            if (initialDelay <= 0L) {
                throw new IllegalArgumentException("initialDelay should be positive");
            }
            this.initialDelay = initialDelay;
            return this;
        }
        
        public long getInitialDelay() {
            return this.initialDelay;
        }
        
        public ExponentialBackOff multiplier(final int multiplier) {
            if (multiplier <= 0) {
                throw new IllegalArgumentException("multiplier should be positive");
            }
            this.multiplier = multiplier;
            return this;
        }
        
        public int getMultiplier() {
            return this.multiplier;
        }
    }
    
    private static final class ExponentialBackOffPolicy implements BackOffPolicy
    {
        private final long maxDelay;
        private final int multiplier;
        private int fails;
        private long nextSleep;
        
        private ExponentialBackOffPolicy(final long initialDelay, final long maxDelay, final int multiplier) {
            this.nextSleep = initialDelay;
            this.maxDelay = maxDelay;
            this.multiplier = multiplier;
        }
        
        @Override
        public long getNextSleepPeriod() {
            if (this.nextSleep == this.maxDelay) {
                return this.maxDelay;
            }
            final long result = this.nextSleep;
            this.nextSleep = this.nextSleep * this.multiplier + ThreadLocalRandom.current().nextInt(++this.fails);
            this.nextSleep = Math.min(this.maxDelay, this.nextSleep);
            return result;
        }
    }
    
    public static class ConstantBackOff implements BackOff
    {
        private long delay;
        
        public ConstantBackOff() {
            this.delay = 64L;
        }
        
        @Override
        public BackOffPolicy create() {
            return new ConstantBackOffPolicy(this.delay);
        }
        
        public ConstantBackOff delay(final long delay) {
            if (delay <= 0L) {
                throw new IllegalArgumentException("delay should be positive");
            }
            this.delay = delay;
            return this;
        }
        
        public long getDelay() {
            return this.delay;
        }
    }
    
    private static final class ConstantBackOffPolicy implements BackOffPolicy
    {
        private final long delay;
        
        private ConstantBackOffPolicy(final long delay) {
            this.delay = delay;
        }
        
        @Override
        public long getNextSleepPeriod() {
            return this.delay;
        }
    }
    
    public interface BackOff
    {
        BackOffPolicy create();
    }
    
    public interface BackOffPolicy
    {
        long getNextSleepPeriod();
    }
}
