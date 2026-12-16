// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class NewPlayersMetric extends CountMetric<PlayerPlaySessionEntity>
{
    public NewPlayersMetric(final List<PlayerPlaySessionEntity> statisticsEntityList) {
        super(statisticsEntityList, playerPlaySessionEntity -> true);
    }
    
    @Override
    public String getName() {
        return "\u041d\u043e\u0432\u044b\u0445 \u0438\u0433\u0440\u043e\u043a\u043e\u0432 (\u0448\u0442)";
    }
}
