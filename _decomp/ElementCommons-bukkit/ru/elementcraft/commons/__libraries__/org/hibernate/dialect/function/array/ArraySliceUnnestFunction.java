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

public class ArraySliceUnnestFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final boolean castEmptyArrayLiteral;
    
    public ArraySliceUnnestFunction(final boolean castEmptyArrayLiteral) {
        super("array_slice", StandardArgumentsValidators.composite(new ArgumentTypesValidator(null, new FunctionParameterType[] { FunctionParameterType.ANY, FunctionParameterType.INTEGER, FunctionParameterType.INTEGER }), ArrayArgumentValidator.DEFAULT_INSTANCE), ArrayViaArgumentReturnTypeResolver.DEFAULT_INSTANCE, StandardFunctionArgumentTypeResolvers.composite(StandardFunctionArgumentTypeResolvers.invariant(FunctionParameterType.ANY, FunctionParameterType.INTEGER, FunctionParameterType.INTEGER), StandardFunctionArgumentTypeResolvers.IMPLIED_RESULT_TYPE));
        this.castEmptyArrayLiteral = castEmptyArrayLiteral;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression arrayExpression = (Expression)sqlAstArguments.get(0);
        final Expression startIndexExpression = (Expression)sqlAstArguments.get(1);
        final Expression endIndexExpression = (Expression)sqlAstArguments.get(2);
        sqlAppender.append("case when ");
        arrayExpression.accept(walker);
        sqlAppender.append(" is not null and ");
        startIndexExpression.accept(walker);
        sqlAppender.append(" is not null and ");
        endIndexExpression.accept(walker);
        sqlAppender.append(" is not null then coalesce((select array_agg(t.val) from unnest(");
        arrayExpression.accept(walker);
        sqlAppender.append(") with ordinality t(val,idx) where t.idx between ");
        startIndexExpression.accept(walker);
        sqlAppender.append(" and ");
        endIndexExpression.accept(walker);
        sqlAppender.append("),");
        if (this.castEmptyArrayLiteral) {
            sqlAppender.append("cast(array[] as ");
            sqlAppender.append(DdlTypeHelper.getCastTypeName(returnType, walker.getSessionFactory().getTypeConfiguration()));
            sqlAppender.append(')');
        }
        else {
            sqlAppender.append("array[]");
        }
        sqlAppender.append(") end");
    }
}
