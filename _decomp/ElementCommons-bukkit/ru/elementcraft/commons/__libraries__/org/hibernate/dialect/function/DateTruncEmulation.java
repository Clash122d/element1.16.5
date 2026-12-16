// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFormat;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmFunctionDescriptor;

public class DateTruncEmulation extends AbstractSqmFunctionDescriptor implements FunctionRenderer
{
    protected final String toDateFunction;
    private final SqmFormat sqmFormat;
    
    protected DateTruncEmulation(final String toDateFunction, final TypeConfiguration typeConfiguration) {
        super("trunc", new ArgumentTypesValidator(StandardArgumentsValidators.exactly(2), new FunctionParameterType[] { FunctionParameterType.TEMPORAL, FunctionParameterType.TEMPORAL_UNIT }), StandardFunctionReturnTypeResolvers.useArgType(1), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.TEMPORAL, FunctionParameterType.TEMPORAL_UNIT));
        this.toDateFunction = toDateFunction;
        this.sqmFormat = new SqmFormat("yyyy-MM-dd HH:mm:ss", typeConfiguration.getBasicTypeForJavaType(String.class), null);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        sqlAppender.appendSql(this.toDateFunction);
        sqlAppender.append('(');
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        sqlAppender.append(',');
        ((SqlAstNode)sqlAstArguments.get(2)).accept(walker);
        sqlAppender.append(')');
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final NodeBuilder nodeBuilder = queryEngine.getCriteriaBuilder();
        final TemporalUnit temporalUnit = ((SqmExtractUnit)arguments.get(1)).getUnit();
        String pattern = null;
        String literal = null;
        switch (temporalUnit) {
            case YEAR: {
                pattern = "yyyy";
                literal = "-01-01 00:00:00";
                break;
            }
            case MONTH: {
                pattern = "yyyy-MM";
                literal = "-01 00:00:00";
                break;
            }
            case DAY: {
                pattern = "yyyy-MM-dd";
                literal = " 00:00:00";
                break;
            }
            case HOUR: {
                pattern = "yyyy-MM-dd HH";
                literal = ":00:00";
                break;
            }
            case MINUTE: {
                pattern = "yyyy-MM-dd HH:mm";
                literal = ":00";
                break;
            }
            case SECOND: {
                pattern = "yyyy-MM-dd HH:mm:ss";
                literal = null;
                break;
            }
            default: {
                throw new UnsupportedOperationException("Temporal unit not supported [" + temporalUnit);
            }
        }
        final SqmTypedNode<?> datetime = (SqmTypedNode<?>)arguments.get(0);
        final SqmExpression<?> formatExpression = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("format").generateSqmExpression(Arrays.asList(datetime, new SqmFormat(pattern, nodeBuilder.getTypeConfiguration().getBasicTypeForJavaType(String.class), nodeBuilder)), (ReturnableType<Object>)null, queryEngine);
        SqmExpression<?> formattedDatetime;
        if (literal != null) {
            formattedDatetime = queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("concat").generateSqmExpression(Arrays.asList(formatExpression, new SqmLiteral(literal, nodeBuilder.getTypeConfiguration().getBasicTypeForJavaType(String.class), nodeBuilder)), (ReturnableType<Object>)null, queryEngine);
        }
        else {
            formattedDatetime = formatExpression;
        }
        return new SelfRenderingSqmFunction<T>(this, this, Arrays.asList(datetime, formattedDatetime, this.sqmFormat), impliedResultType, null, this.getReturnTypeResolver(), nodeBuilder, this.getName());
    }
}
