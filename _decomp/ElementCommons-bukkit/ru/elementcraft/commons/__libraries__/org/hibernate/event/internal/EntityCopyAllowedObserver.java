// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import java.lang.invoke.SerializedLambda;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserverFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserver;

public final class EntityCopyAllowedObserver implements EntityCopyObserver
{
    public static final String SHORT_NAME = "allow";
    private static final EntityCopyObserver INSTANCE;
    public static final EntityCopyObserverFactory FACTORY_OF_SELF;
    
    private EntityCopyAllowedObserver() {
    }
    
    @Override
    public void entityCopyDetected(final Object managedEntity, final Object mergeEntity1, final Object mergeEntity2, final EventSource session) {
    }
    
    @Override
    public void clear() {
    }
    
    @Override
    public void topLevelMergeComplete(final EventSource session) {
    }
    
    static {
        INSTANCE = new EntityCopyAllowedObserver();
        FACTORY_OF_SELF = (() -> EntityCopyAllowedObserver.INSTANCE);
    }
}
