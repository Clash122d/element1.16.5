// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class ExpressionDomainResultProducer implements DomainResultProducer<Object>, Expression
{
    private final Expression expression;
    
    public ExpressionDomainResultProducer(final Expression expression) {
        this.expression = expression;
    }
    
    @Override
    public DomainResult<Object> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(creationState);
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), resultVariable, this.expression.getExpressionType().getSingleJdbcMapping(), null, false, false);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.resolveSqlSelection(creationState);
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.expression.accept(sqlTreeWalker);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expression.getExpressionType();
    }
    
    private SqlSelection resolveSqlSelection(final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        return sqlAstCreationState.getSqlExpressionResolver().resolveSqlSelection(this.expression, this.expression.getExpressionType().getSingleJdbcMapping().getJdbcJavaType(), null, sqlAstCreationState.getCreationContext().getSessionFactory().getTypeConfiguration());
    }
}
