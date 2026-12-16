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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class ArraySetUnnestFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public ArraySetUnnestFunction() {
        super("array_set", StandardArgumentsValidators.composite(new ArrayAndElementArgumentValidator(0, new int[] { 2 }), new ArgumentTypesValidator(null, new FunctionParameterType[] { FunctionParameterType.ANY, FunctionParameterType.INTEGER, FunctionParameterType.ANY })), ArrayViaArgumentReturnTypeResolver.DEFAULT_INSTANCE, StandardFunctionArgumentTypeResolvers.composite(StandardFunctionArgumentTypeResolvers.IMPLIED_RESULT_TYPE, StandardFunctionArgumentTypeResolvers.invariant(FunctionParameterType.ANY, FunctionParameterType.INTEGER, FunctionParameterType.ANY), new ArrayAndElementArgumentTypeResolver(0, new int[] { 2 })));
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression indexExpression = (Expression)sqlAstArguments.get(1);
        final Expression elementExpression = (Expression)sqlAstArguments.get(2);
        sqlAppender.append("(select array_agg(case when i.idx=");
        indexExpression.accept(walker);
        sqlAppender.append(" then ");
        elementExpression.accept(walker);
        sqlAppender.append(" else t.val end) from generate_series(1,greatest(coalesce(cardinality(");
        arrayExpression.accept(walker);
        sqlAppender.append("),0),");
        indexExpression.accept(walker);
        sqlAppender.append(")) i(idx) left join unnest(");
        arrayExpression.accept(walker);
        sqlAppender.append(") with ordinality t(val, idx) on i.idx=t.idx)");
    }
}
