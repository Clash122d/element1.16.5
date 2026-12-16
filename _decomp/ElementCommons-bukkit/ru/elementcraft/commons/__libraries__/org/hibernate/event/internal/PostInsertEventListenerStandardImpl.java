// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEventListener;

public class PostInsertEventListenerStandardImpl implements PostInsertEventListener, CallbackRegistryConsumer
{
    private CallbackRegistry callbackRegistry;
    
    @Override
    public void injectCallbackRegistry(final CallbackRegistry callbackRegistry) {
        this.callbackRegistry = callbackRegistry;
    }
    
    @Override
    public void onPostInsert(final PostInsertEvent event) {
        final Object entity = event.getEntity();
        this.callbackRegistry.postCreate(entity);
    }
    
    @Override
    public boolean requiresPostCommitHandling(final EntityPersister persister) {
        return this.callbackRegistry.hasRegisteredCallbacks(persister.getMappedClass(), CallbackType.POST_PERSIST);
    }
}
