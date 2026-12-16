// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import lombok.Generated;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class DailyActiveUserMetric implements Metric
{
    private final List<PlayerPlaySessionEntity> statisticsEntityList;
    
    @Override
    public String getName() {
        return "\u0423\u043d\u0438\u043a\u0430\u043b\u044c\u043d\u044b\u0435 \u0438\u0433\u0440\u043e\u043a\u0438";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final Map<String, PlayerPlaySessionEntity> unique = new HashMap<String, PlayerPlaySessionEntity>();
        for (final PlayerPlaySessionEntity statisticsEntity : this.statisticsEntityList) {
            if (statisticsEntity.getTimeAdded() >= start && statisticsEntity.getTimeAdded() <= end) {
                unique.putIfAbsent(statisticsEntity.getPlayerName(), statisticsEntity);
            }
        }
        return unique.size();
    }
    
    @Generated
    public DailyActiveUserMetric(final List<PlayerPlaySessionEntity> statisticsEntityList) {
        this.statisticsEntityList = statisticsEntityList;
    }
}
