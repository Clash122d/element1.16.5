// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.IdClassEmbeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CollectionBatchLoader;

public abstract class AbstractCollectionBatchLoader implements CollectionBatchLoader
{
    private final int domainBatchSize;
    private final PluralAttributeMapping attributeMapping;
    private final LoadQueryInfluencers influencers;
    private final SessionFactoryImplementor sessionFactory;
    private final int keyJdbcCount;
    final CollectionLoaderSingleKey singleKeyLoader;
    
    public AbstractCollectionBatchLoader(final int domainBatchSize, final LoadQueryInfluencers influencers, final PluralAttributeMapping attributeMapping, final SessionFactoryImplementor sessionFactory) {
        this.domainBatchSize = domainBatchSize;
        this.attributeMapping = attributeMapping;
        this.keyJdbcCount = attributeMapping.getJdbcTypeCount();
        this.sessionFactory = sessionFactory;
        this.influencers = influencers;
        this.singleKeyLoader = new CollectionLoaderSingleKey(this.getLoadable(), this.getInfluencers(), this.getSessionFactory());
    }
    
    @Override
    public int getDomainBatchSize() {
        return this.domainBatchSize;
    }
    
    @Override
    public PluralAttributeMapping getLoadable() {
        return this.attributeMapping;
    }
    
    public LoadQueryInfluencers getInfluencers() {
        return this.influencers;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    public int getKeyJdbcCount() {
        return this.keyJdbcCount;
    }
    
    abstract void initializeKeys(final Object p0, final Object[] p1, final SharedSessionContractImplementor p2);
    
    @Override
    public PersistentCollection<?> load(final Object key, final SharedSessionContractImplementor session) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Batch fetching collection: %s.%s", this.getLoadable().getNavigableRole().getFullPath(), key);
        }
        final Object[] keys = this.resolveKeysToInitialize(key, session);
        if (MultiKeyLoadHelper.hasSingleId(keys)) {
            return this.singleKeyLoader.load(key, session);
        }
        this.initializeKeys(key, keys, session);
        this.finishInitializingKeys(keys, session);
        final CollectionKey collectionKey = new CollectionKey(this.getLoadable().getCollectionDescriptor(), key);
        return session.getPersistenceContext().getCollection(collectionKey);
    }
    
    abstract void finishInitializingKeys(final Object[] p0, final SharedSessionContractImplementor p1);
    
    protected void finishInitializingKey(final Object key, final SharedSessionContractImplementor session) {
        if (key == null) {
            return;
        }
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Finishing initializing batch-fetched collection: %s.%s", this.attributeMapping.getNavigableRole().getFullPath(), key);
        }
        final PersistenceContext persistenceContext = session.getPersistenceContext();
        final CollectionKey collectionKey = new CollectionKey(this.getLoadable().getCollectionDescriptor(), key);
        final PersistentCollection<?> collection = persistenceContext.getCollection(collectionKey);
        if (!collection.wasInitialized()) {
            final CollectionEntry entry = persistenceContext.getCollectionEntry(collection);
            collection.initializeEmptyCollection(entry.getLoadedPersister());
            ResultsHelper.finalizeCollectionLoading(persistenceContext, entry.getLoadedPersister(), collection, key, true);
        }
    }
    
    Object[] resolveKeysToInitialize(final Object keyBeingLoaded, final SharedSessionContractImplementor session) {
        final int length = this.getDomainBatchSize();
        final Object[] keysToInitialize = (Object[])Array.newInstance(this.getKeyType(this.getLoadable().getKeyDescriptor().getKeyPart()), length);
        session.getPersistenceContextInternal().getBatchFetchQueue().collectBatchLoadableCollectionKeys(length, (index, key) -> keysToInitialize[index] = key, keyBeingLoaded, this.getLoadable());
        return MultiKeyLoadHelper.trimIdBatch(length, keysToInitialize);
    }
    
    protected Class<?> getKeyType(final ValuedModelPart keyPart) {
        if (keyPart instanceof NonAggregatedIdentifierMapping) {
            final IdClassEmbeddable idClassEmbeddable = ((NonAggregatedIdentifierMapping)keyPart).getIdClassEmbeddable();
            if (idClassEmbeddable != null) {
                return idClassEmbeddable.getMappedJavaType().getJavaTypeClass();
            }
        }
        return keyPart.getJavaType().getJavaTypeClass();
    }
}
