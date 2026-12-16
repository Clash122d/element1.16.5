// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class CompleteResultBuilderBasicModelPart implements CompleteResultBuilderBasicValued, ModelPartReferenceBasic
{
    private final NavigablePath navigablePath;
    private final BasicValuedModelPart modelPart;
    private final String columnAlias;
    
    public CompleteResultBuilderBasicModelPart(final NavigablePath navigablePath, final BasicValuedModelPart modelPart, final String columnAlias) {
        this.navigablePath = navigablePath;
        this.modelPart = modelPart;
        this.columnAlias = columnAlias;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.modelPart.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public BasicValuedModelPart getReferencedPart() {
        return this.modelPart;
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public BasicResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final TableGroup tableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(this.navigablePath.getParent());
        final TableReference tableReference = tableGroup.resolveTableReference(this.navigablePath, this.modelPart, this.modelPart.getContainingTableExpression());
        final SqlSelection sqlSelection = creationStateImpl.resolveSqlSelection(ResultsHelper.resolveSqlExpression(creationStateImpl, jdbcResultsMetadata, tableReference, this.modelPart, this.columnAlias), this.modelPart.getJdbcMapping().getJdbcJavaType(), null, creationStateImpl.getSessionFactory().getTypeConfiguration());
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), this.columnAlias, this.modelPart.getJdbcMapping(), this.navigablePath, false, !sqlSelection.isVirtual());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompleteResultBuilderBasicModelPart that = (CompleteResultBuilderBasicModelPart)o;
        return this.navigablePath.equals(that.navigablePath) && this.modelPart.equals(that.modelPart) && this.columnAlias.equals(that.columnAlias);
    }
    
    @Override
    public int hashCode() {
        int result = this.navigablePath.hashCode();
        result = 31 * result + this.modelPart.hashCode();
        result = 31 * result + this.columnAlias.hashCode();
        return result;
    }
}
