// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class IntegralTimestampaddFunction extends TimestampaddFunction
{
    private final Dialect dialect;
    private final CastFunction castFunction;
    private final BasicType<Integer> integerType;
    
    public IntegralTimestampaddFunction(final Dialect dialect, final TypeConfiguration typeConfiguration) {
        super(dialect, typeConfiguration);
        this.dialect = dialect;
        this.integerType = typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER);
        this.castFunction = new CastFunction(dialect, dialect.getPreferredSqlTypeCodeForBoolean());
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final DurationUnit field = (DurationUnit)arguments.get(0);
        final Expression magnitude = (Expression)arguments.get(1);
        final Expression to = (Expression)arguments.get(2);
        final TemporalUnit unit = this.bestTemporalUnit(magnitude, field);
        if (unit != field.getUnit()) {
            this.renderWithUnitConversion(sqlAppender, magnitude, to, walker, field, unit);
        }
        else {
            super.render(sqlAppender, arguments, returnType, walker);
        }
    }
    
    private void renderWithUnitConversion(final SqlAppender sqlAppender, final Expression magnitude, final Expression to, final SqlAstTranslator<?> walker, final DurationUnit field, final TemporalUnit unit) {
        this.patternRenderer(unit, magnitude, to).render(sqlAppender, this.convertedArguments(field, unit, magnitude, to), walker);
    }
    
    private List<SqlAstNode> convertedArguments(final DurationUnit field, final TemporalUnit unit, final Expression magnitude, final Expression to) {
        return Arrays.asList(new DurationUnit(unit, field.getExpressionType()), new SelfRenderingFunctionSqlAstExpression("cast", this.castFunction, Arrays.asList(this.convertedArgument(field, unit, magnitude), new CastTarget(this.integerType)), this.integerType, this.integerType), to);
    }
    
    private Expression convertedArgument(final DurationUnit field, final TemporalUnit unit, final Expression magnitude) {
        final BasicValuedMapping expressionType = (BasicValuedMapping)magnitude.getExpressionType();
        final String conversionFactor = field.getUnit().conversionFactorFull(unit, this.dialect);
        return conversionFactor.isEmpty() ? magnitude : new BinaryArithmeticExpression(magnitude, (conversionFactor.charAt(0) == '*') ? BinaryArithmeticOperator.MULTIPLY : BinaryArithmeticOperator.DIVIDE, new QueryLiteral<Object>(expressionType.getExpressibleJavaType().fromString(conversionFactor.substring(1)), expressionType), expressionType);
    }
    
    private TemporalUnit bestTemporalUnit(final Expression magnitude, final DurationUnit field) {
        final JdbcType jdbcType = magnitude.getExpressionType().getSingleJdbcMapping().getJdbcType();
        if (jdbcType.isFloat()) {
            return (field.getUnit() == TemporalUnit.SECOND) ? TemporalUnit.NATIVE : TemporalUnit.SECOND;
        }
        return field.getUnit();
    }
}
