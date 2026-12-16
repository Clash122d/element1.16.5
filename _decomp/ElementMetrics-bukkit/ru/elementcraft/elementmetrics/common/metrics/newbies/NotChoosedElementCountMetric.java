// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.newbies;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerLeavedSpawnAbilitiesEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class NotChoosedElementCountMetric extends CountMetric<PlayerLeavedSpawnAbilitiesEntity>
{
    public NotChoosedElementCountMetric(final List<PlayerLeavedSpawnAbilitiesEntity> statisticsEntityList) {
        super(statisticsEntityList, PlayerLeavedSpawnAbilitiesEntity::isNotSetElement);
    }
    
    @Override
    public String getName() {
        return "\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u041d\u0415 \u0432\u044b\u0431\u0440\u0430\u0432\u0448\u0438\u0445 \u0441\u0442\u0438\u0445\u0438\u044e";
    }
}
