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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class ArrayReplaceUnnestFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public ArrayReplaceUnnestFunction() {
        super("array_replace", StandardArgumentsValidators.composite(StandardArgumentsValidators.exactly(3), new ArrayAndElementArgumentValidator(0, new int[] { 1, 2 })), ArrayViaArgumentReturnTypeResolver.DEFAULT_INSTANCE, new ArrayAndElementArgumentTypeResolver(0, new int[] { 1, 2 }));
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression oldExpression = (Expression)sqlAstArguments.get(1);
        final Expression newExpression = (Expression)sqlAstArguments.get(2);
        sqlAppender.append("case when ");
        arrayExpression.accept(walker);
        sqlAppender.append(" is not null then coalesce((select array_agg(case when t.val is not distinct from ");
        oldExpression.accept(walker);
        sqlAppender.append(" then ");
        newExpression.accept(walker);
        sqlAppender.append(" else t.val end) from unnest(");
        arrayExpression.accept(walker);
        sqlAppender.append(") t(val)),array[]) end");
    }
}
