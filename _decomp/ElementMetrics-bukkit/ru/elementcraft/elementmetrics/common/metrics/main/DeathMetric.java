// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDeathEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class DeathMetric extends CountMetric<PlayerDeathEntity>
{
    private final boolean pvp;
    
    public DeathMetric(final List<PlayerDeathEntity> statisticsEntityList, final boolean pvp) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getPvp() == pvp);
        this.pvp = pvp;
    }
    
    @Override
    public String getName() {
        return this.pvp ? "\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0441\u043c\u0435\u0440\u0442\u0435\u0439 \u0432 \u043f\u0432\u043f" : "\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0441\u043c\u0435\u0440\u0442\u0435\u0439 \u043d\u0435 \u0432 \u043f\u0432\u043f";
    }
}
