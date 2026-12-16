// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPartySessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.AverageMetric;

public class AveragePartyTimeMetric extends AverageMetric<PlayerPartySessionEntity>
{
    public AveragePartyTimeMetric(final List<PlayerPartySessionEntity> statisticsEntityList) {
        super(statisticsEntityList);
    }
    
    @Override
    public String getName() {
        return "PARTY TIME";
    }
}
