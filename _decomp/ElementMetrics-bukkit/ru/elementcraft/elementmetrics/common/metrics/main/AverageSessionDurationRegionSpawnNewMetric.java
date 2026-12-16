// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import ru.elementcraft.elementmetrics.common.repository.entity.EventStatisticsEntity;
import java.util.Iterator;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionSpawnSessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.AverageMetric;

public class AverageSessionDurationRegionSpawnNewMetric extends AverageMetric<PlayerRegionSpawnSessionEntity>
{
    private final List<PlayerPlaySessionEntity> newPlayers;
    
    public AverageSessionDurationRegionSpawnNewMetric(final List<PlayerRegionSpawnSessionEntity> statisticsEntityList, final List<PlayerPlaySessionEntity> newPlayers) {
        super(statisticsEntityList);
        this.newPlayers = newPlayers;
    }
    
    @Override
    public String getName() {
        return "ASD SPAWN NEW";
    }
    
    public boolean isCorrectEntity(final PlayerRegionSpawnSessionEntity statisticsEntity, final long start, final long end) {
        return statisticsEntity.getTimeAdded() >= start && statisticsEntity.getTimeAdded() <= end && this.containNewPlayer(statisticsEntity);
    }
    
    private boolean containNewPlayer(final PlayerRegionSpawnSessionEntity statisticsEntity) {
        for (final PlayerPlaySessionEntity playerPlaySessionEntity : this.newPlayers) {
            if (statisticsEntity.getUuid().equals(playerPlaySessionEntity.getUuid())) {
                return true;
            }
        }
        return false;
    }
}
