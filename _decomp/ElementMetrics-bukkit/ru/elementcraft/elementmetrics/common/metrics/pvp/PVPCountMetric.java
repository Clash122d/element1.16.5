// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.pvp;

import java.util.function.Function;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerTeleportedPvpEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class PVPCountMetric implements Metric
{
    private final List<PlayerTeleportedPvpEntity> pvpEntities;
    
    public PVPCountMetric(final List<PlayerTeleportedPvpEntity> pvpEntities) {
        this.pvpEntities = pvpEntities;
    }
    
    @Override
    public String getName() {
        return "\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0438\u0433\u0440\u043e\u043a\u043e\u0432, \u043f\u043e\u0431\u044b\u0432\u0430\u0432\u0448\u0438\u0445 \u0432 PvP";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        return this.pvpEntities.stream().filter(entity -> entity.getTimeAdded() >= start && entity.getTimeAdded() <= end).map((Function<? super Object, ?>)PlayerTeleportedPvpEntity::getUuid).distinct().count();
    }
}
