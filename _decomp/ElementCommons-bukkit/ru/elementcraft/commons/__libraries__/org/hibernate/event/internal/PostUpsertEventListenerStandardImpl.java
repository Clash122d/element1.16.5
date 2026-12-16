// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpsertEventListener;

public class PostUpsertEventListenerStandardImpl implements PostUpsertEventListener, CallbackRegistryConsumer
{
    private CallbackRegistry callbackRegistry;
    
    @Override
    public void injectCallbackRegistry(final CallbackRegistry callbackRegistry) {
        this.callbackRegistry = callbackRegistry;
    }
    
    @Override
    public void onPostUpsert(final PostUpsertEvent event) {
        this.handlePostUpsert(event.getEntity(), event.getSession());
    }
    
    private void handlePostUpsert(final Object entity, final EventSource source) {
    }
    
    @Override
    public boolean requiresPostCommitHandling(final EntityPersister persister) {
        return false;
    }
}
