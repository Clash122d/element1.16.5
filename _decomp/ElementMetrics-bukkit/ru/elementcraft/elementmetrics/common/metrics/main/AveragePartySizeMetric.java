// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.Iterator;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPartySessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.AverageMetric;

public class AveragePartySizeMetric extends AverageMetric<PlayerPartySessionEntity>
{
    public AveragePartySizeMetric(final List<PlayerPartySessionEntity> statisticsEntityList) {
        super(statisticsEntityList);
    }
    
    @Override
    public String getName() {
        return "PARTY SIZE";
    }
    
    @Override
    protected long calculateTotalValueByPlayer(final List<PlayerPartySessionEntity> entities) {
        long total = 0L;
        Long add = null;
        for (final PlayerPartySessionEntity event : entities) {
            switch (event.getEventType()) {
                case ADDED: {
                    add = event.getPartyCount();
                    continue;
                }
                case REMOVED: {
                    if (add != null) {
                        total += add;
                        add = null;
                        continue;
                    }
                    continue;
                }
            }
        }
        return total;
    }
}
