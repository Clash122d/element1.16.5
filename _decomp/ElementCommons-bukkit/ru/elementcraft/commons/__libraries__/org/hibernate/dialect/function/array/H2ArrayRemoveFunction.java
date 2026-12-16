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

public class H2ArrayRemoveFunction extends AbstractArrayRemoveFunction
{
    private final int maximumArraySize;
    
    public H2ArrayRemoveFunction(final int maximumArraySize) {
        this.maximumArraySize = maximumArraySize;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression elementExpression = (Expression)sqlAstArguments.get(1);
        sqlAppender.append("case when ");
        arrayExpression.accept(walker);
        sqlAppender.append(" is not null then coalesce((select array_agg(array_get(");
        arrayExpression.accept(walker);
        sqlAppender.append(",i.idx)) from system_range(1,");
        sqlAppender.append(Integer.toString(this.maximumArraySize));
        sqlAppender.append(") i(idx) where i.idx<=coalesce(cardinality(");
        arrayExpression.accept(walker);
        sqlAppender.append("),0) and array_get(");
        arrayExpression.accept(walker);
        sqlAppender.append(",i.idx) is distinct from ");
        elementExpression.accept(walker);
        sqlAppender.append("),array[]) end");
    }
}
