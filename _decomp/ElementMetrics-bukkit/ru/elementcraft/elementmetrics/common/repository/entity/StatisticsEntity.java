// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.repository.entity;

import org.jetbrains.annotations.NotNull;

public interface StatisticsEntity extends Comparable<StatisticsEntity>
{
    Long getTimeAdded();
    
    default int compareTo(@NotNull final StatisticsEntity other) {
        return Long.compare(this.getTimeAdded(), other.getTimeAdded());
    }
}
