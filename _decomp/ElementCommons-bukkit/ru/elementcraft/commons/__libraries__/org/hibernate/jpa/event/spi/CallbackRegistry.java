// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi;

public interface CallbackRegistry
{
    boolean hasRegisteredCallbacks(final Class<?> p0, final CallbackType p1);
    
    void preCreate(final Object p0);
    
    void postCreate(final Object p0);
    
    boolean preUpdate(final Object p0);
    
    void postUpdate(final Object p0);
    
    void preRemove(final Object p0);
    
    void postRemove(final Object p0);
    
    boolean postLoad(final Object p0);
    
    void release();
}
