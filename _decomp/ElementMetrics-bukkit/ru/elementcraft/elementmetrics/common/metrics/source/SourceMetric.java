// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.source;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueAddressEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class SourceMetric extends CountMetric<PlayerUniqueAddressEntity>
{
    private final String address;
    
    public SourceMetric(final List<PlayerUniqueAddressEntity> statisticsEntityList, final String address) {
        super(statisticsEntityList, playerUniqueAddressEntity -> playerUniqueAddressEntity.getAddress().equals(address));
        this.address = address;
    }
    
    @Override
    public String getName() {
        return this.address;
    }
}
