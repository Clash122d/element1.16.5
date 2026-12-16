// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionSpawnSessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.AverageMetric;

public class AverageSessionDurationRegionSpawnMetric extends AverageMetric<PlayerRegionSpawnSessionEntity>
{
    public AverageSessionDurationRegionSpawnMetric(final List<PlayerRegionSpawnSessionEntity> statisticsEntityList) {
        super(statisticsEntityList);
    }
    
    @Override
    public String getName() {
        return "\u0421\u0440\u0435\u0434\u043d\u0435\u0435 \u0432\u0440\u0435\u043c\u044f \u043d\u0430 \u0441\u043f\u0430\u0432\u043d\u0435";
    }
}
