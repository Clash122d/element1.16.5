// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class TimestampdiffFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final Dialect dialect;
    private final SqlAstNodeRenderingMode[] renderingModes;
    
    public TimestampdiffFunction(final Dialect dialect, final TypeConfiguration typeConfiguration) {
        this(dialect, typeConfiguration, new SqlAstNodeRenderingMode[] { SqlAstNodeRenderingMode.DEFAULT });
    }
    
    public TimestampdiffFunction(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqlAstNodeRenderingMode... renderingModes) {
        super("timestampdiff", new ArgumentTypesValidator(StandardArgumentsValidators.exactly(3), new FunctionParameterType[] { FunctionParameterType.TEMPORAL_UNIT, FunctionParameterType.TEMPORAL, FunctionParameterType.TEMPORAL }), new TimestampdiffFunctionReturnTypeResolver(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.LONG), typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.DOUBLE)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.TEMPORAL_UNIT, FunctionParameterType.TEMPORAL, FunctionParameterType.TEMPORAL));
        this.dialect = dialect;
        this.renderingModes = renderingModes;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final DurationUnit field = (DurationUnit)arguments.get(0);
        final Expression from = (Expression)arguments.get(1);
        final Expression to = (Expression)arguments.get(2);
        this.patternRenderer((field == null) ? null : field.getUnit(), from, to).render(sqlAppender, arguments, walker);
    }
    
    private PatternRenderer patternRenderer(final TemporalUnit unit, final Expression from, final Expression to) {
        final TemporalType lhsTemporalType = TypeConfiguration.getSqlTemporalType(from.getExpressionType());
        final TemporalType rhsTemporalType = TypeConfiguration.getSqlTemporalType(to.getExpressionType());
        return new PatternRenderer(this.dialect.timestampdiffPattern(unit, lhsTemporalType, rhsTemporalType), this.renderingModes);
    }
    
    public SelfRenderingFunctionSqlAstExpression expression(final ReturnableType<?> impliedResultType, final SqlAstNode... sqlAstArguments) {
        final DurationUnit field = (DurationUnit)sqlAstArguments[0];
        return new SelfRenderingFunctionSqlAstExpression(this.getName(), this, Arrays.asList(sqlAstArguments), (impliedResultType != null) ? impliedResultType : ((ReturnableType)field.getExpressionType().getJdbcMapping()), (field != null) ? field.getExpressionType() : ((JdbcMappingContainer)impliedResultType));
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(TEMPORAL_UNIT field, TEMPORAL start, TEMPORAL end)";
    }
    
    private static class TimestampdiffFunctionReturnTypeResolver implements FunctionReturnTypeResolver
    {
        private final BasicType<Long> longType;
        private final BasicType<Double> doubleType;
        
        public TimestampdiffFunctionReturnTypeResolver(final BasicType<Long> longType, final BasicType<Double> doubleType) {
            this.longType = longType;
            this.doubleType = doubleType;
        }
        
        @Override
        public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
            BasicType<?> invariantType;
            if (((SqmDurationUnit)arguments.get(0)).getUnit() == TemporalUnit.SECOND) {
                invariantType = this.doubleType;
            }
            else {
                invariantType = this.longType;
            }
            return StandardFunctionReturnTypeResolvers.isAssignableTo(invariantType, impliedType) ? impliedType : invariantType;
        }
        
        @Override
        public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
            BasicType<?> invariantType;
            if (((SqmDurationUnit)arguments.get(0)).getUnit() == TemporalUnit.SECOND) {
                invariantType = this.doubleType;
            }
            else {
                invariantType = this.longType;
            }
            return StandardFunctionReturnTypeResolvers.useImpliedTypeIfPossible(invariantType, impliedTypeAccess.get());
        }
        
        @Override
        public String getReturnType() {
            return this.longType.getJavaType().getSimpleName() + "|" + this.doubleType.getJavaType().getSimpleName();
        }
    }
}
