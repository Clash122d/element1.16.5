// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFormat;
import java.time.ZoneOffset;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmBinaryArithmetic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpressionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmFunctionDescriptor;

public class ExtractFunction extends AbstractSqmFunctionDescriptor implements FunctionRenderer
{
    private final Dialect dialect;
    
    public ExtractFunction(final Dialect dialect, final TypeConfiguration typeConfiguration) {
        super("extract", new ArgumentTypesValidator(StandardArgumentsValidators.exactly(2), new FunctionParameterType[] { FunctionParameterType.TEMPORAL_UNIT, FunctionParameterType.TEMPORAL }), StandardFunctionReturnTypeResolvers.useArgType(1), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.TEMPORAL_UNIT, FunctionParameterType.TEMPORAL));
        this.dialect = dialect;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final ExtractUnit field = (ExtractUnit)sqlAstArguments.get(0);
        final TemporalUnit unit = field.getUnit();
        final String pattern = this.dialect.extractPattern(unit);
        new PatternRenderer(pattern).render(sqlAppender, sqlAstArguments, walker);
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final SqmExtractUnit<?> field = (SqmExtractUnit<?>)arguments.get(0);
        final SqmExpression<?> originalExpression = (SqmExpression<?>)arguments.get(1);
        final boolean compositeTemporal = SqmExpressionHelper.isCompositeTemporal(originalExpression);
        final SqmExpression<?> expression = SqmExpressionHelper.getOffsetAdjustedExpression(originalExpression);
        final TemporalUnit unit = field.getUnit();
        switch (unit) {
            case NANOSECOND: {
                return this.extractNanoseconds(expression, queryEngine);
            }
            case NATIVE: {
                throw new SemanticException("NATIVE is not a legal field for extract()");
            }
            case OFFSET: {
                if (compositeTemporal) {
                    final SqmPath<Object> offsetPath = ((SqmPath)originalExpression).get("zoneOffset");
                    return new SelfRenderingSqmFunction(this, (sqlAppender, sqlAstArguments, returnType, walker) -> sqlAstArguments.get(0).accept(walker), Collections.singletonList(offsetPath), null, null, StandardFunctionReturnTypeResolvers.useArgType(1), expression.nodeBuilder(), "extract");
                }
                return this.extractOffsetUsingFormat(expression, queryEngine);
            }
            case DATE:
            case TIME: {
                return this.extractDateOrTimeUsingCast(expression, field.getType(), queryEngine);
            }
            case WEEK_OF_MONTH: {
                return this.extractWeek(expression, field, TemporalUnit.DAY_OF_MONTH, queryEngine);
            }
            case WEEK_OF_YEAR: {
                return this.extractWeek(expression, field, TemporalUnit.DAY_OF_YEAR, queryEngine);
            }
            default: {
                return new SelfRenderingSqmFunction(this, this, (expression == originalExpression) ? arguments : List.of((? extends SqmTypedNode<?>)arguments.get(0), (SqmTypedNode<?>)expression), (ReturnableType<T>)impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), expression.nodeBuilder(), "extract");
            }
        }
    }
    
    private SelfRenderingSqmFunction<Integer> extractWeek(final SqmExpression<?> expressionToExtract, final SqmExtractUnit<?> field, final TemporalUnit dayOf, final QueryEngine queryEngine) {
        final NodeBuilder builder = field.nodeBuilder();
        final TypeConfiguration typeConfiguration = queryEngine.getTypeConfiguration();
        final BasicType<Integer> intType = typeConfiguration.getBasicTypeForJavaType(Integer.class);
        final BasicType<Float> floatType = typeConfiguration.getBasicTypeForJavaType(Float.class);
        final SqmExtractUnit<Integer> dayOfUnit = new SqmExtractUnit<Integer>(dayOf, intType, builder);
        final SqmExpression<Integer> extractDayOf = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("extract").generateSqmExpression(Arrays.asList(dayOfUnit, expressionToExtract), intType, queryEngine);
        final SqmExtractUnit<Integer> dayOfWeekUnit = new SqmExtractUnit<Integer>(TemporalUnit.DAY_OF_WEEK, intType, builder);
        final SqmExpression<Integer> extractDayOfWeek = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("extract").generateSqmExpression(Arrays.asList(dayOfWeekUnit, expressionToExtract), intType, queryEngine);
        final SqmLiteral<Float> seven = new SqmLiteral<Float>(7.0f, floatType, builder);
        final SqmLiteral<Integer> one = new SqmLiteral<Integer>(1, intType, builder);
        final SqmBinaryArithmetic<Integer> daySubtractionInt = new SqmBinaryArithmetic<Integer>(BinaryArithmeticOperator.SUBTRACT, extractDayOf, extractDayOfWeek, intType, builder);
        SqmExpression<?> daySubtraction;
        if (this.dialect.requiresFloatCastingOfIntegerDivision()) {
            daySubtraction = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("cast").generateSqmExpression(Arrays.asList(daySubtractionInt, new SqmCastTarget<Object>(floatType, builder)), floatType, queryEngine);
        }
        else {
            daySubtraction = daySubtractionInt;
        }
        return queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("ceiling").generateSqmExpression(new SqmBinaryArithmetic<Object>(BinaryArithmeticOperator.ADD, new SqmBinaryArithmetic<Object>(BinaryArithmeticOperator.DIVIDE, daySubtraction, seven, floatType, builder), one, intType, builder), intType, queryEngine);
    }
    
    private SelfRenderingSqmFunction<Long> toLong(final SqmExpression<?> arg, final QueryEngine queryEngine) {
        final BasicType<Long> longType = queryEngine.getTypeConfiguration().getBasicTypeForJavaType(Long.class);
        return queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("floor").generateSqmExpression(arg, longType, queryEngine);
    }
    
    private SelfRenderingSqmFunction<Long> extractNanoseconds(final SqmExpression<?> expressionToExtract, final QueryEngine queryEngine) {
        final NodeBuilder builder = expressionToExtract.nodeBuilder();
        final TypeConfiguration typeConfiguration = queryEngine.getTypeConfiguration();
        final BasicType<Float> floatType = typeConfiguration.getBasicTypeForJavaType(Float.class);
        final SqmExtractUnit<Float> extractSeconds = new SqmExtractUnit<Float>(TemporalUnit.SECOND, floatType, builder);
        final SqmLiteral<Float> billion = new SqmLiteral<Float>(1.0E9f, floatType, builder);
        return this.toLong(new SqmBinaryArithmetic<Object>(BinaryArithmeticOperator.MULTIPLY, this.generateSqmExpression(Arrays.asList(extractSeconds, expressionToExtract), floatType, queryEngine), billion, floatType, builder), queryEngine);
    }
    
    private SelfRenderingSqmFunction<ZoneOffset> extractOffsetUsingFormat(final SqmExpression<?> expressionToExtract, final QueryEngine queryEngine) {
        final NodeBuilder builder = expressionToExtract.nodeBuilder();
        final TypeConfiguration typeConfiguration = queryEngine.getTypeConfiguration();
        final BasicType<ZoneOffset> offsetType = typeConfiguration.getBasicTypeForJavaType(ZoneOffset.class);
        final BasicType<String> stringType = typeConfiguration.getBasicTypeForJavaType(String.class);
        final SqmFormat offsetFormat = new SqmFormat("xxx", stringType, builder);
        return queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("format").generateSqmExpression(Arrays.asList(expressionToExtract, offsetFormat), offsetType, queryEngine);
    }
    
    private SelfRenderingSqmFunction<?> extractDateOrTimeUsingCast(final SqmExpression<?> expressionToExtract, final ReturnableType<?> type, final QueryEngine queryEngine) {
        final NodeBuilder builder = expressionToExtract.nodeBuilder();
        final SqmCastTarget<?> target = new SqmCastTarget<Object>(type, builder);
        return queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("cast").generateSqmExpression(Arrays.asList(expressionToExtract, target), type, queryEngine);
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(TEMPORAL_UNIT field from TEMPORAL arg)";
    }
}
