// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSearched;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmBinaryArithmetic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmFunctionDescriptor;

public class InsertSubstringOverlayEmulation extends AbstractSqmFunctionDescriptor
{
    private final boolean strictSubstring;
    
    public InsertSubstringOverlayEmulation(final TypeConfiguration typeConfiguration, final boolean strictSubstring) {
        super("overlay", new ArgumentTypesValidator(StandardArgumentsValidators.between(3, 4), new FunctionParameterType[] { FunctionParameterType.STRING, FunctionParameterType.STRING, FunctionParameterType.INTEGER, FunctionParameterType.INTEGER }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.STRING, FunctionParameterType.STRING, FunctionParameterType.INTEGER, FunctionParameterType.INTEGER));
        this.strictSubstring = strictSubstring;
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final TypeConfiguration typeConfiguration = queryEngine.getTypeConfiguration();
        final BasicType<Integer> intType = typeConfiguration.getBasicTypeForJavaType(Integer.class);
        final BasicType<String> stringType = typeConfiguration.getBasicTypeForJavaType(String.class);
        final SqmTypedNode<?> string = (SqmTypedNode<?>)arguments.get(0);
        final SqmTypedNode<?> replacement = (SqmTypedNode<?>)arguments.get(1);
        final SqmTypedNode<?> start = (SqmTypedNode<?>)arguments.get(2);
        final SqmTypedNode<?> length = (arguments.size() > 3) ? ((SqmTypedNode)arguments.get(3)) : queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("length").generateSqmExpression(replacement, intType, queryEngine);
        final SqmFunctionDescriptor insert = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("insert");
        if (insert != null) {
            return insert.generateSqmExpression(Arrays.asList(string, start, length, replacement), impliedResultType, queryEngine);
        }
        final SqmFunctionDescriptor lengthFunction = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("length");
        final SqmFunctionDescriptor substring = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("substring");
        final SqmFunctionDescriptor concat = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("concat");
        final SqmLiteral<Integer> one = new SqmLiteral<Integer>(1, intType, queryEngine.getCriteriaBuilder());
        final SqmExpression<Integer> startPlusLength = new SqmBinaryArithmetic<Integer>(BinaryArithmeticOperator.ADD, (SqmExpression)start, (SqmExpression)length, intType, queryEngine.getCriteriaBuilder());
        final SqmExpression<Integer> startMinusOne = new SqmBinaryArithmetic<Integer>(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)start, one, intType, queryEngine.getCriteriaBuilder());
        SqmTypedNode<?> restString = substring.generateSqmExpression(Arrays.asList(string, startPlusLength), impliedResultType, queryEngine);
        if (this.strictSubstring) {
            restString = new SqmCaseSearched(stringType, start.nodeBuilder()).when(new SqmComparisonPredicate(startPlusLength, ComparisonOperator.GREATER_THAN, lengthFunction.generateSqmExpression(Arrays.asList(string), intType, queryEngine), string.nodeBuilder()), (SqmExpression)new SqmLiteral("", stringType, string.nodeBuilder())).otherwise((Expression)restString);
        }
        return concat.generateSqmExpression(Arrays.asList(substring.generateSqmExpression(Arrays.asList(string, one, startMinusOne), impliedResultType, queryEngine), replacement, restString), impliedResultType, queryEngine);
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(STRING string placing STRING replacement from INTEGER start[ for INTEGER length])";
    }
}
