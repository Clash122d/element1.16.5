// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public interface EntityCopyObserver
{
    void entityCopyDetected(final Object p0, final Object p1, final Object p2, final EventSource p3);
    
    void topLevelMergeComplete(final EventSource p0);
    
    void clear();
}
