// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.enderchest;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotQuestEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class EnderChestPurchaseQuestMetric extends CountMetric<PlayerPurchaseEnderChestSlotQuestEntity>
{
    public EnderChestPurchaseQuestMetric(final List<PlayerPurchaseEnderChestSlotQuestEntity> statisticsEntityList) {
        super(statisticsEntityList, playerPurchaseEnderChestSlotQuestEntity -> true);
    }
    
    @Override
    public String getName() {
        return "\u0423\u043b\u0443\u0447\u0448\u0435\u043d\u0438\u044f \u0437\u0430 \u043a\u0432\u0435\u0441\u0442\u044b, \u043d\u043e \u043a\u0443\u043f\u043b\u0435\u043d\u043d\u044b\u0435 \u0437\u0430 \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u044b";
    }
}
