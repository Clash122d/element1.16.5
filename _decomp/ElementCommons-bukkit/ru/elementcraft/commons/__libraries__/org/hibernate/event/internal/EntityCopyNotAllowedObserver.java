// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import java.lang.invoke.SerializedLambda;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserverFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserver;

public final class EntityCopyNotAllowedObserver implements EntityCopyObserver
{
    public static final String SHORT_NAME = "disallow";
    private static final EntityCopyNotAllowedObserver INSTANCE;
    public static final EntityCopyObserverFactory FACTORY_OF_SELF;
    
    private EntityCopyNotAllowedObserver() {
    }
    
    @Override
    public void entityCopyDetected(final Object managedEntity, final Object mergeEntity1, final Object mergeEntity2, final EventSource session) {
        if (mergeEntity1 == managedEntity && mergeEntity2 == managedEntity) {
            throw new AssertionFailure("entity1 and entity2 are the same as managedEntity; must be different.");
        }
        final String managedEntityString = MessageHelper.infoString(session.getEntityName(managedEntity), session.getIdentifier(managedEntity));
        throw new IllegalStateException("Multiple representations of the same entity " + managedEntityString + " are being merged. " + this.getManagedOrDetachedEntityString(managedEntity, mergeEntity1) + "; " + this.getManagedOrDetachedEntityString(managedEntity, mergeEntity2));
    }
    
    private String getManagedOrDetachedEntityString(final Object managedEntity, final Object entity) {
        if (entity == managedEntity) {
            return "Managed: [" + entity;
        }
        return "Detached: [" + entity;
    }
    
    @Override
    public void clear() {
    }
    
    @Override
    public void topLevelMergeComplete(final EventSource session) {
    }
    
    static {
        INSTANCE = new EntityCopyNotAllowedObserver();
        FACTORY_OF_SELF = (() -> EntityCopyNotAllowedObserver.INSTANCE);
    }
}
