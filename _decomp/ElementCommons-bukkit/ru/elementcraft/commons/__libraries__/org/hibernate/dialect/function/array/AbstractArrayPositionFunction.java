// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public abstract class AbstractArrayPositionFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public AbstractArrayPositionFunction(final TypeConfiguration typeConfiguration) {
        super("array_position", new ArgumentTypesValidator(StandardArgumentsValidators.composite(StandardArgumentsValidators.between(2, 3), ArrayAndElementArgumentValidator.DEFAULT_INSTANCE), new FunctionParameterType[] { FunctionParameterType.ANY, FunctionParameterType.ANY, FunctionParameterType.INTEGER }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.standardBasicTypeForJavaType(Integer.class)), (function, argumentIndex, converter) -> {
            if (argumentIndex == 2) {
                return converter.getCreationContext().getSessionFactory().getTypeConfiguration().standardBasicTypeForJavaType(Integer.class);
            }
            else {
                return ArrayAndElementArgumentTypeResolver.DEFAULT_INSTANCE.resolveFunctionArgumentType(function, argumentIndex, converter);
            }
        });
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(ARRAY array, OBJECT element[, INTEGER startPosition])";
    }
}
