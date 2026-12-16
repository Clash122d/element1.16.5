// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerKillEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class KillWorldMetric extends CountMetric<PlayerKillEntity>
{
    public KillWorldMetric(final List<PlayerKillEntity> statisticsEntityList) {
        super(statisticsEntityList, statisticsEntity -> !statisticsEntity.getInPvpZone() && !statisticsEntity.getInDuels());
    }
    
    @Override
    public String getName() {
        return "PLAYER KILLS WORLD";
    }
}
