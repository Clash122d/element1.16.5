// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerKillEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class KillDuelsMetric extends CountMetric<PlayerKillEntity>
{
    public KillDuelsMetric(final List<PlayerKillEntity> statisticsEntityList) {
        super(statisticsEntityList, PlayerKillEntity::getInDuels);
    }
    
    @Override
    public String getName() {
        return "PLAYER KILLS DUELS";
    }
}
