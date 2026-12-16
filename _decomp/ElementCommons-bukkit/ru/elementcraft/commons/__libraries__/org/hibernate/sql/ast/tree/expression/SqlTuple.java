// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.tuple.TupleResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class SqlTuple implements Expression, SqlTupleContainer, DomainResultProducer, Assignable
{
    private final List<? extends Expression> expressions;
    private final MappingModelExpressible valueMapping;
    
    public SqlTuple(final List<? extends Expression> expressions, final MappingModelExpressible valueMapping) {
        this.expressions = expressions;
        this.valueMapping = valueMapping;
        if (SqlTreeCreationLogger.LOGGER.isDebugEnabled()) {
            final int size = expressions.size();
            if (size < 2) {
                SqlTreeCreationLogger.LOGGER.debugf("SqlTuple created with `%s` expression(s)", size);
            }
        }
    }
    
    @Override
    public MappingModelExpressible getExpressionType() {
        return this.valueMapping;
    }
    
    public List<? extends Expression> getExpressions() {
        return this.expressions;
    }
    
    @Override
    public List<ColumnReference> getColumnReferences() {
        return (List<ColumnReference>)this.expressions;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitTuple(this);
    }
    
    @Override
    public SqlTuple getSqlTuple() {
        return this;
    }
    
    @Override
    public DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final JavaType javaType = ((SqmExpressible)this.valueMapping).getExpressibleJavaType();
        final int[] valuesArrayPositions = new int[this.expressions.size()];
        for (int i = 0; i < this.expressions.size(); ++i) {
            final Expression expression = (Expression)this.expressions.get(i);
            valuesArrayPositions[i] = creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(expression, expression.getExpressionType().getSingleJdbcMapping().getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration()).getValuesArrayPosition();
        }
        return new TupleResult(valuesArrayPositions, resultVariable, javaType);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException();
    }
    
    public static class Builder
    {
        private final MappingModelExpressible valueMapping;
        private List<Expression> expressions;
        
        public Builder(final MappingModelExpressible valueMapping) {
            this.valueMapping = valueMapping;
        }
        
        public Builder(final MappingModelExpressible valueMapping, final int jdbcTypeCount) {
            this(valueMapping);
            this.expressions = new ArrayList<Expression>(jdbcTypeCount);
        }
        
        public void addSubExpression(final Expression expression) {
            if (this.expressions == null) {
                this.expressions = new ArrayList<Expression>();
            }
            this.expressions.add(expression);
        }
        
        public SqlTuple buildTuple() {
            return new SqlTuple((this.expressions == null) ? Collections.emptyList() : this.expressions, this.valueMapping);
        }
    }
}
