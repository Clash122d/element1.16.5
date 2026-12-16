// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class ChrLiteralEmulation extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public ChrLiteralEmulation(final TypeConfiguration typeConfiguration) {
        super("chr", new ArgumentTypesValidator(StandardArgumentsValidators.composite(StandardArgumentsValidators.exactly(1), new ArgumentsValidator() {
            @Override
            public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
                if (!(arguments.get(0) instanceof SqmLiteral)) {
                    throw new QueryException(String.format(Locale.ROOT, "Emulation of function chr() supports only integer literals, but %s argument given", ((SqmTypedNode)arguments.get(0)).getClass().getName()));
                }
            }
        }), new FunctionParameterType[] { FunctionParameterType.INTEGER }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.CHARACTER)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.INTEGER));
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final QueryLiteral<Number> literal = (QueryLiteral<Number>)arguments.get(0);
        sqlAppender.appendSql('\'');
        sqlAppender.appendSql((char)literal.getLiteralValue().intValue());
        sqlAppender.appendSql('\'');
    }
}
