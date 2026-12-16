// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FastSessionServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.BeforeTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.AfterTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ComparableExecutable;

public abstract class EntityAction implements ComparableExecutable, AfterTransactionCompletionProcess
{
    private final String entityName;
    private final Object id;
    private transient Object instance;
    private transient EventSource session;
    private transient EntityPersister persister;
    private transient boolean veto;
    
    protected EntityAction(final EventSource session, final Object id, final Object instance, final EntityPersister persister) {
        this.entityName = persister.getEntityName();
        this.id = id;
        this.instance = instance;
        this.session = session;
        this.persister = persister;
    }
    
    public boolean isVeto() {
        return this.veto;
    }
    
    public void setVeto(final boolean veto) {
        this.veto = veto;
    }
    
    @Override
    public BeforeTransactionCompletionProcess getBeforeTransactionCompletionProcess() {
        return null;
    }
    
    @Override
    public AfterTransactionCompletionProcess getAfterTransactionCompletionProcess() {
        return this.needsAfterTransactionCompletion() ? this : null;
    }
    
    protected abstract boolean hasPostCommitEventListeners();
    
    protected boolean needsAfterTransactionCompletion() {
        return this.persister.canWriteToCache() || this.hasPostCommitEventListeners();
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public final Object getId() {
        if (this.id instanceof DelayedPostInsertIdentifier) {
            final EntityEntry entry = this.session.getPersistenceContextInternal().getEntry(this.instance);
            final Object eeId = (entry == null) ? null : entry.getId();
            return (eeId instanceof DelayedPostInsertIdentifier) ? null : eeId;
        }
        return this.id;
    }
    
    public final DelayedPostInsertIdentifier getDelayedId() {
        return (this.id instanceof DelayedPostInsertIdentifier) ? ((DelayedPostInsertIdentifier)this.id) : null;
    }
    
    public final Object getInstance() {
        return this.instance;
    }
    
    public final EventSource getSession() {
        return this.session;
    }
    
    public final EntityPersister getPersister() {
        return this.persister;
    }
    
    @Override
    public final String[] getPropertySpaces() {
        return this.persister.getPropertySpaces();
    }
    
    @Override
    public void beforeExecutions() {
        throw new AssertionFailure("beforeExecutions() called for non-collection action");
    }
    
    @Override
    public String toString() {
        return StringHelper.unqualify(this.getClass().getName()) + MessageHelper.infoString(this.entityName, this.id);
    }
    
    @Override
    public int compareTo(final ComparableExecutable o) {
        final int roleComparison = this.entityName.compareTo(o.getPrimarySortClassifier());
        return (roleComparison != 0) ? roleComparison : this.persister.getIdentifierType().compare(this.id, o.getSecondarySortIndex(), this.session.getSessionFactory());
    }
    
    @Override
    public String getPrimarySortClassifier() {
        return this.entityName;
    }
    
    @Override
    public Object getSecondarySortIndex() {
        return this.id;
    }
    
    @Override
    public void afterDeserialize(final EventSource session) {
        if (this.session != null || this.persister != null) {
            throw new IllegalStateException("already attached to a session.");
        }
        if (session != null) {
            this.session = session;
            this.persister = session.getFactory().getMappingMetamodel().getEntityDescriptor(this.entityName);
            this.instance = session.getPersistenceContext().getEntity(session.generateEntityKey(this.id, this.persister));
        }
    }
    
    protected EventSource eventSource() {
        return this.getSession();
    }
    
    protected FastSessionServices getFastSessionServices() {
        return this.session.getFactory().getFastSessionServices();
    }
}
