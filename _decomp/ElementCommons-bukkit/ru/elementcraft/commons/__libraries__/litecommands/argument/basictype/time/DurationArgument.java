// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.shared.EstimatedTemporalAmountParser;
import java.util.List;
import java.time.Duration;

public class DurationArgument extends TemporalAmountArgument<Duration>
{
    static final List<Duration> SUGGESTED_DURATIONS;
    
    public DurationArgument() {
        super(EstimatedTemporalAmountParser.DATE_TIME_UNITS, () -> DurationArgument.SUGGESTED_DURATIONS);
    }
    
    static {
        SUGGESTED_DURATIONS = Arrays.asList(Duration.ofSeconds(1L), Duration.ofSeconds(5L), Duration.ofSeconds(10L), Duration.ofSeconds(30L), Duration.ofMinutes(1L), Duration.ofMinutes(1L).plus(Duration.ofSeconds(30L)), Duration.ofMinutes(5L), Duration.ofMinutes(10L), Duration.ofMinutes(30L), Duration.ofHours(1L), Duration.ofHours(5L), Duration.ofHours(10L), Duration.ofDays(1L), Duration.ofDays(7L), Duration.ofDays(30L));
    }
}
