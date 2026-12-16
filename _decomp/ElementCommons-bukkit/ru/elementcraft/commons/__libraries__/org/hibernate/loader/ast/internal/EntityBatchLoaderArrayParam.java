// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.BatchFetchQueueHelper;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SqlArrayMultiKeyLoader;

public class EntityBatchLoaderArrayParam<T> extends AbstractEntityBatchLoader<T> implements SqlArrayMultiKeyLoader
{
    private final int domainBatchSize;
    private final LoadQueryInfluencers loadQueryInfluencers;
    private final BasicEntityIdentifierMapping identifierMapping;
    private final JdbcMapping arrayJdbcMapping;
    private final JdbcParameter jdbcParameter;
    private final SelectStatement sqlAst;
    private final JdbcOperationQuerySelect jdbcSelectOperation;
    
    public EntityBatchLoaderArrayParam(final int domainBatchSize, final EntityMappingType entityDescriptor, final LoadQueryInfluencers loadQueryInfluencers) {
        super(entityDescriptor, loadQueryInfluencers);
        this.loadQueryInfluencers = loadQueryInfluencers;
        this.domainBatchSize = domainBatchSize;
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Batch fetching enabled for `%s` (entity) using ARRAY strategy : %s", entityDescriptor.getEntityName(), domainBatchSize);
        }
        this.identifierMapping = (BasicEntityIdentifierMapping)this.getLoadable().getIdentifierMapping();
        final Class<?> arrayClass = Array.newInstance(this.identifierMapping.getJavaType().getJavaTypeClass(), 0).getClass();
        this.arrayJdbcMapping = MultiKeyLoadHelper.resolveArrayJdbcMapping(this.sessionFactory.getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(arrayClass), this.identifierMapping.getJdbcMapping(), arrayClass, this.sessionFactory);
        this.jdbcParameter = new JdbcParameterImpl(this.arrayJdbcMapping);
        this.sqlAst = LoaderSelectBuilder.createSelectBySingleArrayParameter(this.getLoadable(), this.identifierMapping, loadQueryInfluencers, LockOptions.NONE, this.jdbcParameter, this.sessionFactory);
        this.jdbcSelectOperation = this.sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(this.sessionFactory, this.sqlAst).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
    }
    
    @Override
    public int getDomainBatchSize() {
        return this.domainBatchSize;
    }
    
    @Override
    protected Object[] resolveIdsToInitialize(final Object pkValue, final SharedSessionContractImplementor session) {
        final Class<?> idType = this.identifierMapping.getJavaType().getJavaTypeClass();
        final Object[] idsToLoad = (Object[])Array.newInstance(idType, this.domainBatchSize);
        session.getPersistenceContextInternal().getBatchFetchQueue().collectBatchLoadableEntityIds(this.domainBatchSize, (index, value) -> idsToLoad[index] = value, pkValue, this.getLoadable());
        return MultiKeyLoadHelper.trimIdBatch(this.domainBatchSize, idsToLoad);
    }
    
    @Override
    protected void initializeEntities(final Object[] idsToInitialize, final Object id, final Object entityInstance, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Ids to batch-fetch initialize (`%s#%s`) %s", this.getLoadable().getEntityName(), id, Arrays.toString(idsToInitialize));
        }
        for (final Object initializedId : idsToInitialize) {
            if (initializedId != null) {
                BatchFetchQueueHelper.removeBatchLoadableEntityKey(initializedId, this.getLoadable(), session);
            }
        }
        LoaderHelper.loadByArrayParameter(idsToInitialize, this.sqlAst, this.jdbcSelectOperation, this.jdbcParameter, this.arrayJdbcMapping, id, entityInstance, this.getLoadable().getRootEntityDescriptor(), lockOptions, readOnly, session);
    }
    
    @Override
    public T load(final Object pkValue, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        return this.load(pkValue, null, lockOptions, readOnly, session);
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "EntityBatchLoaderArrayParam(%s [%s])", this.getLoadable().getEntityName(), this.domainBatchSize);
    }
}
