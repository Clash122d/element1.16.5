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

public class OracleArrayPositionFunction extends AbstractArrayPositionFunction
{
    public OracleArrayPositionFunction(final TypeConfiguration typeConfiguration) {
        super(typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final String arrayTypeName = DdlTypeHelper.getTypeName(arrayExpression.getExpressionType(), walker.getSessionFactory().getTypeConfiguration());
        sqlAppender.appendSql(arrayTypeName);
        sqlAppender.append("_position(");
        arrayExpression.accept(walker);
        sqlAppender.append(',');
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        if (sqlAstArguments.size() > 2) {
            sqlAppender.append(',');
            ((SqlAstNode)sqlAstArguments.get(2)).accept(walker);
        }
        sqlAppender.append(")");
    }
}
