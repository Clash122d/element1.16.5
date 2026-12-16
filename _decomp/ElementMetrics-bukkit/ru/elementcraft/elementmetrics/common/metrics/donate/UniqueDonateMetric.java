// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.donate;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueDonateEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class UniqueDonateMetric extends CountMetric<PlayerUniqueDonateEntity>
{
    public UniqueDonateMetric(final List<PlayerUniqueDonateEntity> statisticsEntityList) {
        super(statisticsEntityList, playerUniqueAddressEntity -> true);
    }
    
    @Override
    public String getName() {
        return "UNIQUE";
    }
}
