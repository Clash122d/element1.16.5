// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public class MultiNaturalIdLoadingBatcher
{
    private final EntityMappingType entityDescriptor;
    private final SelectStatement sqlSelect;
    private final JdbcParametersList jdbcParameters;
    private final KeyValueResolver keyValueResolver;
    private final JdbcOperationQuerySelect jdbcSelect;
    
    public MultiNaturalIdLoadingBatcher(final EntityMappingType entityDescriptor, final ModelPart restrictedPart, final int batchSize, final KeyValueResolver keyValueResolver, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final SessionFactoryImplementor sessionFactory) {
        this.entityDescriptor = entityDescriptor;
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder();
        final List<? extends ModelPart> partsToSelect = null;
        final DomainResult<?> cachedDomainResult = null;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        this.sqlSelect = LoaderSelectBuilder.createSelect(entityDescriptor, partsToSelect, restrictedPart, cachedDomainResult, batchSize, loadQueryInfluencers, lockOptions, obj::add, sessionFactory);
        this.jdbcParameters = jdbcParametersBuilder.build();
        this.keyValueResolver = keyValueResolver;
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory();
        this.jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, this.sqlSelect).translate(null, QueryOptions.NONE);
    }
    
    public <E> List<E> multiLoad(final Object[] naturalIdValues, final MultiNaturalIdLoadOptions options, final SharedSessionContractImplementor session) {
        final ArrayList<E> multiLoadResults = CollectionHelper.arrayList(naturalIdValues.length);
        final JdbcParameterBindingsImpl jdbcParamBindings = new JdbcParameterBindingsImpl(this.jdbcParameters.size());
        int offset = 0;
        int size = 0;
        for (int i = 0; i < naturalIdValues.length; ++i) {
            final Object bindValue = this.keyValueResolver.resolveKeyToLoad(naturalIdValues[i], session);
            if (bindValue != null) {
                offset += jdbcParamBindings.registerParametersForEachJdbcValue(bindValue, offset, this.entityDescriptor.getNaturalIdMapping(), this.jdbcParameters, session);
                ++size;
            }
            if (offset == this.jdbcParameters.size()) {
                final List<E> batchResults = this.performLoad(jdbcParamBindings, session, size);
                multiLoadResults.addAll((Collection<? extends E>)batchResults);
                jdbcParamBindings.clear();
                offset = 0;
                size = 0;
            }
        }
        if (offset != 0) {
            while (offset != this.jdbcParameters.size()) {
                offset += jdbcParamBindings.registerParametersForEachJdbcValue(null, offset, this.entityDescriptor.getNaturalIdMapping(), this.jdbcParameters, session);
                ++size;
            }
            final List<E> batchResults2 = this.performLoad(jdbcParamBindings, session, size);
            multiLoadResults.addAll((Collection<? extends E>)batchResults2);
        }
        return multiLoadResults;
    }
    
    private <E> List<E> performLoad(final JdbcParameterBindings jdbcParamBindings, final SharedSessionContractImplementor session, final int size) {
        SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler;
        if (session.getLoadQueryInfluencers().hasSubselectLoadableCollections(this.entityDescriptor.getEntityPersister())) {
            subSelectFetchableKeysHandler = SubselectFetch.createRegistrationHandler(session.getPersistenceContext().getBatchFetchQueue(), this.sqlSelect, this.jdbcParameters, jdbcParamBindings);
        }
        else {
            subSelectFetchableKeysHandler = null;
        }
        return session.getJdbcServices().getJdbcSelectExecutor().list(this.jdbcSelect, jdbcParamBindings, new ExecutionContextWithSubselectFetchHandler(session, subSelectFetchableKeysHandler), RowTransformerStandardImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, size);
    }
    
    @FunctionalInterface
    interface KeyValueResolver
    {
        Object resolveKeyToLoad(final Object p0, final SharedSessionContractImplementor p1);
    }
}
