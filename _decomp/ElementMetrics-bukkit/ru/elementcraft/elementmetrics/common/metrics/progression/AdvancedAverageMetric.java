// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.progression;

import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerStatisticsEntity;

public class AdvancedAverageMetric<T extends PlayerStatisticsEntity, D extends PlayerStatisticsEntity> extends AdvancedMetric<T, D>
{
    private final Predicate<D> secondTest;
    
    public AdvancedAverageMetric(final String name, final List<T> firstData, final List<D> secondData, final Predicate<D> secondTest) {
        super(name, firstData, secondData);
        this.secondTest = secondTest;
    }
    
    public AdvancedAverageMetric(final String name, final List<T> firstData, final List<D> secondData) {
        this(name, firstData, (List<PlayerStatisticsEntity>)secondData, d -> true);
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final List<T> sortedFirst = this.sort(this.firstData, t -> true, start, end);
        final List<D> sortedSecond = this.sort(this.secondData, this.secondTest, start, end);
        final Map<String, D> mappedSecond = new HashMap<String, D>();
        for (final D data : sortedSecond) {
            mappedSecond.putIfAbsent(data.getPlayerName(), data);
        }
        final List<Long> times = new ArrayList<Long>();
        for (final T first : sortedFirst) {
            final D data2 = mappedSecond.get(first.getPlayerName());
            if (data2 == null) {
                continue;
            }
            times.add((data2.getTimeAdded() - first.getTimeAdded()) / 1000L);
        }
        return this.handleValue(times);
    }
    
    protected Object handleValue(final List<Long> times) {
        long total = 0L;
        for (final long data : times) {
            total += data;
        }
        if (total <= 0L) {
            return 0;
        }
        return total / (double)times.size();
    }
}
