// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public abstract class AbstractArrayFillFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public AbstractArrayFillFunction(final boolean list) {
        super("array_fill" + (list ? "_list" : ""), (ArgumentsValidator)new ArgumentTypesValidator(null, new FunctionParameterType[] { FunctionParameterType.NO_UNTYPED, FunctionParameterType.INTEGER }), list ? ArrayViaElementArgumentReturnTypeResolver.VARARGS_LIST_INSTANCE : ArrayViaElementArgumentReturnTypeResolver.VARARGS_INSTANCE, ArrayFillArgumentsValidator.INSTANCE);
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(OBJECT element, INTEGER elementCount)";
    }
    
    private static class ArrayFillArgumentsValidator implements FunctionArgumentTypeResolver
    {
        public static final FunctionArgumentTypeResolver INSTANCE;
        
        @Override
        public MappingModelExpressible<?> resolveFunctionArgumentType(final SqmFunction<?> function, final int argumentIndex, final SqmToSqlAstConverter converter) {
            if (argumentIndex == 0) {
                final MappingModelExpressible<?> impliedReturnType = converter.resolveFunctionImpliedReturnType();
                return (impliedReturnType instanceof BasicPluralType) ? ((BasicPluralType)impliedReturnType).getElementType() : null;
            }
            return converter.getCreationContext().getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(Integer.class);
        }
        
        static {
            INSTANCE = new ArrayFillArgumentsValidator();
        }
    }
}
