// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpluginstats.repository.entity;

import java.util.UUID;

public interface StatisticsEntity extends Comparable<StatisticsEntity>
{
    UUID getUuid();
    
    Long getTimeAdded();
    
    default int compareTo(final StatisticsEntity other) {
        return Long.compare(other.getTimeAdded(), this.getTimeAdded());
    }
}
