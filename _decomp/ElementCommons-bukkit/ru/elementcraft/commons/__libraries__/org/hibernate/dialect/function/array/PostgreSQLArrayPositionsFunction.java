// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class PostgreSQLArrayPositionsFunction extends AbstractArrayPositionsFunction
{
    public PostgreSQLArrayPositionsFunction(final boolean list, final TypeConfiguration typeConfiguration) {
        super(list, typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression elementExpression = (Expression)sqlAstArguments.get(1);
        sqlAppender.append("array_positions(");
        walker.render(arrayExpression, SqlAstNodeRenderingMode.DEFAULT);
        sqlAppender.append(',');
        walker.render(elementExpression, SqlAstNodeRenderingMode.DEFAULT);
        sqlAppender.append(')');
    }
}
