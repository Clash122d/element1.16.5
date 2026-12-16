// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

@Deprecated
public enum RateIntervalUnit
{
    MILLISECONDS {
        @Override
        public long toMillis(final long value) {
            return value;
        }
    }, 
    SECONDS {
        @Override
        public long toMillis(final long value) {
            return TimeUnit.SECONDS.toMillis(value);
        }
    }, 
    MINUTES {
        @Override
        public long toMillis(final long value) {
            return TimeUnit.MINUTES.toMillis(value);
        }
    }, 
    HOURS {
        @Override
        public long toMillis(final long value) {
            return TimeUnit.HOURS.toMillis(value);
        }
    }, 
    DAYS {
        @Override
        public long toMillis(final long value) {
            return TimeUnit.DAYS.toMillis(value);
        }
    };
    
    public abstract long toMillis(final long p0);
}
