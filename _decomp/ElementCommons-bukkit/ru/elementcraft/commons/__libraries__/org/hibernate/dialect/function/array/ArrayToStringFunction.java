// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class ArrayToStringFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public ArrayToStringFunction(final TypeConfiguration typeConfiguration) {
        super("array_to_string", FunctionKind.NORMAL, StandardArgumentsValidators.composite(new ArgumentTypesValidator(StandardArgumentsValidators.between(2, 3), new FunctionParameterType[] { FunctionParameterType.ANY, FunctionParameterType.STRING, FunctionParameterType.ANY }), new ArrayAndElementArgumentValidator(0, new int[] { 2 })), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)), StandardFunctionArgumentTypeResolvers.composite(new ArrayAndElementArgumentTypeResolver(0, new int[] { 2 }), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.ANY, FunctionParameterType.STRING)));
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        sqlAppender.appendSql("array_to_string(");
        ((SqlAstNode)sqlAstArguments.get(0)).accept(walker);
        sqlAppender.appendSql(',');
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        if (sqlAstArguments.size() > 2) {
            sqlAppender.appendSql(',');
            ((SqlAstNode)sqlAstArguments.get(2)).accept(walker);
        }
        sqlAppender.appendSql(')');
    }
}
