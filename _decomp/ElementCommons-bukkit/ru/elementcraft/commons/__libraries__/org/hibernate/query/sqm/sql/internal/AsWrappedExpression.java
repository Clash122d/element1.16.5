// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class AsWrappedExpression<B> implements Expression, DomainResultProducer<B>
{
    private final Expression wrappedExpression;
    private final BasicType<B> expressionType;
    
    public AsWrappedExpression(final Expression wrappedExpression, final BasicType<B> expressionType) {
        assert wrappedExpression instanceof DomainResultProducer : "AsWrappedExpression expected to be an instance of DomainResultProducer";
        this.wrappedExpression = wrappedExpression;
        this.expressionType = expressionType;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expressionType;
    }
    
    @Override
    public ColumnReference getColumnReference() {
        return this.wrappedExpression.getColumnReference();
    }
    
    @Override
    public SqlSelection createSqlSelection(final int jdbcPosition, final int valuesArrayPosition, final JavaType javaType, final boolean virtual, final TypeConfiguration typeConfiguration) {
        return this.wrappedExpression.createSqlSelection(jdbcPosition, valuesArrayPosition, javaType, virtual, typeConfiguration);
    }
    
    @Override
    public SqlSelection createDomainResultSqlSelection(final int jdbcPosition, final int valuesArrayPosition, final JavaType javaType, final boolean virtual, final TypeConfiguration typeConfiguration) {
        return this.wrappedExpression.createDomainResultSqlSelection(jdbcPosition, valuesArrayPosition, javaType, virtual, typeConfiguration);
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.wrappedExpression.accept(sqlTreeWalker);
    }
    
    @Override
    public DomainResult<B> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final SqlSelection sqlSelection = sqlAstCreationState.getSqlExpressionResolver().resolveSqlSelection(this.wrappedExpression, this.wrappedExpression.getExpressionType().getSingleJdbcMapping().getJdbcJavaType(), null, sqlAstCreationState.getCreationContext().getMappingMetamodel().getTypeConfiguration());
        return new BasicResult<B>(sqlSelection.getValuesArrayPosition(), resultVariable, this.expressionType.getExpressibleJavaType(), null, null, false, false);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        ((DomainResultProducer)this.wrappedExpression).applySqlSelections(creationState);
    }
}
