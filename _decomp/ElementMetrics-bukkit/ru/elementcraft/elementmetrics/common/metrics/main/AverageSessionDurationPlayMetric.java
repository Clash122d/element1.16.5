// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.main;

import lombok.Generated;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.AverageMetric;

public class AverageSessionDurationPlayMetric extends AverageMetric<PlayerPlaySessionEntity>
{
    private final String name;
    
    public AverageSessionDurationPlayMetric(final String name, final List<PlayerPlaySessionEntity> statisticsEntityList) {
        super(statisticsEntityList);
        this.name = name;
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
}
