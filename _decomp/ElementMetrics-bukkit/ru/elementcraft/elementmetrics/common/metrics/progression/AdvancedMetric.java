// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.progression;

import lombok.Generated;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import java.util.function.Predicate;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerStatisticsEntity;

public abstract class AdvancedMetric<T extends PlayerStatisticsEntity, D extends PlayerStatisticsEntity> implements Metric
{
    protected final String name;
    protected final List<T> firstData;
    protected final List<D> secondData;
    
    protected <G extends StatisticsEntity> List<G> sort(final List<G> input, final Predicate<G> predicate, final long start, final long end) {
        final List<G> newData = new ArrayList<G>();
        for (final G statisticsEntity : input) {
            if (predicate.test(statisticsEntity) && this.isCorrectEntity(statisticsEntity, start, end)) {
                newData.add(statisticsEntity);
            }
        }
        return newData;
    }
    
    protected <G extends StatisticsEntity> boolean isCorrectEntity(final G statisticsEntity, final long start, final long end) {
        return statisticsEntity.getTimeAdded() >= start && statisticsEntity.getTimeAdded() <= end;
    }
    
    @Generated
    public AdvancedMetric(final String name, final List<T> firstData, final List<D> secondData) {
        this.name = name;
        this.firstData = firstData;
        this.secondData = secondData;
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
}
