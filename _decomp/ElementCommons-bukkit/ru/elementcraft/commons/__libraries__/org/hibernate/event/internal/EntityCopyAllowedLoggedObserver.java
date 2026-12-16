// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.lang.invoke.SerializedLambda;
import java.util.Iterator;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.IdentitySet;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserverFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserver;

public final class EntityCopyAllowedLoggedObserver implements EntityCopyObserver
{
    private static final CoreMessageLogger LOG;
    public static final EntityCopyObserverFactory FACTORY_OF_SELF;
    public static final String SHORT_NAME = "log";
    private Map<String, Integer> countsByEntityName;
    private Map<Object, Set<Object>> managedToMergeEntitiesXref;
    
    private EntityCopyAllowedLoggedObserver() {
        this.managedToMergeEntitiesXref = null;
    }
    
    @Override
    public void entityCopyDetected(final Object managedEntity, final Object mergeEntity1, final Object mergeEntity2, final EventSource session) {
        final String entityName = session.getEntityName(managedEntity);
        EntityCopyAllowedLoggedObserver.LOG.trace(String.format("More than one representation of the same persistent entity being merged for: %s", MessageHelper.infoString(entityName, session.getIdentifier(managedEntity))));
        Set<Object> detachedEntitiesForManaged = null;
        if (this.managedToMergeEntitiesXref == null) {
            this.managedToMergeEntitiesXref = new IdentityHashMap<Object, Set<Object>>();
        }
        else {
            detachedEntitiesForManaged = this.managedToMergeEntitiesXref.get(managedEntity);
        }
        if (detachedEntitiesForManaged == null) {
            detachedEntitiesForManaged = new IdentitySet<Object>();
            this.managedToMergeEntitiesXref.put(managedEntity, detachedEntitiesForManaged);
            this.incrementEntityNameCount(entityName);
        }
        detachedEntitiesForManaged.add(mergeEntity1);
        detachedEntitiesForManaged.add(mergeEntity2);
    }
    
    private void incrementEntityNameCount(final String entityName) {
        Integer countBeforeIncrement = 0;
        if (this.countsByEntityName == null) {
            this.countsByEntityName = new TreeMap<String, Integer>();
        }
        else {
            countBeforeIncrement = this.countsByEntityName.get(entityName);
            if (countBeforeIncrement == null) {
                countBeforeIncrement = 0;
            }
        }
        this.countsByEntityName.put(entityName, countBeforeIncrement + 1);
    }
    
    @Override
    public void clear() {
        if (this.managedToMergeEntitiesXref != null) {
            this.managedToMergeEntitiesXref.clear();
            this.managedToMergeEntitiesXref = null;
        }
        if (this.countsByEntityName != null) {
            this.countsByEntityName.clear();
            this.countsByEntityName = null;
        }
    }
    
    @Override
    public void topLevelMergeComplete(final EventSource session) {
        if (this.countsByEntityName != null) {
            for (final Map.Entry<String, Integer> entry : this.countsByEntityName.entrySet()) {
                EntityCopyAllowedLoggedObserver.LOG.debug(String.format("Summary: number of %s entities with multiple representations merged: %d", entry.getKey(), entry.getValue()));
            }
        }
        else {
            EntityCopyAllowedLoggedObserver.LOG.debug("No entity copies merged.");
        }
        if (this.managedToMergeEntitiesXref != null) {
            for (final Map.Entry<Object, Set<Object>> entry2 : this.managedToMergeEntitiesXref.entrySet()) {
                final Object managedEntity = entry2.getKey();
                final Set<Object> mergeEntities = entry2.getValue();
                final StringBuilder sb = new StringBuilder("Details: merged ").append(mergeEntities.size()).append(" representations of the same entity ").append(MessageHelper.infoString(session.getEntityName(managedEntity), session.getIdentifier(managedEntity))).append(" being merged: ");
                boolean first = true;
                for (final Object mergeEntity : mergeEntities) {
                    if (first) {
                        first = false;
                    }
                    else {
                        sb.append(", ");
                    }
                    sb.append(this.getManagedOrDetachedEntityString(managedEntity, mergeEntity));
                }
                sb.append("; resulting managed entity: [").append(managedEntity).append(']');
                EntityCopyAllowedLoggedObserver.LOG.debug(sb.toString());
            }
        }
    }
    
    private String getManagedOrDetachedEntityString(final Object managedEntity, final Object mergeEntity) {
        return (mergeEntity == managedEntity) ? ("Managed: [" + mergeEntity) : ("Detached: [" + mergeEntity);
    }
    
    static {
        LOG = CoreLogging.messageLogger(EntityCopyAllowedLoggedObserver.class);
        FACTORY_OF_SELF = EntityCopyAllowedLoggedObserver::new;
    }
}
