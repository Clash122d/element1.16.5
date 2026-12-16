// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.retention;

import lombok.Generated;
import java.time.Duration;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class RetentionMetric implements Metric
{
    protected final List<PlayerPlaySessionEntity> newPlayers;
    protected final List<PlayerPlaySessionEntity> currentPlayers;
    
    @Override
    public String getName() {
        return "RETENTION";
    }
    
    protected List<PlayerPlaySessionEntity> calculateSessions(final long start, final long end) {
        final List<PlayerPlaySessionEntity> currentSessions = new ArrayList<PlayerPlaySessionEntity>();
        for (final PlayerPlaySessionEntity statisticsEntity : this.currentPlayers) {
            if (statisticsEntity.getTimeAdded() >= start && statisticsEntity.getTimeAdded() <= end) {
                currentSessions.add(statisticsEntity);
            }
        }
        return currentSessions;
    }
    
    protected long calculateStartNew(final long start, final int day) {
        return start - Duration.ofDays(day * 2L - 1L).toMillis();
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final List<PlayerPlaySessionEntity> currentSessions = this.calculateSessions(start, end);
        final double currentUsers = currentSessions.size();
        final long startNew = this.calculateStartNew(start, day);
        final long endNew = startNew + Duration.ofDays(1L).toMillis();
        final List<PlayerPlaySessionEntity> currentNewPlayers = new ArrayList<PlayerPlaySessionEntity>();
        for (final PlayerPlaySessionEntity statisticsEntity : this.newPlayers) {
            if (statisticsEntity.getTimeAdded() >= startNew && statisticsEntity.getTimeAdded() <= endNew) {
                currentNewPlayers.add(statisticsEntity);
            }
        }
        double found = 0.0;
        for (final PlayerPlaySessionEntity playerPlaySessionEntity : currentSessions) {
            for (final PlayerPlaySessionEntity pl : currentNewPlayers) {
                if (pl.getUuid().equals(playerPlaySessionEntity.getUuid())) {
                    ++found;
                }
            }
        }
        if (found <= 0.0) {
            return 0;
        }
        return found / currentUsers * 100.0;
    }
    
    @Generated
    public RetentionMetric(final List<PlayerPlaySessionEntity> newPlayers, final List<PlayerPlaySessionEntity> currentPlayers) {
        this.newPlayers = newPlayers;
        this.currentPlayers = currentPlayers;
    }
}
