// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.ConversionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.function.Function;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;

public class SqlAstProcessingStateImpl implements SqlAstProcessingState, SqlExpressionResolver, BaseSqmToSqlAstConverter.SqmAliasedNodeCollector
{
    private final SqlAstProcessingState parentState;
    private final SqlAstCreationState creationState;
    private final SqlExpressionResolver expressionResolver;
    private final Supplier<Clause> currentClauseAccess;
    private final Map<ColumnReferenceKey, Expression> expressionMap;
    
    public SqlAstProcessingStateImpl(final SqlAstProcessingState parentState, final SqlAstCreationState creationState, final Supplier<Clause> currentClauseAccess) {
        this.expressionMap = new HashMap<ColumnReferenceKey, Expression>();
        this.parentState = parentState;
        this.creationState = creationState;
        this.expressionResolver = this;
        this.currentClauseAccess = currentClauseAccess;
    }
    
    public SqlAstProcessingStateImpl(final SqlAstProcessingState parentState, final SqlAstCreationState creationState, final Function<SqlExpressionResolver, SqlExpressionResolver> expressionResolverDecorator, final Supplier<Clause> currentClauseAccess) {
        this.expressionMap = new HashMap<ColumnReferenceKey, Expression>();
        this.parentState = parentState;
        this.creationState = creationState;
        this.expressionResolver = expressionResolverDecorator.apply(this);
        this.currentClauseAccess = currentClauseAccess;
    }
    
    @Override
    public SqlAstProcessingState getParentState() {
        return this.parentState;
    }
    
    @Override
    public SqlExpressionResolver getSqlExpressionResolver() {
        return this.expressionResolver;
    }
    
    @Override
    public SqlAstCreationState getSqlAstCreationState() {
        return this.creationState;
    }
    
    @Override
    public Expression resolveSqlExpression(final ColumnReferenceKey key, final Function<SqlAstProcessingState, Expression> creator) {
        final Expression existing = this.expressionMap.get(key);
        Expression expression;
        if (existing != null) {
            expression = existing;
        }
        else {
            expression = creator.apply(this);
            this.expressionMap.put(key, expression);
        }
        return expression;
    }
    
    @Override
    public SqlSelection resolveSqlSelection(final Expression expression, final JavaType<?> javaType, final FetchParent fetchParent, final TypeConfiguration typeConfiguration) {
        throw new ConversionException("Unexpected call to resolve SqlSelection outside of QuerySpec processing");
    }
    
    @Override
    public void next() {
        final int i = 1;
    }
    
    @Override
    public List<SqlSelection> getSelections(final int position) {
        throw new UnsupportedOperationException();
    }
}
