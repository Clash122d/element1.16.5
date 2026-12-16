// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.sort;

import lombok.Generated;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWorldStatisticsEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;

public class DomainSortMethod implements SortMethod
{
    private final String domainName;
    
    @Override
    public <T extends StatisticsEntity> boolean sort(final T statistics) {
        if (statistics instanceof final PlayerWorldStatisticsEntity worldStatisticsEntity) {
            if (worldStatisticsEntity.getDomainName().equals(this.domainName)) {
                return true;
            }
        }
        return false;
    }
    
    @Generated
    public DomainSortMethod(final String domainName) {
        this.domainName = domainName;
    }
}
