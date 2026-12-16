// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.enderchest;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerGetEnderChestSlotQuestEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class EnderChestQuestMetric extends CountMetric<PlayerGetEnderChestSlotQuestEntity>
{
    public EnderChestQuestMetric(final List<PlayerGetEnderChestSlotQuestEntity> statisticsEntityList) {
        super(statisticsEntityList, playerEntity -> true);
    }
    
    @Override
    public String getName() {
        return "\u0423\u043b\u0443\u0447\u0448\u0435\u043d\u0438\u044f \u0437\u0430 \u043a\u0432\u0435\u0441\u0442\u044b";
    }
}
