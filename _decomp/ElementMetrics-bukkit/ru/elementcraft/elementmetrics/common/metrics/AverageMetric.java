// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics;

import lombok.Generated;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.EventStatisticsEntity;

public abstract class AverageMetric<T extends EventStatisticsEntity> implements Metric
{
    private final List<T> statisticsEntityList;
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final List<T> sorted = new ArrayList<T>();
        for (final T statisticsEntity : this.statisticsEntityList) {
            if (this.isCorrectEntity(statisticsEntity, start, end)) {
                sorted.add(statisticsEntity);
            }
        }
        final double total = (double)this.calculateTotalValue(sorted);
        if (total <= 0.0) {
            return 0;
        }
        return total / sorted.size();
    }
    
    protected long calculateTotalValue(final List<T> entities) {
        final Map<String, List<T>> players = new HashMap<String, List<T>>();
        for (final T playerSessionEntity : entities) {
            final List<T> list = players.computeIfAbsent(playerSessionEntity.getPlayerName(), string -> new ArrayList());
            list.add(playerSessionEntity);
        }
        long total = 0L;
        for (final List<T> playerSessionEntities : players.values()) {
            final long data = this.calculateTotalValueByPlayer(playerSessionEntities) / 1000L;
            total += data;
        }
        return total;
    }
    
    protected long calculateTotalValueByPlayer(final List<T> entities) {
        long total = 0L;
        Long add = null;
        for (final T event : entities) {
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
    
    protected boolean isCorrectEntity(final T statisticsEntity, final long start, final long end) {
        return statisticsEntity.getTimeAdded() >= start && statisticsEntity.getTimeAdded() <= end;
    }
    
    @Generated
    public AverageMetric(final List<T> statisticsEntityList) {
        this.statisticsEntityList = statisticsEntityList;
    }
}
