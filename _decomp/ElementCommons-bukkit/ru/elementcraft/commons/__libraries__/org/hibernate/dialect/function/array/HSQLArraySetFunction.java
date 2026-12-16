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

public class HSQLArraySetFunction extends ArraySetUnnestFunction
{
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression indexExpression = (Expression)sqlAstArguments.get(1);
        final Expression elementExpression = (Expression)sqlAstArguments.get(2);
        sqlAppender.append("(select array_agg(case when i.idx=");
        indexExpression.accept(walker);
        sqlAppender.append(" then ");
        elementExpression.accept(walker);
        sqlAppender.append(" else t.val end) from unnest(sequence_array(1,greatest(cardinality(");
        arrayExpression.accept(walker);
        sqlAppender.append("),");
        indexExpression.accept(walker);
        sqlAppender.append("),1)) i(idx) left join unnest(");
        arrayExpression.accept(walker);
        sqlAppender.append(") with ordinality t(val, idx) on i.idx=t.idx)");
    }
}
