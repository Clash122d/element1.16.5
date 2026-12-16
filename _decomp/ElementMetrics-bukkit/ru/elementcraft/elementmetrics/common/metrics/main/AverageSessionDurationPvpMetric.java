// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPvpSessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.AverageMetric;

public class AverageSessionDurationPvpMetric extends AverageMetric<PlayerPvpSessionEntity>
{
    public AverageSessionDurationPvpMetric(final List<PlayerPvpSessionEntity> statisticsEntityList) {
        super(statisticsEntityList);
    }
    
    @Override
    public String getName() {
        return "\u0421\u0440\u0435\u0434\u043d\u0435\u0435 \u0432\u0440\u0435\u043c\u044f \u0432 \u043f\u0432\u043f";
    }
}
