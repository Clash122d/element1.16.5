// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.retention;

import java.time.Duration;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import java.util.List;

public class ExactRetentionMetric extends RetentionMetric
{
    private final int day;
    
    public ExactRetentionMetric(final List<PlayerPlaySessionEntity> newPlayers, final List<PlayerPlaySessionEntity> currentPlayers, final int day) {
        super(newPlayers, currentPlayers);
        this.day = day;
    }
    
    @Override
    public String getName() {
        return "R" + this.day;
    }
    
    @Override
    protected long calculateStartNew(final long start, final int day) {
        return start - Duration.ofDays(this.day * 2L - 1L).toMillis();
    }
}
