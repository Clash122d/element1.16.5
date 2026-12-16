// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionPvpSessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.AverageMetric;

public class AverageSessionDurationRegionPvpMetric extends AverageMetric<PlayerRegionPvpSessionEntity>
{
    public AverageSessionDurationRegionPvpMetric(final List<PlayerRegionPvpSessionEntity> statisticsEntityList) {
        super(statisticsEntityList);
    }
    
    @Override
    public String getName() {
        return "ASD PVP ZONE";
    }
}
