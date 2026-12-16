// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.pvp;

import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.elementcraft.elementmetrics.common.EventType;
import java.util.UUID;
import java.util.Set;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerTeleportedPvpEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class NonPVPCountMetric implements Metric
{
    private final List<PlayerPlaySessionEntity> playSessions;
    private final List<PlayerTeleportedPvpEntity> pvpEntities;
    
    public NonPVPCountMetric(final List<PlayerPlaySessionEntity> playSessions, final List<PlayerTeleportedPvpEntity> pvpEntities) {
        this.playSessions = playSessions;
        this.pvpEntities = pvpEntities;
    }
    
    @Override
    public String getName() {
        return "\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0438\u0433\u0440\u043e\u043a\u043e\u0432, \u043d\u0435 \u043f\u043e\u0431\u044b\u0432\u0430\u0432\u0448\u0438\u0445 \u0432 PvP";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final Set<UUID> activePlayers = this.playSessions.stream().filter(entity -> entity.getEventType() == EventType.ADDED && entity.getTimeAdded() >= start && entity.getTimeAdded() <= end).map((Function<? super Object, ?>)PlayerPlaySessionEntity::getUuid).collect((Collector<? super Object, ?, Set<UUID>>)Collectors.toSet());
        final Set<UUID> pvpPlayers = this.pvpEntities.stream().filter(entity -> entity.getTimeAdded() >= start && entity.getTimeAdded() <= end).map((Function<? super Object, ?>)PlayerTeleportedPvpEntity::getUuid).collect((Collector<? super Object, ?, Set<UUID>>)Collectors.toSet());
        activePlayers.removeAll(pvpPlayers);
        return activePlayers.size();
    }
}
