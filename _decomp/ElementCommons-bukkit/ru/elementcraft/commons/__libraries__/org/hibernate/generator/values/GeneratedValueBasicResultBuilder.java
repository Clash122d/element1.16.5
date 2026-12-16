// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.values;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;

public class GeneratedValueBasicResultBuilder implements ResultBuilder
{
    private final NavigablePath navigablePath;
    private final BasicValuedModelPart modelPart;
    private final Integer valuesArrayPosition;
    private final TableGroup tableGroup;
    
    public GeneratedValueBasicResultBuilder(final NavigablePath navigablePath, final BasicValuedModelPart modelPart, final TableGroup tableGroup, final Integer valuesArrayPosition) {
        this.navigablePath = navigablePath;
        this.modelPart = modelPart;
        this.valuesArrayPosition = valuesArrayPosition;
        this.tableGroup = tableGroup;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.modelPart.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public BasicResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final TableGroup tableGroup = creationStateImpl.getFromClauseAccess().resolveTableGroup(this.navigablePath.getParent(), path -> this.tableGroup);
        final TableReference tableReference = tableGroup.resolveTableReference(this.navigablePath, this.modelPart, "t");
        final int position = (this.valuesArrayPosition != null) ? this.valuesArrayPosition : columnIndex(jdbcResultsMetadata, this.modelPart);
        final SqlSelection sqlSelection = creationStateImpl.resolveSqlSelection(ResultsHelper.resolveSqlExpression(creationStateImpl, tableReference, this.modelPart, position), this.modelPart.getJdbcMapping().getJdbcJavaType(), null, creationStateImpl.getSessionFactory().getTypeConfiguration());
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), null, this.modelPart.getJdbcMapping(), this.navigablePath, false, false);
    }
    
    public BasicValuedModelPart getModelPart() {
        return this.modelPart;
    }
    
    private static int columnIndex(final JdbcValuesMetadata jdbcResultsMetadata, final BasicValuedModelPart modelPart) {
        if (jdbcResultsMetadata.getColumnCount() != 1) {
            return ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcResultsMetadata.resolveColumnPosition(GeneratedValuesHelper.getActualGeneratedModelPart(modelPart).getSelectionExpression()));
        }
        assert jdbcResultsMetadata.resolveColumnPosition(GeneratedValuesHelper.getActualGeneratedModelPart(modelPart).getSelectionExpression()) == 1;
        return 0;
    }
}
