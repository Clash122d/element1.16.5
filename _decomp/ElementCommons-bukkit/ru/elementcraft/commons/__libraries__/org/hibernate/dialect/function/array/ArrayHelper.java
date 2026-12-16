// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.FunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class ArrayHelper
{
    public static boolean isNullable(final Expression expression) {
        if (expression instanceof FunctionExpression) {
            final FunctionExpression functionExpression = (FunctionExpression)expression;
            return !"array".equals(functionExpression.getFunctionName());
        }
        return true;
    }
}
