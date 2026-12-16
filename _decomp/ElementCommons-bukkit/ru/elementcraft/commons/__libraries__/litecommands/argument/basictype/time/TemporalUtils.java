// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.time.temporal.TemporalUnit;
import ru.elementcraft.commons.__libraries__.panda_std.stream.PandaStream;
import java.util.stream.IntStream;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.time.temporal.Temporal;

final class TemporalUtils
{
    private static final int WEEK_DAYS = 7;
    private static final int HOURS_IN_DAY = 24;
    private static final int YEARS_IN_DECADE = 10;
    
    private TemporalUtils() {
    }
    
    static <T extends Temporal> List<T> allDaysOfWeek(final T start) {
        return generateTemporal(start, ChronoUnit.DAYS, 7);
    }
    
    static <T extends Temporal> List<T> allHoursOfDay(final T start) {
        return generateTemporal(start, ChronoUnit.HOURS, 24);
    }
    
    static <T extends Temporal> List<T> allYearsOfDecade(final T start) {
        return generateTemporal(start, ChronoUnit.YEARS, 10);
    }
    
    private static <T extends Temporal> List<T> generateTemporal(final T start, final ChronoUnit unit, final int countGenerate) {
        final Class<T> temporalClass = (Class<T>)start.getClass();
        return PandaStream.of(IntStream.range(0, countGenerate).boxed()).map(temporalCount -> start.plus(temporalCount, unit)).is(temporalClass).collect((Collector<? super T, ?, List<T>>)Collectors.toList());
    }
}
