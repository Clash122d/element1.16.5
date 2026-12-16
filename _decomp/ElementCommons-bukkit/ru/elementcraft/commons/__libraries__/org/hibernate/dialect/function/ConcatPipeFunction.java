// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class ConcatPipeFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final PatternRenderer clobPatternRenderer;
    
    public ConcatPipeFunction(final String clobPattern, final TypeConfiguration typeConfiguration) {
        super("concat", StandardArgumentsValidators.min(1), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)), StandardFunctionArgumentTypeResolvers.impliedOrInvariant(typeConfiguration, FunctionParameterType.STRING));
        this.clobPatternRenderer = new PatternRenderer(clobPattern);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        String separator = "(";
        for (int i = 0; i < sqlAstArguments.size(); ++i) {
            final Expression expression = (Expression)sqlAstArguments.get(i);
            final JdbcType jdbcType = expression.getExpressionType().getSingleJdbcMapping().getJdbcType();
            sqlAppender.appendSql(separator);
            switch (jdbcType.getDdlTypeCode()) {
                case 2005:
                case 2011: {
                    this.clobPatternRenderer.render(sqlAppender, Collections.singletonList(expression), walker);
                    break;
                }
                default: {
                    expression.accept(walker);
                    break;
                }
            }
            separator = "||";
        }
        sqlAppender.appendSql(')');
    }
    
    @Override
    public String getSignature(final String name) {
        return "(STRING string0[, STRING string1[, ...]])";
    }
}
