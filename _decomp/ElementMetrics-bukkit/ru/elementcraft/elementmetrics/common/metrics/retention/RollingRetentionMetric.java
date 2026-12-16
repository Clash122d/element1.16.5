// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.retention;

import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import java.util.List;

public class RollingRetentionMetric extends RetentionMetric
{
    public RollingRetentionMetric(final List<PlayerPlaySessionEntity> newPlayers, final List<PlayerPlaySessionEntity> currentPlayers) {
        super(newPlayers, currentPlayers);
    }
    
    @Override
    public String getName() {
        return "ROLLING RETENTION";
    }
    
    @Override
    protected List<PlayerPlaySessionEntity> calculateSessions(final long start, final long end) {
        final List<PlayerPlaySessionEntity> currentSessions = new ArrayList<PlayerPlaySessionEntity>();
        for (final PlayerPlaySessionEntity statisticsEntity : this.currentPlayers) {
            if (statisticsEntity.getTimeAdded() >= start) {
                currentSessions.add(statisticsEntity);
            }
        }
        return currentSessions;
    }
}
