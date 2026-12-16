// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.LegacyFetchResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.JdbcValuesMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValueBasicResultBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;

public class GeneratedValuesMappingProducer implements JdbcValuesMappingProducer
{
    private final List<GeneratedValueBasicResultBuilder> resultBuilders;
    
    public GeneratedValuesMappingProducer() {
        this.resultBuilders = new ArrayList<GeneratedValueBasicResultBuilder>();
    }
    
    @Override
    public JdbcValuesMapping resolve(final JdbcValuesMetadata jdbcResultsMetadata, final LoadQueryInfluencers loadQueryInfluencers, final SessionFactoryImplementor sessionFactory) {
        final int numberOfResults = this.resultBuilders.size();
        final int rowSize = jdbcResultsMetadata.getColumnCount();
        final List<SqlSelection> sqlSelections = new ArrayList<SqlSelection>(rowSize);
        final List<DomainResult<?>> domainResults = new ArrayList<DomainResult<?>>(numberOfResults);
        final String stateIdentifier = null;
        final Map<String, Map<String, DynamicFetchBuilderLegacy>> legacyFetchBuilders = null;
        final List<SqlSelection> obj = sqlSelections;
        Objects.requireNonNull((ArrayList)obj);
        final DomainResultCreationStateImpl creationState = new DomainResultCreationStateImpl(stateIdentifier, jdbcResultsMetadata, legacyFetchBuilders, (Consumer<SqlSelection>)obj::add, loadQueryInfluencers, sessionFactory);
        for (int i = 0; i < numberOfResults; ++i) {
            final ResultBuilder resultBuilder2;
            final ResultBuilder resultBuilder = resultBuilder2 = this.resultBuilders.get(i);
            final int size = domainResults.size();
            final LegacyFetchResolver legacyFetchResolver = creationState.getLegacyFetchResolver();
            Objects.requireNonNull(legacyFetchResolver);
            final DomainResult<?> domainResult = resultBuilder2.buildResult(jdbcResultsMetadata, size, legacyFetchResolver::resolve, creationState);
            if (domainResult.containsAnyNonScalarResults()) {
                creationState.disallowPositionalSelections();
            }
            domainResults.add(domainResult);
        }
        return new JdbcValuesMappingImpl(sqlSelections, domainResults, rowSize, creationState.getRegisteredLockModes());
    }
    
    public void addResultBuilder(final GeneratedValueBasicResultBuilder resultBuilder) {
        this.resultBuilders.add(resultBuilder);
    }
    
    public List<GeneratedValueBasicResultBuilder> getResultBuilders() {
        return this.resultBuilders;
    }
    
    @Override
    public void addAffectedTableNames(final Set<String> affectedTableNames, final SessionFactoryImplementor sessionFactory) {
    }
}
