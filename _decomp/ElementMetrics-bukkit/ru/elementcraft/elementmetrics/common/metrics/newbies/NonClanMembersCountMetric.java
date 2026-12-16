// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.newbies;

import ru.elementcraft.elementmetrics.common.EventType;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerClanStatisticsEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class NonClanMembersCountMetric extends CountMetric<PlayerClanStatisticsEntity>
{
    public NonClanMembersCountMetric(final List<PlayerClanStatisticsEntity> statisticsEntityList) {
        super(statisticsEntityList, s -> s.getEventType() == EventType.REMOVED);
    }
    
    @Override
    public String getName() {
        return "\u041a\u043e\u043b-\u0432\u043e \u0443\u043d\u0438\u043a. \u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u043d\u0435 \u0432 \u043a\u043b\u0430\u043d\u0435";
    }
}
