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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.WindowFunctionExpression;

public class SelfRenderingWindowFunctionSqlAstExpression extends SelfRenderingFunctionSqlAstExpression implements WindowFunctionExpression
{
    private final Predicate filter;
    private final Boolean respectNulls;
    private final Boolean fromFirst;
    
    @Deprecated(forRemoval = true)
    public SelfRenderingWindowFunctionSqlAstExpression(final String functionName, final FunctionRenderingSupport renderer, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<?> type, final JdbcMappingContainer expressible) {
        super(functionName, renderer, sqlAstArguments, type, expressible);
        this.filter = filter;
        this.respectNulls = respectNulls;
        this.fromFirst = fromFirst;
    }
    
    public SelfRenderingWindowFunctionSqlAstExpression(final String functionName, final FunctionRenderer renderer, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<?> type, final JdbcMappingContainer expressible) {
        super(functionName, renderer, sqlAstArguments, type, expressible);
        this.filter = filter;
        this.respectNulls = respectNulls;
        this.fromFirst = fromFirst;
    }
    
    @Override
    public Predicate getFilter() {
        return this.filter;
    }
    
    @Override
    public Boolean getRespectNulls() {
        return this.respectNulls;
    }
    
    @Override
    public Boolean getFromFirst() {
        return this.fromFirst;
    }
    
    @Override
    public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
        this.getFunctionRenderer().render(sqlAppender, this.getArguments(), this.filter, this.respectNulls, this.fromFirst, this.getType(), walker);
    }
}
