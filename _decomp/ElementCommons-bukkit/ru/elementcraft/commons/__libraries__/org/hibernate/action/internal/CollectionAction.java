// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FastSessionServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.BeforeTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.CacheException;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.SoftLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.AfterTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ComparableExecutable;

public abstract class CollectionAction implements ComparableExecutable
{
    private transient CollectionPersister persister;
    private transient EventSource session;
    private final PersistentCollection<?> collection;
    private final Object key;
    private final String collectionRole;
    private AfterTransactionCompletionProcess afterTransactionProcess;
    
    protected CollectionAction(final CollectionPersister persister, final PersistentCollection<?> collection, final Object key, final EventSource session) {
        this.persister = persister;
        this.session = session;
        this.key = key;
        this.collectionRole = persister.getRole();
        this.collection = collection;
    }
    
    protected PersistentCollection<?> getCollection() {
        return this.collection;
    }
    
    @Override
    public void afterDeserialize(final EventSource session) {
        if (this.session != null || this.persister != null) {
            throw new IllegalStateException("already attached to a session.");
        }
        if (session != null) {
            this.session = session;
            this.persister = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(this.collectionRole);
        }
    }
    
    @Override
    public final void beforeExecutions() throws CacheException {
        if (this.persister.hasCache()) {
            final CollectionDataAccess cache = this.persister.getCacheAccessStrategy();
            final Object ck = cache.generateCacheKey(this.key, this.persister, this.session.getFactory(), this.session.getTenantIdentifier());
            final SoftLock lock = cache.lockItem(this.session, ck, null);
            this.afterTransactionProcess = new CacheCleanupProcess(this.key, this.persister, lock);
        }
    }
    
    @Override
    public BeforeTransactionCompletionProcess getBeforeTransactionCompletionProcess() {
        return null;
    }
    
    @Override
    public AfterTransactionCompletionProcess getAfterTransactionCompletionProcess() {
        return this.afterTransactionProcess;
    }
    
    @Override
    public String[] getPropertySpaces() {
        return this.persister.getCollectionSpaces();
    }
    
    protected final CollectionPersister getPersister() {
        return this.persister;
    }
    
    protected final Object getKey() {
        Object finalKey = this.key;
        if (this.key instanceof DelayedPostInsertIdentifier) {
            finalKey = this.session.getPersistenceContextInternal().getEntry(this.collection.getOwner()).getId();
        }
        return finalKey;
    }
    
    @Override
    public String getPrimarySortClassifier() {
        return this.collectionRole;
    }
    
    @Override
    public Object getSecondarySortIndex() {
        return this.key;
    }
    
    protected final EventSource getSession() {
        return this.session;
    }
    
    protected final void evict() throws CacheException {
        if (this.persister.hasCache()) {
            final CollectionDataAccess cache = this.persister.getCacheAccessStrategy();
            final Object ck = cache.generateCacheKey(this.key, this.persister, this.session.getFactory(), this.session.getTenantIdentifier());
            cache.remove(this.session, ck);
        }
    }
    
    @Override
    public String toString() {
        return StringHelper.unqualify(this.getClass().getName()) + MessageHelper.infoString(this.collectionRole, this.key);
    }
    
    @Override
    public int compareTo(final ComparableExecutable o) {
        final int roleComparison = this.collectionRole.compareTo(o.getPrimarySortClassifier());
        if (roleComparison != 0) {
            return roleComparison;
        }
        return this.persister.getAttributeMapping().getKeyDescriptor().compare(this.key, o.getSecondarySortIndex());
    }
    
    protected EventSource eventSource() {
        return this.getSession();
    }
    
    protected FastSessionServices getFastSessionServices() {
        return this.session.getFactory().getFastSessionServices();
    }
    
    private static class CacheCleanupProcess implements AfterTransactionCompletionProcess
    {
        private final Object key;
        private final CollectionPersister persister;
        private final SoftLock lock;
        
        private CacheCleanupProcess(final Object key, final CollectionPersister persister, final SoftLock lock) {
            this.key = key;
            this.persister = persister;
            this.lock = lock;
        }
        
        @Override
        public void doAfterTransactionCompletion(final boolean success, final SharedSessionContractImplementor session) {
            final CollectionDataAccess cache = this.persister.getCacheAccessStrategy();
            final Object ck = cache.generateCacheKey(this.key, this.persister, session.getFactory(), session.getTenantIdentifier());
            cache.unlockItem(session, ck, this.lock);
        }
    }
}
