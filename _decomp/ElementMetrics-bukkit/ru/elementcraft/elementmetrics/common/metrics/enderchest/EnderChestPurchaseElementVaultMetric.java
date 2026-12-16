// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.enderchest;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotElementVaultEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class EnderChestPurchaseElementVaultMetric extends CountMetric<PlayerPurchaseEnderChestSlotElementVaultEntity>
{
    public EnderChestPurchaseElementVaultMetric(final List<PlayerPurchaseEnderChestSlotElementVaultEntity> statisticsEntityList) {
        super(statisticsEntityList, playerPurchaseEnderChestSlotElementVaultEntity -> true);
    }
    
    @Override
    public String getName() {
        return "\u0423\u043b\u0443\u0447\u0448\u0435\u043d\u0438\u044f \u0437\u0430 \u0437\u043e\u043b\u043e\u0442\u043e, \u043d\u043e \u043a\u0443\u043f\u043b\u0435\u043d\u043d\u044b\u0435 \u0437\u0430 \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u044b";
    }
}
