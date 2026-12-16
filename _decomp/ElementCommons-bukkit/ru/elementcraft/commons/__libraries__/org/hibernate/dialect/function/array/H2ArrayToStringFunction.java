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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class H2ArrayToStringFunction extends ArrayToStringFunction
{
    private final int maximumArraySize;
    
    public H2ArrayToStringFunction(final int maximumArraySize, final TypeConfiguration typeConfiguration) {
        super(typeConfiguration);
        this.maximumArraySize = maximumArraySize;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression separatorExpression = (Expression)sqlAstArguments.get(1);
        final Expression defaultExpression = (sqlAstArguments.size() > 2) ? ((Expression)sqlAstArguments.get(2)) : null;
        sqlAppender.append("case when ");
        arrayExpression.accept(walker);
        sqlAppender.append(" is not null then coalesce((select listagg(");
        if (defaultExpression != null) {
            sqlAppender.append("coalesce(");
        }
        sqlAppender.append("array_get(");
        arrayExpression.accept(walker);
        sqlAppender.append(",i.idx)");
        if (defaultExpression != null) {
            sqlAppender.append(",");
            defaultExpression.accept(walker);
            sqlAppender.append(")");
        }
        sqlAppender.append(",");
        separatorExpression.accept(walker);
        sqlAppender.append(") within group (order by i.idx) from system_range(1,");
        sqlAppender.append(Integer.toString(this.maximumArraySize));
        sqlAppender.append(") i(idx) where i.idx<=coalesce(cardinality(");
        arrayExpression.accept(walker);
        sqlAppender.append("),0)),'') end");
    }
}
