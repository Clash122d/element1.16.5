// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class HSQLArrayToStringFunction extends ArrayToStringFunction
{
    public HSQLArrayToStringFunction(final TypeConfiguration typeConfiguration) {
        super(typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression separatorExpression = (Expression)sqlAstArguments.get(1);
        final Expression defaultExpression = (sqlAstArguments.size() > 2) ? ((Expression)sqlAstArguments.get(2)) : null;
        sqlAppender.append("case when ");
        arrayExpression.accept(walker);
        sqlAppender.append(" is not null then coalesce((select group_concat(");
        if (defaultExpression != null) {
            sqlAppender.append("coalesce(");
        }
        sqlAppender.append("t.val");
        if (defaultExpression != null) {
            sqlAppender.append(",");
            defaultExpression.accept(walker);
            sqlAppender.append(")");
        }
        sqlAppender.append(" order by t.idx separator ");
        walker.render(separatorExpression, SqlAstNodeRenderingMode.INLINE_PARAMETERS);
        sqlAppender.append(") from unnest(");
        arrayExpression.accept(walker);
        sqlAppender.append(") with ordinality t(val,idx)),'') end");
    }
}
