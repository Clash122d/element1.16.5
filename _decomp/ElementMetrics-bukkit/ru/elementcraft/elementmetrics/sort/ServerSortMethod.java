// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.sort;

import lombok.Generated;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWorldStatisticsEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;

public class ServerSortMethod implements SortMethod
{
    private final String serverName;
    
    @Override
    public <T extends StatisticsEntity> boolean sort(final T statistics) {
        if (statistics instanceof final PlayerWorldStatisticsEntity worldStatisticsEntity) {
            if (worldStatisticsEntity.getServerName().equals(this.serverName)) {
                return true;
            }
        }
        return false;
    }
    
    @Generated
    public ServerSortMethod(final String serverName) {
        this.serverName = serverName;
    }
}
