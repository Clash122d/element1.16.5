// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.BasicValuedFetchBuilder;

public class ImplicitFetchBuilderBasic implements ImplicitFetchBuilder, BasicValuedFetchBuilder
{
    private final NavigablePath fetchPath;
    private final BasicValuedModelPart fetchable;
    private final FetchBuilder fetchBuilder;
    
    public ImplicitFetchBuilderBasic(final NavigablePath fetchPath, final BasicValuedModelPart fetchable) {
        this.fetchPath = fetchPath;
        this.fetchable = fetchable;
        this.fetchBuilder = null;
    }
    
    public ImplicitFetchBuilderBasic(final NavigablePath fetchPath, final BasicValuedModelPart fetchable, final DomainResultCreationState creationState) {
        this.fetchPath = fetchPath;
        this.fetchable = fetchable;
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(creationState);
        final Function<String, FetchBuilder> fetchBuilderResolver = creationStateImpl.getCurrentExplicitFetchMementoResolver();
        this.fetchBuilder = fetchBuilderResolver.apply(fetchable.getFetchableName());
    }
    
    @Override
    public FetchBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public BasicFetch<?> buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        if (this.fetchBuilder != null) {
            return (BasicFetch)this.fetchBuilder.buildFetch(parent, fetchPath, jdbcResultsMetadata, legacyFetchResolver, domainResultCreationState);
        }
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final TableGroup parentTableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(parent.getNavigablePath());
        final String table = this.fetchable.getContainingTableExpression();
        String column;
        if (this.fetchable.isFormula()) {
            column = this.fetchable.getFetchableName();
        }
        else {
            column = this.fetchable.getSelectionExpression();
        }
        final Expression expression = ResultsHelper.resolveSqlExpression(creationStateImpl, jdbcResultsMetadata, parentTableGroup.resolveTableReference(fetchPath, this.fetchable, table), this.fetchable, column);
        final SqlSelection sqlSelection = creationStateImpl.resolveSqlSelection(expression, this.fetchable.getJdbcMapping().getJdbcJavaType(), parent, domainResultCreationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
        return new BasicFetch<Object>(sqlSelection.getValuesArrayPosition(), parent, fetchPath, this.fetchable, FetchTiming.IMMEDIATE, domainResultCreationState, !sqlSelection.isVirtual());
    }
    
    @Override
    public String toString() {
        return "ImplicitFetchBuilderBasic(" + this.fetchPath;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImplicitFetchBuilderBasic that = (ImplicitFetchBuilderBasic)o;
        return this.fetchPath.equals(that.fetchPath) && this.fetchable.equals(that.fetchable);
    }
    
    @Override
    public int hashCode() {
        int result = this.fetchPath.hashCode();
        result = 31 * result + this.fetchable.hashCode();
        return result;
    }
    
    @Override
    public void visitFetchBuilders(final BiConsumer<String, FetchBuilder> consumer) {
        if (this.fetchBuilder != null) {
            consumer.accept(this.fetchPath.getLocalName(), this.fetchBuilder);
        }
    }
}
