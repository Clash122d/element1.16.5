// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;

public class MultipatternSqmFunctionDescriptor extends AbstractSqmFunctionDescriptor
{
    private SqmFunctionDescriptor[] functions;
    private String argumentListSignature;
    
    private static int first(final SqmFunctionDescriptor[] functions) {
        for (int i = 0; i < functions.length; ++i) {
            if (functions[i] != null) {
                return i;
            }
        }
        throw new IllegalArgumentException("no functions");
    }
    
    private static int last(final SqmFunctionDescriptor[] functions) {
        return functions.length - 1;
    }
    
    public MultipatternSqmFunctionDescriptor(final String name, final SqmFunctionDescriptor[] functions, final BasicType<?> type, final TypeConfiguration typeConfiguration, final FunctionParameterType... parameterTypes) {
        super(name, new ArgumentTypesValidator(StandardArgumentsValidators.between(first(functions), last(functions)), parameterTypes), StandardFunctionReturnTypeResolvers.invariant(type), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, parameterTypes));
        this.functions = functions;
    }
    
    public MultipatternSqmFunctionDescriptor(final String name, final SqmFunctionDescriptor[] functions, final TypeConfiguration typeConfiguration, final FunctionParameterType... parameterTypes) {
        super(name, new ArgumentTypesValidator(StandardArgumentsValidators.between(first(functions), last(functions)), parameterTypes), StandardFunctionReturnTypeResolvers.useArgType(1), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, parameterTypes));
        this.functions = functions;
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return this.functions[arguments.size()].generateSqmExpression(arguments, impliedResultType, queryEngine);
    }
    
    @Override
    public String getArgumentListSignature() {
        return (this.argumentListSignature == null) ? super.getArgumentListSignature() : this.argumentListSignature;
    }
    
    public void setArgumentListSignature(final String argumentListSignature) {
        this.argumentListSignature = argumentListSignature;
    }
    
    public SqmFunctionDescriptor getFunction(final int argumentCount) {
        return this.functions[argumentCount];
    }
}
