// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.PatternBasedSqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;

public class PatternFunctionDescriptorBuilder
{
    private final SqmFunctionRegistry registry;
    private final String registrationKey;
    private final FunctionKind functionKind;
    private final String pattern;
    private String argumentListSignature;
    private ArgumentsValidator argumentsValidator;
    private FunctionReturnTypeResolver returnTypeResolver;
    private FunctionArgumentTypeResolver argumentTypeResolver;
    private SqlAstNodeRenderingMode argumentRenderingMode;
    
    public PatternFunctionDescriptorBuilder(final SqmFunctionRegistry registry, final String registrationKey, final FunctionKind functionKind, final String pattern) {
        this.argumentRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
        this.registry = registry;
        this.registrationKey = registrationKey;
        this.functionKind = functionKind;
        this.pattern = pattern;
    }
    
    public PatternFunctionDescriptorBuilder setArgumentsValidator(final ArgumentsValidator argumentsValidator) {
        this.argumentsValidator = argumentsValidator;
        return this;
    }
    
    public PatternFunctionDescriptorBuilder setArgumentTypeResolver(final FunctionArgumentTypeResolver argumentTypeResolver) {
        this.argumentTypeResolver = argumentTypeResolver;
        return this;
    }
    
    public PatternFunctionDescriptorBuilder setParameterTypes(final FunctionParameterType... types) {
        this.setArgumentsValidator(new ArgumentTypesValidator(this.argumentsValidator, types));
        this.setArgumentTypeResolver(StandardFunctionArgumentTypeResolvers.invariant(types));
        return this;
    }
    
    public PatternFunctionDescriptorBuilder setMinArgumentCount(final int min) {
        return this.setArgumentsValidator(StandardArgumentsValidators.min(min));
    }
    
    public PatternFunctionDescriptorBuilder setExactArgumentCount(final int exactArgumentCount) {
        return this.setArgumentsValidator(StandardArgumentsValidators.exactly(exactArgumentCount));
    }
    
    public PatternFunctionDescriptorBuilder setReturnTypeResolver(final FunctionReturnTypeResolver returnTypeResolver) {
        this.returnTypeResolver = returnTypeResolver;
        return this;
    }
    
    public PatternFunctionDescriptorBuilder setInvariantType(final BasicType<?> invariantType) {
        this.setReturnTypeResolver(StandardFunctionReturnTypeResolvers.invariant(invariantType));
        return this;
    }
    
    public PatternFunctionDescriptorBuilder setArgumentListSignature(final String argumentListSignature) {
        this.argumentListSignature = argumentListSignature;
        return this;
    }
    
    public PatternFunctionDescriptorBuilder setArgumentRenderingMode(final SqlAstNodeRenderingMode argumentRenderingMode) {
        this.argumentRenderingMode = argumentRenderingMode;
        return this;
    }
    
    public SqmFunctionDescriptor register() {
        return this.registry.register(this.registrationKey, this.descriptor());
    }
    
    public SqmFunctionDescriptor descriptor() {
        return new PatternBasedSqmFunctionDescriptor(new PatternRenderer(this.pattern, this.argumentRenderingMode), this.argumentsValidator, this.returnTypeResolver, this.argumentTypeResolver, this.registrationKey, this.functionKind, this.argumentListSignature);
    }
}
