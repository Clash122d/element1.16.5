// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class LengthFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final PatternRenderer stringPatternRenderer;
    private final PatternRenderer clobPatternRenderer;
    
    public LengthFunction(final String functionName, final String stringPattern, final String clobPattern, final TypeConfiguration typeConfiguration) {
        super(functionName, new ArgumentTypesValidator(StandardArgumentsValidators.exactly(1), new FunctionParameterType[] { FunctionParameterType.STRING_OR_CLOB }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.STRING));
        this.stringPatternRenderer = new PatternRenderer(stringPattern);
        this.clobPatternRenderer = new PatternRenderer(clobPattern);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression expression = (Expression)sqlAstArguments.get(0);
        final JdbcType jdbcType = expression.getExpressionType().getSingleJdbcMapping().getJdbcType();
        switch (jdbcType.getDdlTypeCode()) {
            case 2005:
            case 2011: {
                this.clobPatternRenderer.render(sqlAppender, sqlAstArguments, walker);
                break;
            }
            default: {
                this.stringPatternRenderer.render(sqlAppender, sqlAstArguments, walker);
                break;
            }
        }
    }
}
