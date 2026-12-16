// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SqlArrayMultiKeyLoader;

public class CollectionBatchLoaderArrayParam extends AbstractCollectionBatchLoader implements SqlArrayMultiKeyLoader
{
    private final Class<?> keyDomainType;
    private final JdbcMapping arrayJdbcMapping;
    private final JdbcParameter jdbcParameter;
    private final SelectStatement sqlSelect;
    private final JdbcOperationQuerySelect jdbcSelectOperation;
    
    public CollectionBatchLoaderArrayParam(final int domainBatchSize, final LoadQueryInfluencers loadQueryInfluencers, final PluralAttributeMapping attributeMapping, final SessionFactoryImplementor sessionFactory) {
        super(domainBatchSize, loadQueryInfluencers, attributeMapping, sessionFactory);
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Using ARRAY batch fetching strategy for collection `%s` : %s", attributeMapping.getNavigableRole().getFullPath(), domainBatchSize);
        }
        final ForeignKeyDescriptor keyDescriptor = this.getLoadable().getKeyDescriptor();
        final JdbcMapping jdbcMapping = keyDescriptor.getSingleJdbcMapping();
        final Class<?> jdbcArrayClass = Array.newInstance(jdbcMapping.getJdbcJavaType().getJavaTypeClass(), 0).getClass();
        this.keyDomainType = this.getKeyType(keyDescriptor.getKeyPart());
        final BasicType<?> arrayBasicType = this.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(jdbcArrayClass);
        this.arrayJdbcMapping = MultiKeyLoadHelper.resolveArrayJdbcMapping(arrayBasicType, jdbcMapping, jdbcArrayClass, this.getSessionFactory());
        this.jdbcParameter = new JdbcParameterImpl(this.arrayJdbcMapping);
        this.sqlSelect = LoaderSelectBuilder.createSelectBySingleArrayParameter(this.getLoadable(), keyDescriptor.getKeyPart(), this.getInfluencers(), LockOptions.NONE, this.jdbcParameter, this.getSessionFactory());
        final QuerySpec querySpec = this.sqlSelect.getQueryPart().getFirstQuerySpec();
        final TableGroup tableGroup2;
        final TableGroup tableGroup = tableGroup2 = querySpec.getFromClause().getRoots().get(0);
        final QuerySpec obj = querySpec;
        Objects.requireNonNull(obj);
        attributeMapping.applySoftDeleteRestrictions(tableGroup2, obj::applyPredicate);
        this.jdbcSelectOperation = this.getSessionFactory().getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(this.getSessionFactory(), this.sqlSelect).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
    }
    
    @Override
    public PersistentCollection<?> load(final Object keyBeingLoaded, final SharedSessionContractImplementor session) {
        final ForeignKeyDescriptor keyDescriptor = this.getLoadable().getKeyDescriptor();
        if (!keyDescriptor.isEmbedded()) {
            return super.load(keyBeingLoaded, session);
        }
        assert keyDescriptor.getJdbcTypeCount() == 1;
        return this.loadEmbeddable(keyBeingLoaded, session, keyDescriptor);
    }
    
    private PersistentCollection<?> loadEmbeddable(final Object keyBeingLoaded, final SharedSessionContractImplementor session, final ForeignKeyDescriptor keyDescriptor) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Batch fetching collection: %s.%s", this.getLoadable().getNavigableRole().getFullPath(), keyBeingLoaded);
        }
        final int length = this.getDomainBatchSize();
        final Object[] keysToInitialize = (Object[])Array.newInstance(this.jdbcParameter.getExpressionType().getSingleJdbcMapping().getJdbcJavaType().getJavaTypeClass().getComponentType(), length);
        final Object[] embeddedKeys = (Object[])Array.newInstance(this.keyDomainType, length);
        session.getPersistenceContextInternal().getBatchFetchQueue().collectBatchLoadableCollectionKeys(length, (index, key) -> keyDescriptor.forEachJdbcValue(key, (i, value, jdbcMapping) -> {
            keysToInitialize[index] = value;
            embeddedKeys[index] = key;
        }, session), keyBeingLoaded, this.getLoadable());
        final Object[] keys = MultiKeyLoadHelper.trimIdBatch(length, keysToInitialize);
        if (MultiKeyLoadHelper.hasSingleId(keys)) {
            return this.singleKeyLoader.load(keyBeingLoaded, session);
        }
        this.initializeKeys(keyBeingLoaded, keys, session);
        for (final Object initializedKey : embeddedKeys) {
            if (initializedKey != null) {
                this.finishInitializingKey(initializedKey, session);
            }
        }
        final CollectionKey collectionKey = new CollectionKey(this.getLoadable().getCollectionDescriptor(), keyBeingLoaded);
        return session.getPersistenceContext().getCollection(collectionKey);
    }
    
    @Override
    void initializeKeys(final Object key, final Object[] keysToInitialize, final SharedSessionContractImplementor session) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Collection keys to batch-fetch initialize (`%s#%s`) %s", this.getLoadable().getNavigableRole().getFullPath(), key, keysToInitialize);
        }
        assert this.jdbcSelectOperation != null;
        assert this.jdbcParameter != null;
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(1);
        jdbcParameterBindings.addBinding(this.jdbcParameter, new JdbcParameterBindingImpl(this.arrayJdbcMapping, keysToInitialize));
        final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler = SubselectFetch.createRegistrationHandler(session.getPersistenceContext().getBatchFetchQueue(), this.sqlSelect, JdbcParametersList.singleton(this.jdbcParameter), jdbcParameterBindings);
        session.getJdbcServices().getJdbcSelectExecutor().list(this.jdbcSelectOperation, jdbcParameterBindings, new ExecutionContextWithSubselectFetchHandler(session, subSelectFetchableKeysHandler), RowTransformerStandardImpl.instance(), ListResultsConsumer.UniqueSemantic.FILTER);
    }
    
    @Override
    void finishInitializingKeys(final Object[] keys, final SharedSessionContractImplementor session) {
        for (final Object initializedKey : keys) {
            this.finishInitializingKey(initializedKey, session);
        }
    }
    
    @Override
    Object[] resolveKeysToInitialize(final Object keyBeingLoaded, final SharedSessionContractImplementor session) {
        final ForeignKeyDescriptor keyDescriptor = this.getLoadable().getKeyDescriptor();
        if (!keyDescriptor.isEmbedded()) {
            return super.resolveKeysToInitialize(keyBeingLoaded, session);
        }
        assert keyDescriptor.getJdbcTypeCount() == 1;
        final int length = this.getDomainBatchSize();
        final Object[] keysToInitialize = (Object[])Array.newInstance(keyDescriptor.getSingleJdbcMapping().getJdbcJavaType().getJavaTypeClass(), length);
        session.getPersistenceContextInternal().getBatchFetchQueue().collectBatchLoadableCollectionKeys(length, (index, key) -> keyDescriptor.forEachJdbcValue(key, (i, value, jdbcMapping) -> keysToInitialize[index] = value, session), keyBeingLoaded, this.getLoadable());
        return MultiKeyLoadHelper.trimIdBatch(length, keysToInitialize);
    }
}
