// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.playtime;

import lombok.Generated;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import java.util.List;

public class TimeMetric implements PlayTimeMetric
{
    private final String name;
    private final List<PlayerPlaySessionEntity> sessions;
    
    @Override
    public Object calculateValue(final long start, final long end, final String serverName, final int day) {
        final List<PlayerPlaySessionEntity> sorted = new ArrayList<PlayerPlaySessionEntity>();
        for (final PlayerPlaySessionEntity statisticsEntity : this.sessions) {
            if (this.isCorrectEntity(statisticsEntity, serverName, start, end)) {
                sorted.add(statisticsEntity);
            }
        }
        return this.calculateTotalValue(sorted) / 1000L;
    }
    
    protected long calculateTotalValue(final List<PlayerPlaySessionEntity> entities) {
        long total = 0L;
        Long add = null;
        for (final PlayerPlaySessionEntity event : entities) {
            switch (event.getEventType()) {
                case ADDED: {
                    add = event.getTimeAdded();
                    continue;
                }
                case REMOVED: {
                    if (add != null) {
                        total += event.getTimeAdded() - add;
                        add = null;
                        continue;
                    }
                    continue;
                }
            }
        }
        return total;
    }
    
    protected boolean isCorrectEntity(final PlayerPlaySessionEntity statisticsEntity, final String serverName, final long start, final long end) {
        return statisticsEntity.getTimeAdded() >= start && statisticsEntity.getTimeAdded() <= end && statisticsEntity.getServerName().equals(serverName);
    }
    
    @Generated
    public TimeMetric(final String name, final List<PlayerPlaySessionEntity> sessions) {
        this.name = name;
        this.sessions = sessions;
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
}
