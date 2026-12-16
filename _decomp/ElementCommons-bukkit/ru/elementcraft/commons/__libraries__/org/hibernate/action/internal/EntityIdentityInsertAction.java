// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCommitInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEvent;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;

public class EntityIdentityInsertAction extends AbstractEntityInsertAction
{
    private final boolean isDelayed;
    private final EntityKey delayedEntityKey;
    private EntityKey entityKey;
    private Object generatedId;
    private Object rowId;
    
    public EntityIdentityInsertAction(final Object[] state, final Object instance, final EntityPersister persister, final boolean isVersionIncrementDisabled, final EventSource session, final boolean isDelayed) {
        super(isDelayed ? generateDelayedPostInsertIdentifier() : null, state, instance, isVersionIncrementDisabled, persister, session);
        this.isDelayed = isDelayed;
        this.delayedEntityKey = (isDelayed ? this.generateDelayedEntityKey() : null);
    }
    
    @Override
    public void execute() throws HibernateException {
        this.nullifyTransientReferencesIfNotAlready();
        final EntityPersister persister = this.getPersister();
        final SharedSessionContractImplementor session = this.getSession();
        final Object instance = this.getInstance();
        this.setVeto(this.preInsert());
        if (!this.isVeto()) {
            final GeneratedValues generatedValues = persister.getInsertCoordinator().insert(instance, this.getState(), session);
            this.generatedId = NullnessUtil.castNonNull(generatedValues).getGeneratedValue(persister.getIdentifierMapping());
            final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
            if (persister.getRowIdMapping() != null) {
                this.rowId = generatedValues.getGeneratedValue(persister.getRowIdMapping());
                if (this.rowId != null && this.isDelayed) {
                    persistenceContext.replaceEntityEntryRowId(this.getInstance(), this.rowId);
                }
            }
            if (persister.hasInsertGeneratedProperties()) {
                persister.processInsertGeneratedProperties(this.generatedId, instance, this.getState(), generatedValues, session);
            }
            persister.setIdentifier(instance, this.generatedId, session);
            persistenceContext.registerInsertedKey(this.getPersister(), this.generatedId);
            persistenceContext.checkUniqueness(this.entityKey = session.generateEntityKey(this.generatedId, persister), this.getInstance());
        }
        this.postInsert();
        final StatisticsImplementor statistics = session.getFactory().getStatistics();
        if (statistics.isStatisticsEnabled() && !this.isVeto()) {
            statistics.insertEntity(this.getPersister().getEntityName());
        }
        this.markExecuted();
    }
    
    public boolean needsAfterTransactionCompletion() {
        return this.hasPostCommitEventListeners();
    }
    
    @Override
    protected boolean hasPostCommitEventListeners() {
        final EventListenerGroup<PostInsertEventListener> group = this.getFastSessionServices().eventListenerGroup_POST_COMMIT_INSERT;
        for (final PostInsertEventListener listener : group.listeners()) {
            if (listener.requiresPostCommitHandling(this.getPersister())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void doAfterTransactionCompletion(final boolean success, final SharedSessionContractImplementor session) {
        this.postCommitInsert(success);
    }
    
    protected void postInsert() {
        if (this.isDelayed) {
            this.eventSource().getPersistenceContextInternal().replaceDelayedEntityIdentityInsertKeys(this.delayedEntityKey, this.generatedId);
        }
        this.getFastSessionServices().eventListenerGroup_POST_INSERT.fireLazyEventOnEachListener(this::newPostInsertEvent, PostInsertEventListener::onPostInsert);
    }
    
    PostInsertEvent newPostInsertEvent() {
        return new PostInsertEvent(this.getInstance(), this.generatedId, this.getState(), this.getPersister(), this.eventSource());
    }
    
    protected void postCommitInsert(final boolean success) {
        this.getFastSessionServices().eventListenerGroup_POST_COMMIT_INSERT.fireLazyEventOnEachListener(this::newPostInsertEvent, success ? PostInsertEventListener::onPostInsert : this::postCommitInsertOnFailure);
    }
    
    private void postCommitInsertOnFailure(final PostInsertEventListener listener, final PostInsertEvent event) {
        if (listener instanceof PostCommitInsertEventListener) {
            ((PostCommitInsertEventListener)listener).onPostInsertCommitFailed(event);
        }
        else {
            listener.onPostInsert(event);
        }
    }
    
    protected boolean preInsert() {
        final EventListenerGroup<PreInsertEventListener> listenerGroup = this.getFastSessionServices().eventListenerGroup_PRE_INSERT;
        if (listenerGroup.isEmpty()) {
            return false;
        }
        final PreInsertEvent event = new PreInsertEvent(this.getInstance(), null, this.getState(), this.getPersister(), this.eventSource());
        boolean veto = false;
        for (final PreInsertEventListener listener : listenerGroup.listeners()) {
            veto |= listener.onPreInsert(event);
        }
        return veto;
    }
    
    public final Object getGeneratedId() {
        return this.generatedId;
    }
    
    protected void setGeneratedId(final Object generatedId) {
        this.generatedId = generatedId;
    }
    
    @Override
    public boolean isEarlyInsert() {
        return !this.isDelayed;
    }
    
    @Override
    protected EntityKey getEntityKey() {
        return (this.entityKey != null) ? this.entityKey : this.delayedEntityKey;
    }
    
    public Object getRowId() {
        return this.rowId;
    }
    
    protected void setEntityKey(final EntityKey entityKey) {
        this.entityKey = entityKey;
    }
    
    private static DelayedPostInsertIdentifier generateDelayedPostInsertIdentifier() {
        return new DelayedPostInsertIdentifier();
    }
    
    protected EntityKey generateDelayedEntityKey() {
        if (this.isDelayed) {
            return this.getSession().generateEntityKey(this.getDelayedId(), this.getPersister());
        }
        throw new AssertionFailure("cannot request delayed entity-key for early-insert post-insert-id generation");
    }
}
