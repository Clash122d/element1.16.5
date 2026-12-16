// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BottomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class HSQLArrayConstructorFunction extends ArrayConstructorFunction
{
    public HSQLArrayConstructorFunction(final boolean list) {
        super(list, true);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        String castTypeName;
        if (returnType != null && this.hasOnlyBottomArguments(arguments)) {
            castTypeName = DdlTypeHelper.getCastTypeName(returnType, walker.getSessionFactory().getTypeConfiguration());
            sqlAppender.append("cast(");
        }
        else {
            castTypeName = null;
        }
        sqlAppender.append("array");
        final int size = arguments.size();
        if (size == 0) {
            sqlAppender.append('[');
        }
        else {
            char separator = '[';
            for (int i = 0; i < size; ++i) {
                final SqlAstNode argument = (SqlAstNode)arguments.get(i);
                sqlAppender.append(separator);
                argument.accept(walker);
                separator = ',';
            }
        }
        sqlAppender.append(']');
        if (castTypeName != null) {
            sqlAppender.append(" as ");
            sqlAppender.append(castTypeName);
            sqlAppender.append(')');
        }
    }
    
    private boolean hasOnlyBottomArguments(final List<? extends SqlAstNode> arguments) {
        for (int i = 0; i < arguments.size(); ++i) {
            final Expression argument = (Expression)arguments.get(i);
            if (!(argument.getExpressionType().getSingleJdbcMapping() instanceof BottomType)) {
                return false;
            }
        }
        return !arguments.isEmpty();
    }
}
