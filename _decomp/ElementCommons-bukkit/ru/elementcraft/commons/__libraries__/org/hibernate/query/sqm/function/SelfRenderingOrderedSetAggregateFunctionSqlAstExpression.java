// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.OrderedSetAggregateFunctionExpression;

public class SelfRenderingOrderedSetAggregateFunctionSqlAstExpression extends SelfRenderingAggregateFunctionSqlAstExpression implements OrderedSetAggregateFunctionExpression
{
    private final List<SortSpecification> withinGroup;
    
    @Deprecated(forRemoval = true)
    public SelfRenderingOrderedSetAggregateFunctionSqlAstExpression(final String functionName, final FunctionRenderingSupport renderer, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final ReturnableType<?> type, final JdbcMappingContainer expressible) {
        super(functionName, renderer, sqlAstArguments, filter, type, expressible);
        this.withinGroup = withinGroup;
    }
    
    public SelfRenderingOrderedSetAggregateFunctionSqlAstExpression(final String functionName, final FunctionRenderer renderer, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final ReturnableType<?> type, final JdbcMappingContainer expressible) {
        super(functionName, renderer, sqlAstArguments, filter, type, expressible);
        this.withinGroup = withinGroup;
    }
    
    @Override
    public List<SortSpecification> getWithinGroup() {
        return this.withinGroup;
    }
    
    @Override
    public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
        this.getFunctionRenderer().render(sqlAppender, this.getArguments(), this.getFilter(), this.withinGroup, this.getType(), walker);
    }
}
