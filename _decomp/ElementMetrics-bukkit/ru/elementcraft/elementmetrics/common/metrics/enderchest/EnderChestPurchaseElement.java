// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.enderchest;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotElementEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class EnderChestPurchaseElement extends CountMetric<PlayerPurchaseEnderChestSlotElementEntity>
{
    public EnderChestPurchaseElement(final List<PlayerPurchaseEnderChestSlotElementEntity> statisticsEntityList) {
        super(statisticsEntityList, playerPurchaseEnderChestSlotElementEntity -> true);
    }
    
    @Override
    public String getName() {
        return "\u0423\u043b\u0443\u0447\u0448\u0435\u043d\u0438\u044f \u0437\u0430 \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u044b";
    }
}
