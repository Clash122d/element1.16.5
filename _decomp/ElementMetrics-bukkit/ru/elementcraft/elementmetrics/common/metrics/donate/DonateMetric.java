// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.donate;

import lombok.Generated;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDonateEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class DonateMetric extends CountMetric<PlayerDonateEntity>
{
    private final String name;
    
    public DonateMetric(final List<PlayerDonateEntity> statisticsEntityList, final String name) {
        super(statisticsEntityList, playerDonateEntity -> playerDonateEntity.getDonate().equals(name));
        this.name = name;
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
}
