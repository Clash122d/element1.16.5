// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class CockroachArrayFillFunction extends AbstractArrayFillFunction
{
    public CockroachArrayFillFunction(final boolean list) {
        super(list);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        sqlAppender.append("coalesce(case when ");
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        sqlAppender.append("<>0 then (select array_agg(");
        final Expression elementExpression = (Expression)sqlAstArguments.get(0);
        String elementCastType;
        if (needsElementCasting(elementExpression)) {
            elementCastType = DdlTypeHelper.getCastTypeName(elementExpression.getExpressionType(), walker.getSessionFactory().getTypeConfiguration());
            sqlAppender.append("cast(");
        }
        else {
            elementCastType = null;
        }
        ((SqlAstNode)sqlAstArguments.get(0)).accept(walker);
        if (elementCastType != null) {
            sqlAppender.append(" as ");
            sqlAppender.append(elementCastType);
            sqlAppender.append(')');
        }
        sqlAppender.append(") from generate_series(1,");
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        sqlAppender.append(",1)) end,array[])");
    }
    
    private static boolean needsElementCasting(final Expression elementExpression) {
        return elementExpression instanceof Literal && (elementExpression.getExpressionType().getSingleJdbcMapping().getJdbcType().isString() || ((Literal)elementExpression).getLiteralValue() == null);
    }
}
