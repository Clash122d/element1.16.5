// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDuelSessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.AverageMetric;

public class AverageSessionDurationDuelsMetric extends AverageMetric<PlayerDuelSessionEntity>
{
    public AverageSessionDurationDuelsMetric(final List<PlayerDuelSessionEntity> statisticsEntityList) {
        super(statisticsEntityList);
    }
    
    @Override
    public String getName() {
        return "\u0421\u0440\u0435\u0434\u043d\u0435\u0435 \u0432\u0440\u0435\u043c\u044f \u0432 \u0434\u0443\u044d\u043b\u044f\u0445";
    }
}
