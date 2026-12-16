// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;

final class EmptyCallbackRegistryImpl implements CallbackRegistry
{
    @Override
    public boolean hasRegisteredCallbacks(final Class<?> entityClass, final CallbackType callbackType) {
        return false;
    }
    
    @Override
    public void preCreate(final Object entity) {
    }
    
    @Override
    public void postCreate(final Object entity) {
    }
    
    @Override
    public boolean preUpdate(final Object entity) {
        return false;
    }
    
    @Override
    public void postUpdate(final Object entity) {
    }
    
    @Override
    public void preRemove(final Object entity) {
    }
    
    @Override
    public void postRemove(final Object entity) {
    }
    
    @Override
    public boolean postLoad(final Object entity) {
        return false;
    }
    
    @Override
    public void release() {
    }
}
