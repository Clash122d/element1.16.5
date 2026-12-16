// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.time;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.math.NumberUtils;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ObjectUtils;
import java.time.temporal.TemporalUnit;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableRunnable;
import java.time.temporal.Temporal;
import java.util.Objects;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableBiConsumer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.LongRange;

public class DurationUtils
{
    static final LongRange LONG_TO_INT_RANGE;
    
    public static <T extends Throwable> void accept(final FailableBiConsumer<Long, Integer, T> consumer, final Duration duration) throws T, Throwable {
        if (consumer != null && duration != null) {
            consumer.accept(duration.toMillis(), getNanosOfMilli(duration));
        }
    }
    
    @Deprecated
    public static int getNanosOfMiili(final Duration duration) {
        return getNanosOfMilli(duration);
    }
    
    public static int getNanosOfMilli(final Duration duration) {
        return zeroIfNull(duration).getNano() % 1000000;
    }
    
    public static boolean isPositive(final Duration duration) {
        return !duration.isNegative() && !duration.isZero();
    }
    
    private static <E extends Throwable> Instant now(final FailableConsumer<Instant, E> nowConsumer) throws E, Throwable {
        final Instant start = Instant.now();
        nowConsumer.accept(start);
        return start;
    }
    
    public static <E extends Throwable> Duration of(final FailableConsumer<Instant, E> consumer) throws E, Throwable {
        Objects.requireNonNull(consumer);
        return since(now(consumer::accept));
    }
    
    public static <E extends Throwable> Duration of(final FailableRunnable<E> runnable) throws E, Throwable {
        return of(start -> runnable.run());
    }
    
    public static Duration since(final Temporal startInclusive) {
        return Duration.between(startInclusive, Instant.now());
    }
    
    static ChronoUnit toChronoUnit(final TimeUnit timeUnit) {
        switch (Objects.requireNonNull(timeUnit)) {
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
                throw new IllegalArgumentException(timeUnit.toString());
            }
        }
    }
    
    public static Duration toDuration(final long amount, final TimeUnit timeUnit) {
        return Duration.of(amount, toChronoUnit(timeUnit));
    }
    
    public static int toMillisInt(final Duration duration) {
        Objects.requireNonNull(duration, "duration");
        return DurationUtils.LONG_TO_INT_RANGE.fit(duration.toMillis()).intValue();
    }
    
    public static Duration zeroIfNull(final Duration duration) {
        return ObjectUtils.defaultIfNull(duration, Duration.ZERO);
    }
    
    @Deprecated
    public DurationUtils() {
    }
    
    static {
        LONG_TO_INT_RANGE = LongRange.of(NumberUtils.LONG_INT_MIN_VALUE, NumberUtils.LONG_INT_MAX_VALUE);
    }
}
