// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class H2ArrayReplaceFunction extends ArrayReplaceUnnestFunction
{
    private final int maximumArraySize;
    
    public H2ArrayReplaceFunction(final int maximumArraySize) {
        this.maximumArraySize = maximumArraySize;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression oldExpression = (Expression)sqlAstArguments.get(1);
        final Expression newExpression = (Expression)sqlAstArguments.get(2);
        sqlAppender.append("case when ");
        arrayExpression.accept(walker);
        sqlAppender.append(" is not null then coalesce((select array_agg(case when array_get(");
        arrayExpression.accept(walker);
        sqlAppender.append(",i.idx) is not distinct from ");
        oldExpression.accept(walker);
        sqlAppender.append(" then ");
        newExpression.accept(walker);
        sqlAppender.append(" else array_get(");
        arrayExpression.accept(walker);
        sqlAppender.append(",i.idx) end) from system_range(1,");
        sqlAppender.append(Integer.toString(this.maximumArraySize));
        sqlAppender.append(") i(idx) where i.idx<=coalesce(cardinality(");
        arrayExpression.accept(walker);
        sqlAppender.append("),0)),array[]) end");
    }
}
