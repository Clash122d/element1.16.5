// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import lombok.Generated;
import ru.elementcraft.elementmetrics.common.EventType;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.MoneyStatisticsEntity;

public class MoneyMetric<T extends MoneyStatisticsEntity> extends CountMetric<T>
{
    private final String name;
    
    public MoneyMetric(final String name, final List<T> statisticsEntityList, final EventType eventType) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getEventType() == eventType);
        this.name = name;
    }
    
    @Override
    protected long count(final long currentCount, final T statisticsEntity) {
        return (long)(currentCount + statisticsEntity.getMoney());
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
}
