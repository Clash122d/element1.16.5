// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCommitDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostDeleteEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostDeleteEventListener;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreDeleteEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.SoftLock;

public class EntityDeleteAction extends EntityAction
{
    private final Object version;
    private final boolean isCascadeDeleteEnabled;
    private final Object[] state;
    private SoftLock lock;
    private Object naturalIdValues;
    
    public EntityDeleteAction(final Object id, final Object[] state, final Object version, final Object instance, final EntityPersister persister, final boolean isCascadeDeleteEnabled, final EventSource session) {
        super(session, id, instance, persister);
        this.version = version;
        this.isCascadeDeleteEnabled = isCascadeDeleteEnabled;
        this.state = state;
        final NaturalIdMapping naturalIdMapping = persister.getNaturalIdMapping();
        if (naturalIdMapping != null) {
            this.naturalIdValues = session.getPersistenceContextInternal().getNaturalIdResolutions().removeLocalResolution(this.getId(), naturalIdMapping.extractNaturalIdFromEntityState(state), this.getPersister());
        }
    }
    
    public EntityDeleteAction(final Object id, final EntityPersister persister, final EventSource session) {
        super(session, id, null, persister);
        this.version = null;
        this.isCascadeDeleteEnabled = false;
        this.state = null;
    }
    
    public Object getVersion() {
        return this.version;
    }
    
    public boolean isCascadeDeleteEnabled() {
        return this.isCascadeDeleteEnabled;
    }
    
    public Object[] getState() {
        return this.state;
    }
    
    protected Object getNaturalIdValues() {
        return this.naturalIdValues;
    }
    
    protected SoftLock getLock() {
        return this.lock;
    }
    
    protected void setLock(final SoftLock lock) {
        this.lock = lock;
    }
    
    private boolean isInstanceLoaded() {
        return this.getInstance() != null;
    }
    
    @Override
    public void execute() throws HibernateException {
        final Object id = this.getId();
        final Object version = this.getCurrentVersion();
        final EntityPersister persister = this.getPersister();
        final SharedSessionContractImplementor session = this.getSession();
        final Object instance = this.getInstance();
        final boolean veto = this.isInstanceLoaded() && this.preDelete();
        final Object ck = this.lockCacheItem();
        if (!this.isCascadeDeleteEnabled && !veto) {
            persister.getDeleteCoordinator().delete(instance, id, version, session);
        }
        if (this.isInstanceLoaded()) {
            this.postDeleteLoaded(id, persister, session, instance, ck);
        }
        else {
            this.postDeleteUnloaded(id, persister, session, ck);
        }
        final StatisticsImplementor statistics = this.getSession().getFactory().getStatistics();
        if (statistics.isStatisticsEnabled() && !veto) {
            statistics.deleteEntity(this.getPersister().getEntityName());
        }
    }
    
    protected Object getCurrentVersion() {
        return (this.getPersister().isVersionPropertyGenerated() && this.isInstanceLoaded()) ? this.getPersister().getVersion(this.getInstance()) : this.version;
    }
    
    protected void postDeleteLoaded(final Object id, final EntityPersister persister, final SharedSessionContractImplementor session, final Object instance, final Object ck) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityEntry entry = persistenceContext.removeEntry(instance);
        if (entry == null) {
            throw new AssertionFailure("possible non-threadsafe access to session");
        }
        entry.postDelete();
        final EntityKey key = entry.getEntityKey();
        persistenceContext.removeEntityHolder(key);
        this.removeCacheItem(ck);
        persistenceContext.getNaturalIdResolutions().removeSharedResolution(id, this.naturalIdValues, persister, true);
        this.postDelete();
    }
    
    protected void postDeleteUnloaded(final Object id, final EntityPersister persister, final SharedSessionContractImplementor session, final Object ck) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityKey key = session.generateEntityKey(id, persister);
        if (!persistenceContext.containsDeletedUnloadedEntityKey(key)) {
            throw new AssertionFailure("deleted proxy should be for an unloaded entity: " + key);
        }
        persistenceContext.removeProxy(key);
        this.removeCacheItem(ck);
    }
    
    protected boolean preDelete() {
        final EventListenerGroup<PreDeleteEventListener> listenerGroup = this.getFastSessionServices().eventListenerGroup_PRE_DELETE;
        if (listenerGroup.isEmpty()) {
            return false;
        }
        final PreDeleteEvent event = new PreDeleteEvent(this.getInstance(), this.getId(), this.state, this.getPersister(), this.eventSource());
        boolean veto = false;
        for (final PreDeleteEventListener listener : listenerGroup.listeners()) {
            veto |= listener.onPreDelete(event);
        }
        return veto;
    }
    
    protected void postDelete() {
        this.getFastSessionServices().eventListenerGroup_POST_DELETE.fireLazyEventOnEachListener(this::newPostDeleteEvent, PostDeleteEventListener::onPostDelete);
    }
    
    PostDeleteEvent newPostDeleteEvent() {
        return new PostDeleteEvent(this.getInstance(), this.getId(), this.state, this.getPersister(), this.eventSource());
    }
    
    protected void postCommitDelete(final boolean success) {
        final EventListenerGroup<PostDeleteEventListener> eventListeners = this.getFastSessionServices().eventListenerGroup_POST_COMMIT_DELETE;
        if (success) {
            eventListeners.fireLazyEventOnEachListener(this::newPostDeleteEvent, PostDeleteEventListener::onPostDelete);
        }
        else {
            eventListeners.fireLazyEventOnEachListener(this::newPostDeleteEvent, EntityDeleteAction::postCommitDeleteOnUnsuccessful);
        }
    }
    
    private static void postCommitDeleteOnUnsuccessful(final PostDeleteEventListener listener, final PostDeleteEvent event) {
        if (listener instanceof PostCommitDeleteEventListener) {
            ((PostCommitDeleteEventListener)listener).onPostDeleteCommitFailed(event);
        }
        else {
            listener.onPostDelete(event);
        }
    }
    
    @Override
    public void doAfterTransactionCompletion(final boolean success, final SharedSessionContractImplementor session) throws HibernateException {
        this.unlockCacheItem();
        this.postCommitDelete(success);
    }
    
    @Override
    protected boolean hasPostCommitEventListeners() {
        for (final PostDeleteEventListener listener : this.getFastSessionServices().eventListenerGroup_POST_COMMIT_DELETE.listeners()) {
            if (listener.requiresPostCommitHandling(this.getPersister())) {
                return true;
            }
        }
        return false;
    }
    
    protected Object lockCacheItem() {
        final EntityPersister persister = this.getPersister();
        if (persister.canWriteToCache()) {
            final EntityDataAccess cache = persister.getCacheAccessStrategy();
            final SharedSessionContractImplementor session = this.getSession();
            final Object ck = cache.generateCacheKey(this.getId(), persister, session.getFactory(), session.getTenantIdentifier());
            this.lock = cache.lockItem(session, ck, this.getCurrentVersion());
            return ck;
        }
        return null;
    }
    
    protected void unlockCacheItem() {
        final EntityPersister persister = this.getPersister();
        if (persister.canWriteToCache()) {
            final EntityDataAccess cache = persister.getCacheAccessStrategy();
            final SharedSessionContractImplementor session = this.getSession();
            final Object ck = cache.generateCacheKey(this.getId(), persister, session.getFactory(), session.getTenantIdentifier());
            cache.unlockItem(session, ck, this.lock);
        }
    }
    
    protected void removeCacheItem(final Object ck) {
        final EntityPersister persister = this.getPersister();
        if (persister.canWriteToCache()) {
            persister.getCacheAccessStrategy().remove(this.getSession(), ck);
        }
    }
}
