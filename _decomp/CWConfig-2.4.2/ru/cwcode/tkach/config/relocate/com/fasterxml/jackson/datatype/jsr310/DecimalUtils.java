// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310;

import java.time.Instant;
import java.util.function.BiFunction;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.io.NumberInput;
import java.math.BigDecimal;

public final class DecimalUtils
{
    private static final BigDecimal ONE_BILLION;
    
    private DecimalUtils() {
    }
    
    public static String toDecimal(final long seconds, final int nanoseconds) {
        final StringBuilder sb = new StringBuilder(20).append(seconds).append('.');
        if (nanoseconds == 0L) {
            if (seconds == 0L) {
                return "0.0";
            }
            sb.append("000000000");
        }
        else {
            final StringBuilder nanoSB = new StringBuilder(9);
            nanoSB.append(nanoseconds);
            final int nanosLen = nanoSB.length();
            int prepZeroes = 9 - nanosLen;
            while (prepZeroes > 0) {
                --prepZeroes;
                sb.append('0');
            }
            sb.append((CharSequence)nanoSB);
        }
        return sb.toString();
    }
    
    public static BigDecimal toBigDecimal(final long seconds, final int nanoseconds) {
        if (nanoseconds != 0L) {
            return NumberInput.parseBigDecimal(toDecimal(seconds, nanoseconds), false);
        }
        if (seconds == 0L) {
            return BigDecimal.ZERO.setScale(1);
        }
        return BigDecimal.valueOf(seconds).setScale(9);
    }
    
    @Deprecated
    public static int extractNanosecondDecimal(final BigDecimal value, final long integer) {
        return value.subtract(BigDecimal.valueOf(integer)).multiply(DecimalUtils.ONE_BILLION).intValue();
    }
    
    public static <T> T extractSecondsAndNanos(final BigDecimal seconds, final BiFunction<Long, Integer, T> convert) {
        final BigDecimal nanoseconds = seconds.scaleByPowerOfTen(9);
        int nanosOnly;
        long secondsOnly;
        if (nanoseconds.precision() - nanoseconds.scale() <= 0) {
            secondsOnly = (nanosOnly = 0);
        }
        else if (seconds.scale() < -63) {
            secondsOnly = (nanosOnly = 0);
        }
        else {
            secondsOnly = seconds.longValue();
            nanosOnly = nanoseconds.subtract(BigDecimal.valueOf(secondsOnly).scaleByPowerOfTen(9)).intValue();
            if (secondsOnly < 0L && secondsOnly > Instant.MIN.getEpochSecond()) {
                nanosOnly = Math.abs(nanosOnly);
            }
        }
        return convert.apply(secondsOnly, nanosOnly);
    }
    
    static {
        ONE_BILLION = new BigDecimal(1000000000L);
    }
}
