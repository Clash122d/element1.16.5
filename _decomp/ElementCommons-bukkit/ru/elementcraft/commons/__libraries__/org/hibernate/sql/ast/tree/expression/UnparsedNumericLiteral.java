// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.NumericTypeCategory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class UnparsedNumericLiteral<N extends Number> implements Literal, DomainResultProducer<N>
{
    private final String literalValue;
    private final NumericTypeCategory typeCategory;
    private final JdbcMapping jdbcMapping;
    
    public UnparsedNumericLiteral(final String literalValue, final NumericTypeCategory typeCategory, final JdbcMapping jdbcMapping) {
        this.literalValue = literalValue;
        this.typeCategory = typeCategory;
        this.jdbcMapping = jdbcMapping;
    }
    
    @Override
    public N getLiteralValue() {
        return this.typeCategory.parseLiteralValue(this.literalValue);
    }
    
    @Override
    public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) throws SQLException {
        this.jdbcMapping.getJdbcValueBinder().bind(statement, this.getLiteralValue(), startPosition, executionContext.getSession());
    }
    
    public String getUnparsedLiteralValue() {
        return this.literalValue;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.getJdbcMapping();
    }
    
    @Override
    public DomainResult<N> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SqlExpressionResolver sqlExpressionResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        final TypeConfiguration typeConfiguration = creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration();
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(this, this.getJdbcMapping().getJdbcJavaType(), null, typeConfiguration);
        return new BasicResult<N>(sqlSelection.getValuesArrayPosition(), resultVariable, this.jdbcMapping);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, this.jdbcMapping.getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitUnparsedNumericLiteral((UnparsedNumericLiteral<Number>)this);
    }
}
