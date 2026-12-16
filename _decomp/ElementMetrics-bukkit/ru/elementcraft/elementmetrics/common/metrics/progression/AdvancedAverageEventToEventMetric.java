// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.progression;

import java.util.stream.Collector;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerStatisticsEntity;

public class AdvancedAverageEventToEventMetric<T extends PlayerStatisticsEntity, E1 extends PlayerStatisticsEntity, E2 extends PlayerStatisticsEntity> extends AdvancedMetric<T, E1>
{
    private final List<E2> secondEventData;
    
    public AdvancedAverageEventToEventMetric(final String name, final List<T> firstData, final List<E1> firstEventData, final List<E2> secondEventData) {
        super(name, firstData, firstEventData);
        this.secondEventData = secondEventData;
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final List<T> sortedFirst = this.sort((List<T>)this.firstData, t -> true, start, end);
        final List<E1> sortedFirstEvent = this.sort((List<E1>)this.secondData, e1 -> true, start, end);
        final List<E2> sortedSecondEvent = this.sort(this.secondEventData, e2 -> true, start, end);
        final Map<String, E1> mappedFirstEvent = sortedFirstEvent.stream().collect(Collectors.toMap((Function<? super Object, ? extends String>)PlayerStatisticsEntity::getPlayerName, (Function<? super Object, ? extends E1>)Function.identity(), (existing, replacement) -> existing));
        final Map<String, E2> mappedSecondEvent = sortedSecondEvent.stream().collect(Collectors.toMap((Function<? super Object, ? extends String>)PlayerStatisticsEntity::getPlayerName, (Function<? super Object, ? extends E2>)Function.identity(), (existing, replacement) -> existing));
        final List<Long> times = sortedFirst.stream().map(first -> {
            final E1 firstEventData = mappedFirstEvent.get(first.getPlayerName());
            final E2 secondEventData = mappedSecondEvent.get(first.getPlayerName());
            if (firstEventData != null && secondEventData != null) {
                final long timeDifference = (secondEventData.getTimeAdded() - firstEventData.getTimeAdded()) / 1000L;
                if (timeDifference > 0L) {
                    return timeDifference;
                }
            }
            return null;
        }).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<Long>>)Collectors.toList());
        return this.handleValue(times);
    }
    
    protected Object handleValue(final List<Long> times) {
        if (times.isEmpty()) {
            return 0;
        }
        final long total = times.stream().mapToLong(Long::longValue).sum();
        return total / (double)times.size();
    }
}
