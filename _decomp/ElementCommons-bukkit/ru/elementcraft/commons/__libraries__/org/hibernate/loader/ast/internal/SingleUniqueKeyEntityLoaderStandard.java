// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.CallbackImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerSingularReturnImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SingleUniqueKeyEntityLoader;

public class SingleUniqueKeyEntityLoaderStandard<T> implements SingleUniqueKeyEntityLoader<T>
{
    private final EntityMappingType entityDescriptor;
    private final ModelPart uniqueKeyAttribute;
    private final String uniqueKeyAttributePath;
    private final JdbcParametersList jdbcParameters;
    private final JdbcOperationQuerySelect jdbcSelect;
    
    public SingleUniqueKeyEntityLoaderStandard(final EntityMappingType entityDescriptor, final SingularAttributeMapping uniqueKeyAttribute, final LoadQueryInfluencers loadQueryInfluencers) {
        this.entityDescriptor = entityDescriptor;
        this.uniqueKeyAttributePath = getAttributePath(uniqueKeyAttribute);
        if (uniqueKeyAttribute instanceof ToOneAttributeMapping) {
            this.uniqueKeyAttribute = ((ToOneAttributeMapping)uniqueKeyAttribute).getForeignKeyDescriptor();
        }
        else {
            this.uniqueKeyAttribute = uniqueKeyAttribute;
        }
        final SessionFactoryImplementor sessionFactory = entityDescriptor.getEntityPersister().getFactory();
        final JdbcParametersList.Builder builder = JdbcParametersList.newBuilder();
        final List<? extends ModelPart> emptyList = Collections.emptyList();
        final DomainResult<?> cachedDomainResult = null;
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = builder;
        Objects.requireNonNull(obj);
        final SelectStatement sqlAst = LoaderSelectBuilder.createSelectByUniqueKey(entityDescriptor, emptyList, uniqueKeyAttribute, cachedDomainResult, loadQueryInfluencers, none, obj::add, sessionFactory);
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcEnvironment.getSqlAstTranslatorFactory();
        this.jdbcParameters = builder.build();
        this.jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, sqlAst).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
    }
    
    private static String getAttributePath(AttributeMapping attribute) {
        ManagedMappingType declaringType = attribute.getDeclaringType();
        if (declaringType instanceof EmbeddableMappingType) {
            final StringBuilder sb = new StringBuilder();
            sb.append(attribute.getAttributeName());
            do {
                final EmbeddableValuedModelPart embeddedValueMapping = ((EmbeddableMappingType)declaringType).getEmbeddedValueMapping();
                attribute = embeddedValueMapping.asAttributeMapping();
                if (attribute == null) {
                    break;
                }
                sb.insert(0, '.');
                sb.insert(0, attribute.getAttributeName());
                declaringType = attribute.getDeclaringType();
            } while (declaringType instanceof EmbeddableMappingType);
            return sb.toString();
        }
        return attribute.getAttributeName();
    }
    
    @Override
    public EntityMappingType getLoadable() {
        return this.entityDescriptor;
    }
    
    @Override
    public T load(final Object ukValue, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(this.jdbcParameters.size());
        final int offset = jdbcParameterBindings.registerParametersForEachJdbcValue(ukValue, this.uniqueKeyAttribute, this.jdbcParameters, session);
        assert offset == this.jdbcParameters.size();
        final List<Object> list = sessionFactory.getJdbcServices().getJdbcSelectExecutor().list(this.jdbcSelect, jdbcParameterBindings, new SingleUKEntityLoaderExecutionContext(this.uniqueKeyAttributePath, ukValue, session, readOnly), RowTransformerSingularReturnImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, 1);
        switch (list.size()) {
            case 0: {
                return null;
            }
            case 1: {
                return (T)list.get(0);
            }
            default: {
                throw new HibernateException("More than one row with the given identifier was found: " + ukValue + ", for class: " + this.entityDescriptor.getEntityName());
            }
        }
    }
    
    @Override
    public Object resolveId(final Object ukValue, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder();
        final EntityMappingType entityDescriptor = this.entityDescriptor;
        final List<EntityIdentifierMapping> singletonList = Collections.singletonList(this.entityDescriptor.getIdentifierMapping());
        final ModelPart uniqueKeyAttribute = this.uniqueKeyAttribute;
        final DomainResult<?> cachedDomainResult = null;
        final LoadQueryInfluencers loadQueryInfluencers = new LoadQueryInfluencers(sessionFactory);
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        final SelectStatement sqlAst = LoaderSelectBuilder.createSelectByUniqueKey(entityDescriptor, singletonList, uniqueKeyAttribute, cachedDomainResult, loadQueryInfluencers, none, obj::add, sessionFactory);
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcEnvironment.getSqlAstTranslatorFactory();
        final JdbcParametersList jdbcParameters = jdbcParametersBuilder.build();
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(jdbcParameters.size());
        final int offset = jdbcParameterBindings.registerParametersForEachJdbcValue(ukValue, this.uniqueKeyAttribute, jdbcParameters, session);
        assert offset == jdbcParameters.size();
        final JdbcOperationQuerySelect jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, sqlAst).translate(jdbcParameterBindings, QueryOptions.NONE);
        final List<Object> list = sessionFactory.getJdbcServices().getJdbcSelectExecutor().list(jdbcSelect, jdbcParameterBindings, new NoCallbackExecutionContext(session), RowTransformerSingularReturnImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, 1);
        assert list.size() == 1;
        return list.get(0);
    }
    
    private static class SingleUKEntityLoaderExecutionContext extends BaseExecutionContext
    {
        private final String uniqueKeyAttributePath;
        private final Object uniqueKey;
        private final Callback callback;
        private final QueryOptions queryOptions;
        
        public SingleUKEntityLoaderExecutionContext(final String uniqueKeyAttributePath, final Object uniqueKey, final SharedSessionContractImplementor session, final Boolean readOnly) {
            super(session);
            this.uniqueKeyAttributePath = uniqueKeyAttributePath;
            this.uniqueKey = uniqueKey;
            this.queryOptions = ((readOnly == null) ? QueryOptions.NONE : (readOnly ? QueryOptions.READ_ONLY : QueryOptions.READ_WRITE));
            this.callback = new CallbackImpl();
        }
        
        @Override
        public QueryOptions getQueryOptions() {
            return this.queryOptions;
        }
        
        @Override
        public Callback getCallback() {
            return this.callback;
        }
        
        @Override
        public String getEntityUniqueKeyAttributePath() {
            return this.uniqueKeyAttributePath;
        }
        
        @Override
        public Object getEntityUniqueKey() {
            return this.uniqueKey;
        }
    }
}
