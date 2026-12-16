// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.domain;

import lombok.Generated;
import java.time.Duration;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDomainEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class DomainRetentionMetric implements Metric
{
    private final String address;
    private final List<PlayerDomainEntity> newPlayers;
    private final List<PlayerDomainEntity> currentPlayers;
    
    @Override
    public String getName() {
        return this.address;
    }
    
    private List<PlayerDomainEntity> calculateSessions(final long start, final long end) {
        final List<PlayerDomainEntity> currentSessions = new ArrayList<PlayerDomainEntity>();
        for (final PlayerDomainEntity statisticsEntity : this.currentPlayers) {
            if (statisticsEntity.getAddress().equals(this.address) && statisticsEntity.getTimeAdded() >= start && statisticsEntity.getTimeAdded() <= end) {
                currentSessions.add(statisticsEntity);
            }
        }
        return currentSessions;
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final List<PlayerDomainEntity> currentSessions = this.calculateSessions(start, end);
        final double currentUsers = currentSessions.size();
        final long startNew = start - Duration.ofDays(day * 2L - 1L).toMillis();
        final long endNew = startNew + Duration.ofDays(1L).toMillis();
        final List<PlayerDomainEntity> currentNewPlayers = new ArrayList<PlayerDomainEntity>();
        for (final PlayerDomainEntity statisticsEntity : this.newPlayers) {
            if (statisticsEntity.getAddress().equals(this.address) && statisticsEntity.getTimeAdded() >= startNew && statisticsEntity.getTimeAdded() <= endNew) {
                currentNewPlayers.add(statisticsEntity);
            }
        }
        double found = 0.0;
        for (final PlayerDomainEntity playerDomainEntity : currentSessions) {
            for (final PlayerDomainEntity pl : currentNewPlayers) {
                if (pl.getUuid().equals(playerDomainEntity.getUuid())) {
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
    public DomainRetentionMetric(final String address, final List<PlayerDomainEntity> newPlayers, final List<PlayerDomainEntity> currentPlayers) {
        this.address = address;
        this.newPlayers = newPlayers;
        this.currentPlayers = currentPlayers;
    }
}
