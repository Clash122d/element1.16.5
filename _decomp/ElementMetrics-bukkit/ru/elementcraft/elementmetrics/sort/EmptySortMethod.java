// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.sort;

import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;

public class EmptySortMethod implements SortMethod
{
    @Override
    public <T extends StatisticsEntity> boolean sort(final T playerUniqueStatisticsEntity) {
        return true;
    }
}
