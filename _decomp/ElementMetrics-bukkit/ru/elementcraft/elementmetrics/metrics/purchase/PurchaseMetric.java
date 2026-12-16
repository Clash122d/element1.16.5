// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.metrics.purchase;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class PurchaseMetric extends CountMetric<PlayerPurchaseEntity>
{
    private final String purchase;
    
    public PurchaseMetric(final List<PlayerPurchaseEntity> statisticsEntityList, final String purchase) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getPurchaseName().equals(purchase));
        this.purchase = purchase;
    }
    
    @Override
    public String getName() {
        return this.purchase;
    }
}
