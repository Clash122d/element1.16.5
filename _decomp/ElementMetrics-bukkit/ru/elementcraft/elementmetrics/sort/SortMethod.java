// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.sort;

import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;

public interface SortMethod
{
     <T extends StatisticsEntity> boolean sort(final T statistics);
}
