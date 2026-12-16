// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class QueryLiteral<T> implements Literal, DomainResultProducer<T>
{
    private final T value;
    private final SqlExpressible expressible;
    
    public QueryLiteral(final T value, final SqlExpressible expressible) {
        assert !(!expressible.getJdbcMapping().getJdbcJavaType().isInstance(value));
        this.value = value;
        this.expressible = expressible;
    }
    
    @Override
    public T getLiteralValue() {
        return this.value;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.expressible.getJdbcMapping();
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitQueryLiteral(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expressible;
    }
    
    @Override
    public DomainResult<T> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, this.expressible.getJdbcMapping().getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.expressible.getJdbcMapping());
    }
    
    @Override
    public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) throws SQLException {
        this.expressible.getJdbcMapping().getJdbcValueBinder().bind(statement, this.getLiteralValue(), startPosition, executionContext.getSession());
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, this.expressible.getJdbcMapping().getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
}
