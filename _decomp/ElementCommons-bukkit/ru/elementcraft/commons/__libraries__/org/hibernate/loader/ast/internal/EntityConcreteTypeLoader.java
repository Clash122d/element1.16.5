// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.WrongClassException;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public class EntityConcreteTypeLoader
{
    private final EntityMappingType entityDescriptor;
    private final SelectStatement sqlSelect;
    private final JdbcParametersList jdbcParameters;
    
    public EntityConcreteTypeLoader(final EntityMappingType entityDescriptor, final SessionFactoryImplementor sessionFactory) {
        this.entityDescriptor = entityDescriptor;
        final EntityDiscriminatorMapping discriminatorMapping = entityDescriptor.getDiscriminatorMapping();
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder();
        final List<EntityDiscriminatorMapping> singletonList = Collections.singletonList(discriminatorMapping);
        final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
        final DomainResult<?> cachedDomainResult = null;
        final int numberOfKeysToLoad = 1;
        final LoadQueryInfluencers loadQueryInfluencers = new LoadQueryInfluencers(sessionFactory);
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        this.sqlSelect = LoaderSelectBuilder.createSelect(entityDescriptor, singletonList, identifierMapping, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, none, obj::add, sessionFactory);
        this.jdbcParameters = jdbcParametersBuilder.build();
    }
    
    public EntityMappingType getConcreteType(final Object id, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor sessionFactory = session.getSessionFactory();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory();
        final JdbcParameterBindings jdbcParamBindings = new JdbcParameterBindingsImpl(this.jdbcParameters.size());
        final int offset = jdbcParamBindings.registerParametersForEachJdbcValue(id, this.entityDescriptor.getIdentifierMapping(), this.jdbcParameters, session);
        assert offset == this.jdbcParameters.size();
        final JdbcOperationQuerySelect jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, this.sqlSelect).translate(jdbcParamBindings, QueryOptions.NONE);
        final List<Object> results = session.getFactory().getJdbcServices().getJdbcSelectExecutor().list(jdbcSelect, jdbcParamBindings, new BaseExecutionContext(session), RowTransformerStandardImpl.instance(), null, ListResultsConsumer.UniqueSemantic.NONE, 1);
        if (results.isEmpty()) {
            throw new ObjectNotFoundException(this.entityDescriptor.getEntityName(), id);
        }
        assert results.size() == 1;
        final Object result = results.get(0);
        final MappingMetamodelImplementor mappingMetamodel = sessionFactory.getRuntimeMetamodels().getMappingMetamodel();
        final EntityPersister concreteType = (result instanceof Class) ? mappingMetamodel.getEntityDescriptor((Class<?>)result) : mappingMetamodel.getEntityDescriptor((String)result);
        if (!concreteType.isTypeOrSuperType(this.entityDescriptor)) {
            throw new WrongClassException(concreteType.getEntityName(), id, this.entityDescriptor.getEntityName(), result);
        }
        return concreteType;
    }
}
