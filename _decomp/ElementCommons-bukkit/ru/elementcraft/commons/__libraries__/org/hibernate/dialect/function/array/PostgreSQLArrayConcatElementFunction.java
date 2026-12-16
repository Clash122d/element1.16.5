// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class PostgreSQLArrayConcatElementFunction extends ArrayConcatElementFunction
{
    public PostgreSQLArrayConcatElementFunction(final boolean prepend) {
        super("", "||", "", prepend);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression firstArgument = (Expression)sqlAstArguments.get(0);
        final Expression secondArgument = (Expression)sqlAstArguments.get(1);
        Expression elementArgument;
        Expression arrayArgument;
        if (this.prepend) {
            elementArgument = firstArgument;
            arrayArgument = secondArgument;
        }
        else {
            arrayArgument = firstArgument;
            elementArgument = secondArgument;
        }
        String elementCastType;
        if (needsElementCasting(elementArgument)) {
            final JdbcMappingContainer arrayType = arrayArgument.getExpressionType();
            final Size size = (arrayType instanceof SqlTypedMapping) ? ((SqlTypedMapping)arrayType).toSize() : null;
            elementCastType = DdlTypeHelper.getCastTypeName(((BasicPluralType)returnType).getElementType(), size, walker.getSessionFactory().getTypeConfiguration());
        }
        else {
            elementCastType = null;
        }
        sqlAppender.append("case when ");
        walker.render(arrayArgument, SqlAstNodeRenderingMode.DEFAULT);
        sqlAppender.append(" is not null then ");
        if (this.prepend && elementCastType != null) {
            sqlAppender.append("cast(");
            walker.render(firstArgument, SqlAstNodeRenderingMode.DEFAULT);
            sqlAppender.append(" as ");
            sqlAppender.append(elementCastType);
            sqlAppender.append(')');
        }
        else {
            walker.render(firstArgument, SqlAstNodeRenderingMode.DEFAULT);
        }
        sqlAppender.append("||");
        if (!this.prepend && elementCastType != null) {
            sqlAppender.append("cast(");
            walker.render(secondArgument, SqlAstNodeRenderingMode.DEFAULT);
            sqlAppender.append(" as ");
            sqlAppender.append(elementCastType);
            sqlAppender.append(')');
        }
        else {
            walker.render(secondArgument, SqlAstNodeRenderingMode.DEFAULT);
        }
        sqlAppender.append(" end");
    }
    
    private static boolean needsElementCasting(final Expression elementExpression) {
        return elementExpression instanceof Literal && (elementExpression.getExpressionType().getSingleJdbcMapping().getJdbcType().isString() || ((Literal)elementExpression).getLiteralValue() == null);
    }
}
