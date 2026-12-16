// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.NamedSqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;

public class NamedFunctionDescriptorBuilder
{
    private final SqmFunctionRegistry registry;
    private final String registrationKey;
    private final FunctionKind functionKind;
    private final String functionName;
    private ArgumentsValidator argumentsValidator;
    private FunctionReturnTypeResolver returnTypeResolver;
    private FunctionArgumentTypeResolver argumentTypeResolver;
    private boolean useParenthesesWhenNoArgs;
    private String argumentListSignature;
    private SqlAstNodeRenderingMode argumentRenderingMode;
    
    public NamedFunctionDescriptorBuilder(final SqmFunctionRegistry registry, final String registrationKey, final FunctionKind functionKind, final String functionName) {
        this.useParenthesesWhenNoArgs = true;
        this.argumentRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
        this.registry = registry;
        this.registrationKey = registrationKey;
        this.functionKind = functionKind;
        this.functionName = functionName;
    }
    
    public NamedFunctionDescriptorBuilder setArgumentsValidator(final ArgumentsValidator argumentsValidator) {
        this.argumentsValidator = argumentsValidator;
        return this;
    }
    
    public NamedFunctionDescriptorBuilder setArgumentTypeResolver(final FunctionArgumentTypeResolver argumentTypeResolver) {
        this.argumentTypeResolver = argumentTypeResolver;
        return this;
    }
    
    public NamedFunctionDescriptorBuilder setArgumentCountBetween(final int min, final int max) {
        return this.setArgumentsValidator(StandardArgumentsValidators.between(min, max));
    }
    
    public NamedFunctionDescriptorBuilder setExactArgumentCount(final int exactArgumentCount) {
        return this.setArgumentsValidator(StandardArgumentsValidators.exactly(exactArgumentCount));
    }
    
    public NamedFunctionDescriptorBuilder setMinArgumentCount(final int min) {
        return this.setArgumentsValidator(StandardArgumentsValidators.min(min));
    }
    
    public NamedFunctionDescriptorBuilder setReturnTypeResolver(final FunctionReturnTypeResolver returnTypeResolver) {
        this.returnTypeResolver = returnTypeResolver;
        return this;
    }
    
    public NamedFunctionDescriptorBuilder setInvariantType(final BasicType<?> invariantType) {
        this.setReturnTypeResolver(StandardFunctionReturnTypeResolvers.invariant(invariantType));
        return this;
    }
    
    public NamedFunctionDescriptorBuilder setParameterTypes(final FunctionParameterType... types) {
        this.setArgumentsValidator(new ArgumentTypesValidator(this.argumentsValidator, types));
        this.setArgumentTypeResolver(StandardFunctionArgumentTypeResolvers.invariant(types));
        return this;
    }
    
    public NamedFunctionDescriptorBuilder setUseParenthesesWhenNoArgs(final boolean useParenthesesWhenNoArgs) {
        this.useParenthesesWhenNoArgs = useParenthesesWhenNoArgs;
        return this;
    }
    
    public NamedFunctionDescriptorBuilder setArgumentListSignature(final String argumentListSignature) {
        this.argumentListSignature = argumentListSignature;
        return this;
    }
    
    public NamedFunctionDescriptorBuilder setArgumentRenderingMode(final SqlAstNodeRenderingMode argumentRenderingMode) {
        this.argumentRenderingMode = argumentRenderingMode;
        return this;
    }
    
    public SqmFunctionDescriptor register() {
        return this.registry.register(this.registrationKey, this.descriptor());
    }
    
    public SqmFunctionDescriptor descriptor() {
        return new NamedSqmFunctionDescriptor(this.functionName, this.useParenthesesWhenNoArgs, this.argumentsValidator, this.returnTypeResolver, this.argumentTypeResolver, this.registrationKey, this.functionKind, this.argumentListSignature, this.argumentRenderingMode);
    }
}
