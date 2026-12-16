// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.progression;

import java.util.function.Predicate;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerStatisticsEntity;

public class CountAdvancedAverageMetric<T extends PlayerStatisticsEntity, D extends PlayerStatisticsEntity> extends AdvancedAverageMetric<T, D>
{
    public CountAdvancedAverageMetric(final String name, final List<T> firstData, final List<D> secondData, final Predicate<D> secondTest) {
        super(name, firstData, secondData, secondTest);
    }
    
    public CountAdvancedAverageMetric(final String name, final List<T> firstData, final List<D> secondData) {
        this(name, firstData, (List<PlayerStatisticsEntity>)secondData, d -> true);
    }
    
    @Override
    protected Object handleValue(final List<Long> times) {
        return times.size();
    }
}
