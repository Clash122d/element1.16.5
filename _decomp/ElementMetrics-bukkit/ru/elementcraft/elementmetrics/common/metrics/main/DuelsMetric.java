// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import ru.elementcraft.elementmetrics.common.EventType;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDuelSessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class DuelsMetric extends CountMetric<PlayerDuelSessionEntity>
{
    public DuelsMetric(final List<PlayerDuelSessionEntity> statisticsEntityList) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getEventType() == EventType.ADDED);
    }
    
    @Override
    public String getName() {
        return "\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0434\u0443\u044d\u043b\u0435\u0439";
    }
    
    @Override
    protected long totalCount(final long total) {
        return total / 2L;
    }
}
