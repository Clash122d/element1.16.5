// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class DerbyLpadEmulation extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public DerbyLpadEmulation(final TypeConfiguration typeConfiguration) {
        super("lpad", new ArgumentTypesValidator(StandardArgumentsValidators.exactly(2), new FunctionParameterType[] { FunctionParameterType.STRING, FunctionParameterType.INTEGER }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.STRING, FunctionParameterType.INTEGER));
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final SqlAstNode string = (SqlAstNode)arguments.get(0);
        final SqlAstNode length = (SqlAstNode)arguments.get(1);
        sqlAppender.appendSql("case when length(");
        walker.render(string, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        sqlAppender.appendSql(")<");
        walker.render(length, SqlAstNodeRenderingMode.DEFAULT);
        sqlAppender.appendSql(" then substr(char('',");
        walker.render(length, SqlAstNodeRenderingMode.INLINE_PARAMETERS);
        sqlAppender.appendSql(")||");
        walker.render(string, SqlAstNodeRenderingMode.DEFAULT);
        sqlAppender.appendSql(",length(");
        walker.render(string, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        sqlAppender.appendSql(")+1) else ");
        walker.render(string, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        sqlAppender.appendSql(" end");
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(STRNG string, INTEGER length)";
    }
}
