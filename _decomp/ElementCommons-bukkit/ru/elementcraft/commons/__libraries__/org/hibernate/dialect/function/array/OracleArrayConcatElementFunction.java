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

public class OracleArrayConcatElementFunction extends ArrayConcatElementFunction
{
    public OracleArrayConcatElementFunction(final boolean prepend) {
        super("(", ",", ")", prepend);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression firstArgument = (Expression)sqlAstArguments.get(0);
        final Expression secondArgument = (Expression)sqlAstArguments.get(1);
        final String arrayTypeName = DdlTypeHelper.getTypeName(this.prepend ? secondArgument.getExpressionType() : firstArgument.getExpressionType(), walker.getSessionFactory().getTypeConfiguration());
        sqlAppender.append(arrayTypeName);
        sqlAppender.append("_concat(");
        if (this.prepend) {
            sqlAppender.append(arrayTypeName);
            sqlAppender.append('(');
            firstArgument.accept(walker);
            sqlAppender.append(')');
        }
        else {
            firstArgument.accept(walker);
        }
        sqlAppender.append(',');
        if (this.prepend) {
            secondArgument.accept(walker);
        }
        else {
            sqlAppender.append(arrayTypeName);
            sqlAppender.append('(');
            secondArgument.accept(walker);
            sqlAppender.append(')');
        }
        sqlAppender.append(')');
    }
}
