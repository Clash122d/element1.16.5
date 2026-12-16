// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmSelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.FakeSqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;

public interface OrderingExpression extends Node
{
    SqlAstNode resolve(final QuerySpec p0, final TableGroup p1, final String p2, final SqlAstCreationState p3);
    
    String toDescriptiveText();
    
    void apply(final QuerySpec p0, final TableGroup p1, final String p2, final String p3, final SortDirection p4, final NullPrecedence p5, final SqlAstCreationState p6);
    
    default Expression applyCollation(final Expression expression, final String collation, final SqlAstCreationState creationState) {
        Expression sortExpression;
        if (collation == null) {
            sortExpression = expression;
        }
        else {
            final QueryEngine queryEngine = creationState.getCreationContext().getSessionFactory().getQueryEngine();
            SqmToSqlAstConverter converter;
            if (creationState instanceof SqmToSqlAstConverter) {
                converter = (SqmToSqlAstConverter)creationState;
            }
            else {
                converter = new FakeSqmToSqlAstConverter(creationState);
            }
            sortExpression = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("collate").generateSqmExpression(new SqmSelfRenderingExpression<Object>(walker -> expression, (SqmExpressible<?>)null, (NodeBuilder)null), (ReturnableType<Object>)null, queryEngine).convertToSqlAst(converter);
        }
        return sortExpression;
    }
}
