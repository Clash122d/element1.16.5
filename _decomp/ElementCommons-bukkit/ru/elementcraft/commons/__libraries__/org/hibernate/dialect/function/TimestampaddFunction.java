// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class TimestampaddFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final Dialect dialect;
    private final SqlAstNodeRenderingMode[] renderingModes;
    
    public TimestampaddFunction(final Dialect dialect, final TypeConfiguration typeConfiguration) {
        this(dialect, typeConfiguration, new SqlAstNodeRenderingMode[] { SqlAstNodeRenderingMode.DEFAULT });
    }
    
    public TimestampaddFunction(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqlAstNodeRenderingMode... renderingModes) {
        super("timestampadd", new ArgumentTypesValidator(StandardArgumentsValidators.exactly(3), new FunctionParameterType[] { FunctionParameterType.TEMPORAL_UNIT, FunctionParameterType.INTEGER, FunctionParameterType.TEMPORAL }), StandardFunctionReturnTypeResolvers.useArgType(3), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.TEMPORAL_UNIT, FunctionParameterType.INTEGER, FunctionParameterType.TEMPORAL));
        this.dialect = dialect;
        this.renderingModes = renderingModes;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final DurationUnit field = (DurationUnit)arguments.get(0);
        final Expression magnitude = (Expression)arguments.get(1);
        final Expression to = (Expression)arguments.get(2);
        this.patternRenderer(field.getUnit(), magnitude, to).render(sqlAppender, arguments, walker);
    }
    
    PatternRenderer patternRenderer(final TemporalUnit unit, final Expression interval, final Expression to) {
        final TemporalType temporalType = TypeConfiguration.getSqlTemporalType(to.getExpressionType());
        final IntervalType intervalType = TypeConfiguration.getSqlIntervalType(interval.getExpressionType().getSingleJdbcMapping());
        return new PatternRenderer(this.dialect.timestampaddPattern(unit, temporalType, intervalType), this.renderingModes);
    }
    
    public SelfRenderingFunctionSqlAstExpression expression(final ReturnableType<?> impliedResultType, final SqlAstNode... sqlAstArguments) {
        final Expression to = (Expression)sqlAstArguments[2];
        return new SelfRenderingFunctionSqlAstExpression(this.getName(), this, Arrays.asList(sqlAstArguments), (impliedResultType != null) ? impliedResultType : ((ReturnableType)to.getExpressionType().getSingleJdbcMapping()), to.getExpressionType());
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(TEMPORAL_UNIT field, INTEGER magnitude, TEMPORAL datetime)";
    }
}
