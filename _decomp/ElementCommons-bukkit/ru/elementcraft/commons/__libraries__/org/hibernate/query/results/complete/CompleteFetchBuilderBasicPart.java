// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMappingSqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.PositionalSelectionsNotAllowedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.MissingSqlSelectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.BasicValuedFetchBuilder;

public class CompleteFetchBuilderBasicPart implements CompleteFetchBuilder, BasicValuedFetchBuilder, ModelPartReferenceBasic
{
    private final NavigablePath navigablePath;
    private final BasicValuedModelPart referencedModelPart;
    private final String selectionAlias;
    
    public CompleteFetchBuilderBasicPart(final NavigablePath navigablePath, final BasicValuedModelPart referencedModelPart, final String selectionAlias) {
        this.navigablePath = navigablePath;
        this.referencedModelPart = referencedModelPart;
        this.selectionAlias = selectionAlias;
    }
    
    @Override
    public FetchBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public BasicValuedModelPart getReferencedPart() {
        return this.referencedModelPart;
    }
    
    @Override
    public List<String> getColumnAliases() {
        return Collections.singletonList(this.selectionAlias);
    }
    
    @Override
    public BasicFetch<?> buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final String mappedTable = this.referencedModelPart.getContainingTableExpression();
        final TableGroup tableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(parent.getNavigablePath());
        final TableReference tableReference = tableGroup.resolveTableReference(this.navigablePath, this.referencedModelPart, mappedTable);
        int jdbcPosition;
        String selectedAlias;
        if (this.selectionAlias != null) {
            try {
                jdbcPosition = jdbcResultsMetadata.resolveColumnPosition(this.selectionAlias);
            }
            catch (final Exception e) {
                throw new MissingSqlSelectionException("ResultSet mapping specified selected-alias `" + this.selectionAlias + "` which was not part of the ResultSet", (Throwable)e);
            }
            selectedAlias = this.selectionAlias;
        }
        else {
            if (!creationStateImpl.arePositionalSelectionsAllowed()) {
                throw new PositionalSelectionsNotAllowedException("Positional SQL selection resolution not allowed");
            }
            jdbcPosition = creationStateImpl.getNumberOfProcessedSelections() + 1;
            selectedAlias = jdbcResultsMetadata.resolveColumnName(jdbcPosition);
        }
        final int valuesArrayPosition = ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcPosition);
        JdbcMapping jdbcMapping;
        if (this.referencedModelPart instanceof DiscriminatorMapping) {
            jdbcMapping = ((DiscriminatorMapping)this.referencedModelPart).getUnderlyingJdbcMapping();
        }
        else {
            jdbcMapping = this.referencedModelPart.getJdbcMapping();
        }
        creationStateImpl.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableReference, this.referencedModelPart.getSelectablePath(), jdbcMapping), processingState -> new ResultSetMappingSqlSelection(valuesArrayPosition, this.referencedModelPart));
        return (BasicFetch)parent.generateFetchableFetch(this.referencedModelPart, fetchPath, FetchTiming.IMMEDIATE, true, selectedAlias, domainResultCreationState);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompleteFetchBuilderBasicPart that = (CompleteFetchBuilderBasicPart)o;
        return this.navigablePath.equals(that.navigablePath) && this.referencedModelPart.equals(that.referencedModelPart) && Objects.equals(this.selectionAlias, that.selectionAlias);
    }
    
    @Override
    public int hashCode() {
        int result = this.navigablePath.hashCode();
        result = 31 * result + this.referencedModelPart.hashCode();
        result = 31 * result + ((this.selectionAlias != null) ? this.selectionAlias.hashCode() : 0);
        return result;
    }
}
