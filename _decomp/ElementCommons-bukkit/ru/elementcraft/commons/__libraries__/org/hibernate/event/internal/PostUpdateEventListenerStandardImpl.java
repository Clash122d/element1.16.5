// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpdateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpdateEventListener;

public class PostUpdateEventListenerStandardImpl implements PostUpdateEventListener, CallbackRegistryConsumer
{
    private CallbackRegistry callbackRegistry;
    
    @Override
    public void injectCallbackRegistry(final CallbackRegistry callbackRegistry) {
        this.callbackRegistry = callbackRegistry;
    }
    
    @Override
    public void onPostUpdate(final PostUpdateEvent event) {
        this.handlePostUpdate(event.getEntity(), event.getSession());
    }
    
    private void handlePostUpdate(final Object entity, final EventSource source) {
        if (source == null || source.getPersistenceContextInternal().getEntry(entity).getStatus() != Status.DELETED) {
            this.callbackRegistry.postUpdate(entity);
        }
    }
    
    @Override
    public boolean requiresPostCommitHandling(final EntityPersister persister) {
        return this.callbackRegistry.hasRegisteredCallbacks(persister.getMappedClass(), CallbackType.POST_UPDATE);
    }
}
