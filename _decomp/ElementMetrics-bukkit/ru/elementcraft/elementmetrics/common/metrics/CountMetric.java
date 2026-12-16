// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics;

import lombok.Generated;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;

public abstract class CountMetric<T extends StatisticsEntity> implements Metric
{
    private final List<T> statisticsEntityList;
    private final Predicate<T> predicate;
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        long count = 0L;
        for (final T statisticsEntity : this.statisticsEntityList) {
            if (!this.predicate.test(statisticsEntity)) {
                continue;
            }
            if (statisticsEntity.getTimeAdded() < start || statisticsEntity.getTimeAdded() > end) {
                continue;
            }
            count = this.count(count, statisticsEntity);
        }
        return this.totalCount(count);
    }
    
    protected long count(final long currentCount, final T statisticsEntity) {
        return currentCount + 1L;
    }
    
    protected long totalCount(final long total) {
        return total;
    }
    
    @Generated
    public CountMetric(final List<T> statisticsEntityList, final Predicate<T> predicate) {
        this.statisticsEntityList = statisticsEntityList;
        this.predicate = predicate;
    }
}
