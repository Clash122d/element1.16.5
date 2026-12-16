// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ReplicateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ReplicateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.ReplicationMode;

@Deprecated(since = "6")
public class DefaultReplicateEventListener extends AbstractSaveEventListener<ReplicationMode> implements ReplicateEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onReplicate(final ReplicateEvent event) {
        final EventSource source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        if (persistenceContext.reassociateIfUninitializedProxy(event.getObject())) {
            DefaultReplicateEventListener.LOG.trace("Uninitialized proxy passed to replicate()");
            return;
        }
        final Object entity = persistenceContext.unproxyAndReassociate(event.getObject());
        if (persistenceContext.isEntryFor(entity)) {
            DefaultReplicateEventListener.LOG.trace("Ignoring persistent instance passed to replicate()");
            return;
        }
        final EntityPersister persister = source.getEntityPersister(event.getEntityName(), entity);
        final Object id = persister.getIdentifier(entity, source);
        if (id == null) {
            throw new TransientObjectException("instance with null id passed to replicate()");
        }
        final ReplicationMode replicationMode = event.getReplicationMode();
        final Object oldVersion = (replicationMode == ReplicationMode.EXCEPTION) ? null : persister.getCurrentVersion(id, source);
        if (oldVersion != null) {
            if (DefaultReplicateEventListener.LOG.isTraceEnabled()) {
                DefaultReplicateEventListener.LOG.tracev("Found existing row for {0}", MessageHelper.infoString(persister, id, event.getFactory()));
            }
            final BasicType<Object> versionType = (BasicType<Object>)persister.getVersionType();
            final Object realOldVersion = persister.isVersioned() ? oldVersion : null;
            final boolean canReplicate = replicationMode.shouldOverwriteCurrentVersion(entity, realOldVersion, persister.getVersion(entity), versionType);
            if (canReplicate) {
                this.performReplication(entity, id, realOldVersion, persister, replicationMode, source);
            }
            else if (DefaultReplicateEventListener.LOG.isTraceEnabled()) {
                DefaultReplicateEventListener.LOG.trace("No need to replicate");
            }
        }
        else {
            if (DefaultReplicateEventListener.LOG.isTraceEnabled()) {
                DefaultReplicateEventListener.LOG.tracev("No existing row, replicating new instance {0}", MessageHelper.infoString(persister, id, event.getFactory()));
            }
            final boolean regenerate = persister.isIdentifierAssignedByInsert();
            final EntityKey key = regenerate ? null : source.generateEntityKey(id, persister);
            this.performSaveOrReplicate(entity, key, persister, regenerate, replicationMode, source, false);
        }
    }
    
    @Override
    protected boolean visitCollectionsBeforeSave(final Object entity, final Object id, final Object[] values, final Type[] types, final EventSource source) {
        final OnReplicateVisitor visitor = new OnReplicateVisitor(source, id, entity, false);
        visitor.processEntityPropertyValues(values, types);
        return super.visitCollectionsBeforeSave(entity, id, values, types, source);
    }
    
    @Override
    protected boolean substituteValuesIfNecessary(final Object entity, final Object id, final Object[] values, final EntityPersister persister, final SessionImplementor source) {
        return false;
    }
    
    @Override
    protected boolean isVersionIncrementDisabled() {
        return true;
    }
    
    private void performReplication(final Object entity, final Object id, final Object version, final EntityPersister persister, final ReplicationMode replicationMode, final EventSource source) throws HibernateException {
        if (DefaultReplicateEventListener.LOG.isTraceEnabled()) {
            DefaultReplicateEventListener.LOG.tracev("Replicating changes to {0}", MessageHelper.infoString(persister, id, source.getFactory()));
        }
        new OnReplicateVisitor(source, id, entity, true).process(entity, persister);
        source.getPersistenceContextInternal().addEntity(entity, persister.isMutable() ? Status.MANAGED : Status.READ_ONLY, null, source.generateEntityKey(id, persister), version, LockMode.NONE, true, persister, true);
        this.cascadeAfterReplicate(entity, persister, replicationMode, source);
    }
    
    private void cascadeAfterReplicate(final Object entity, final EntityPersister persister, final ReplicationMode replicationMode, final EventSource source) {
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(CascadingActions.REPLICATE, CascadePoint.AFTER_UPDATE, source, persister, entity, replicationMode);
        }
        finally {
            persistenceContext.decrementCascadeLevel();
        }
    }
    
    @Override
    protected CascadingAction<ReplicationMode> getCascadeAction() {
        return CascadingActions.REPLICATE;
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultReplicateEventListener.class);
    }
}
