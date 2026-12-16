// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SqlTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmParameterInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TrimSpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.TrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class TrimFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final Dialect dialect;
    private final SqlAstNodeRenderingMode argumentRenderingMode;
    
    public TrimFunction(final Dialect dialect, final TypeConfiguration typeConfiguration) {
        this(dialect, typeConfiguration, SqlAstNodeRenderingMode.DEFAULT);
    }
    
    public TrimFunction(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqlAstNodeRenderingMode argumentRenderingMode) {
        super("trim", new ArgumentTypesValidator(StandardArgumentsValidators.exactly(3), new FunctionParameterType[] { FunctionParameterType.TRIM_SPEC, FunctionParameterType.STRING, FunctionParameterType.STRING }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.TRIM_SPEC, FunctionParameterType.STRING, FunctionParameterType.STRING));
        this.dialect = dialect;
        this.argumentRenderingMode = argumentRenderingMode;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final TrimSpec specification = ((TrimSpecification)sqlAstArguments.get(0)).getSpecification();
        final SqlAstNode trimCharacter = (SqlAstNode)sqlAstArguments.get(1);
        final boolean isWhitespace = isWhitespace(trimCharacter);
        final Expression sourceExpr = (Expression)sqlAstArguments.get(2);
        final String trim = this.dialect.trimPattern(specification, isWhitespace);
        final List<? extends SqlAstNode> args = isWhitespace ? Collections.singletonList(sourceExpr) : List.of(sourceExpr, trimCharacter);
        new PatternRenderer(trim, this.argumentRenderingMode).render(sqlAppender, args, walker);
    }
    
    private static boolean isWhitespace(final SqlAstNode trimCharacter) {
        if (trimCharacter instanceof Literal) {
            final char literalValue = (char)((Literal)trimCharacter).getLiteralValue();
            return literalValue == ' ';
        }
        assert trimCharacter instanceof SqmParameterInterpretation;
        final JdbcType jdbcType = ((SqmParameterInterpretation)trimCharacter).getExpressionType().getSingleJdbcMapping().getJdbcType();
        if (!SqlTypes.isCharacterType(jdbcType.getJdbcTypeCode())) {
            throw new FunctionArgumentException(String.format("Expected parameter used as trim character to be character typed, instead was [%s]", jdbcType.getFriendlyName()));
        }
        return false;
    }
    
    @Override
    public String getArgumentListSignature() {
        return "([[{leading|trailing|both} ][STRING arg0 ]from] STRING arg1)";
    }
}
