// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization;

public interface SynchronizationCallbackTarget
{
    boolean isActive();
    
    void beforeCompletion();
    
    void afterCompletion(final boolean p0, final boolean p1);
}
