// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AggregateFunctionExpression;

public class SelfRenderingAggregateFunctionSqlAstExpression extends SelfRenderingFunctionSqlAstExpression implements AggregateFunctionExpression
{
    private final Predicate filter;
    
    @Deprecated(forRemoval = true)
    public SelfRenderingAggregateFunctionSqlAstExpression(final String functionName, final FunctionRenderingSupport renderer, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> type, final JdbcMappingContainer expressible) {
        super(functionName, renderer, sqlAstArguments, type, expressible);
        this.filter = filter;
    }
    
    public SelfRenderingAggregateFunctionSqlAstExpression(final String functionName, final FunctionRenderer renderer, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> type, final JdbcMappingContainer expressible) {
        super(functionName, renderer, sqlAstArguments, type, expressible);
        this.filter = filter;
    }
    
    @Override
    public Predicate getFilter() {
        return this.filter;
    }
    
    @Override
    public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
        this.getFunctionRenderer().render(sqlAppender, this.getArguments(), this.filter, this.getType(), walker);
    }
}
