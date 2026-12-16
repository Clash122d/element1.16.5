// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.time;

import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.ObjectUtils;
import java.time.temporal.TemporalUnit;
import java.util.Objects;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import org.apache.commons.lang3.function.FailableBiConsumer;
import org.apache.commons.lang3.Range;

public class DurationUtils
{
    static final Range<Long> LONG_TO_INT_RANGE;
    
    public static <T extends Throwable> void accept(final FailableBiConsumer<Long, Integer, T> failableBiConsumer, final Duration duration) throws T {
        if (failableBiConsumer != null && duration != null) {
            failableBiConsumer.accept(duration.toMillis(), getNanosOfMiili(duration));
        }
    }
    
    public static int getNanosOfMiili(final Duration duration) {
        return duration.getNano() % 1000000;
    }
    
    public static boolean isPositive(final Duration duration) {
        return !duration.isNegative() && !duration.isZero();
    }
    
    static ChronoUnit toChronoUnit(final TimeUnit obj) {
        switch (Objects.requireNonNull(obj)) {
            case NANOSECONDS: {
                return ChronoUnit.NANOS;
            }
            case MICROSECONDS: {
                return ChronoUnit.MICROS;
            }
            case MILLISECONDS: {
                return ChronoUnit.MILLIS;
            }
            case SECONDS: {
                return ChronoUnit.SECONDS;
            }
            case MINUTES: {
                return ChronoUnit.MINUTES;
            }
            case HOURS: {
                return ChronoUnit.HOURS;
            }
            case DAYS: {
                return ChronoUnit.DAYS;
            }
            default: {
                throw new IllegalArgumentException(obj.toString());
            }
        }
    }
    
    public static Duration toDuration(final long amount, final TimeUnit timeUnit) {
        return Duration.of(amount, toChronoUnit(timeUnit));
    }
    
    public static int toMillisInt(final Duration obj) {
        Objects.requireNonNull(obj, "duration");
        return DurationUtils.LONG_TO_INT_RANGE.fit(obj.toMillis()).intValue();
    }
    
    public static Duration zeroIfNull(final Duration duration) {
        return ObjectUtils.defaultIfNull(duration, Duration.ZERO);
    }
    
    static {
        LONG_TO_INT_RANGE = Range.between(NumberUtils.LONG_INT_MIN_VALUE, NumberUtils.LONG_INT_MAX_VALUE);
    }
}
