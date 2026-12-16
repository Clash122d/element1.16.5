// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Handle;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.JavaConstantValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public enum MethodInvocation
{
    VIRTUAL(182, 5, 182, 5), 
    INTERFACE(185, 9, 185, 9), 
    STATIC(184, 6, 184, 6), 
    SPECIAL(183, 7, 183, 7), 
    SPECIAL_CONSTRUCTOR(183, 8, 183, 8), 
    VIRTUAL_PRIVATE(182, 5, 183, 7), 
    INTERFACE_PRIVATE(185, 9, 183, 7);
    
    private final int opcode;
    private final int handle;
    private final int legacyOpcode;
    private final int legacyHandle;
    
    private MethodInvocation(final int opcode, final int handle, final int legacyOpcode, final int legacyHandle) {
        this.opcode = opcode;
        this.handle = handle;
        this.legacyOpcode = legacyOpcode;
        this.legacyHandle = legacyHandle;
    }
    
    public static WithImplicitInvocationTargetType invoke(final MethodDescription.InDefinedShape methodDescription) {
        if (methodDescription.isTypeInitializer()) {
            return IllegalInvocation.INSTANCE;
        }
        if (methodDescription.isStatic()) {
            return MethodInvocation.STATIC.new Invocation(methodDescription);
        }
        if (methodDescription.isConstructor()) {
            return MethodInvocation.SPECIAL_CONSTRUCTOR.new Invocation(methodDescription);
        }
        if (methodDescription.isPrivate()) {
            final MethodInvocation this$0 = methodDescription.getDeclaringType().isInterface() ? MethodInvocation.INTERFACE_PRIVATE : MethodInvocation.VIRTUAL_PRIVATE;
            this$0.getClass();
            return this$0.new Invocation(methodDescription);
        }
        if (methodDescription.getDeclaringType().isInterface()) {
            return MethodInvocation.INTERFACE.new Invocation(methodDescription);
        }
        return MethodInvocation.VIRTUAL.new Invocation(methodDescription);
    }
    
    public static WithImplicitInvocationTargetType invoke(final MethodDescription methodDescription) {
        final MethodDescription.InDefinedShape declaredMethod = ((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)methodDescription).asDefined();
        return declaredMethod.getReturnType().asErasure().equals(methodDescription.getReturnType().asErasure()) ? invoke(declaredMethod) : OfGenericMethod.of(methodDescription, invoke(declaredMethod));
    }
    
    public static StackManipulation lookup() {
        return invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("lookup", 9, JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType())));
    }
    
    protected enum IllegalInvocation implements WithImplicitInvocationTargetType
    {
        INSTANCE;
        
        public StackManipulation virtual(final TypeDescription invocationTarget) {
            return StackManipulation.Illegal.INSTANCE;
        }
        
        public StackManipulation special(final TypeDescription invocationTarget) {
            return StackManipulation.Illegal.INSTANCE;
        }
        
        public StackManipulation dynamic(final String methodName, final TypeDescription returnType, final List<? extends TypeDescription> methodType, final List<? extends JavaConstant> arguments) {
            return StackManipulation.Illegal.INSTANCE;
        }
        
        public StackManipulation onHandle(final HandleType type) {
            return StackManipulation.Illegal.INSTANCE;
        }
        
        public boolean isValid() {
            return false;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return StackManipulation.Illegal.INSTANCE.apply(methodVisitor, implementationContext);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class OfGenericMethod implements WithImplicitInvocationTargetType
    {
        private final TypeDescription targetType;
        private final WithImplicitInvocationTargetType invocation;
        
        protected OfGenericMethod(final TypeDescription targetType, final WithImplicitInvocationTargetType invocation) {
            this.targetType = targetType;
            this.invocation = invocation;
        }
        
        protected static WithImplicitInvocationTargetType of(final MethodDescription methodDescription, final WithImplicitInvocationTargetType invocation) {
            return new OfGenericMethod(methodDescription.getReturnType().asErasure(), invocation);
        }
        
        public StackManipulation virtual(final TypeDescription invocationTarget) {
            return new StackManipulation.Compound(new StackManipulation[] { this.invocation.virtual(invocationTarget), TypeCasting.to(this.targetType) });
        }
        
        public StackManipulation special(final TypeDescription invocationTarget) {
            return new StackManipulation.Compound(new StackManipulation[] { this.invocation.special(invocationTarget), TypeCasting.to(this.targetType) });
        }
        
        public StackManipulation dynamic(final String methodName, final TypeDescription returnType, final List<? extends TypeDescription> methodType, final List<? extends JavaConstant> arguments) {
            return this.invocation.dynamic(methodName, returnType, methodType, arguments);
        }
        
        public StackManipulation onHandle(final HandleType type) {
            return new StackManipulation.Compound(new StackManipulation[] { this.invocation.onHandle(type), TypeCasting.to(this.targetType) });
        }
        
        public boolean isValid() {
            return this.invocation.isValid();
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return new StackManipulation.Compound(new StackManipulation[] { this.invocation, TypeCasting.to(this.targetType) }).apply(methodVisitor, implementationContext);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.targetType.equals(((OfGenericMethod)o).targetType) && this.invocation.equals(((OfGenericMethod)o).invocation));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.invocation.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class Invocation extends StackManipulation.AbstractBase implements WithImplicitInvocationTargetType
    {
        private final TypeDescription typeDescription;
        private final MethodDescription.InDefinedShape methodDescription;
        final /* synthetic */ MethodInvocation this$0;
        
        protected Invocation(final MethodInvocation this$0, final MethodDescription.InDefinedShape methodDescription) {
            this(this$0, methodDescription, methodDescription.getDeclaringType());
        }
        
        protected Invocation(final MethodDescription.InDefinedShape methodDescription, final TypeDescription typeDescription) {
            this.typeDescription = typeDescription;
            this.methodDescription = methodDescription;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitMethodInsn((MethodInvocation.this.opcode == MethodInvocation.this.legacyOpcode || implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V11)) ? MethodInvocation.this.opcode : MethodInvocation.this.legacyOpcode, this.typeDescription.getInternalName(), this.methodDescription.getInternalName(), this.methodDescription.getDescriptor(), this.typeDescription.isInterface());
            final int parameterSize = this.methodDescription.getStackSize();
            final int returnValueSize = this.methodDescription.getReturnType().getStackSize().getSize();
            return new StackManipulation.Size(returnValueSize - parameterSize, Math.max(0, returnValueSize - parameterSize));
        }
        
        public StackManipulation virtual(final TypeDescription invocationTarget) {
            if (this.methodDescription.isConstructor() || this.methodDescription.isStatic()) {
                return StackManipulation.Illegal.INSTANCE;
            }
            if (this.methodDescription.isPrivate()) {
                return this.methodDescription.getDeclaringType().equals(invocationTarget) ? this : StackManipulation.Illegal.INSTANCE;
            }
            if (invocationTarget.isInterface()) {
                return this.methodDescription.getDeclaringType().represents(Object.class) ? this : MethodInvocation.INTERFACE.new Invocation(this.methodDescription, invocationTarget);
            }
            return MethodInvocation.VIRTUAL.new Invocation(this.methodDescription, invocationTarget);
        }
        
        public StackManipulation special(final TypeDescription invocationTarget) {
            return this.methodDescription.isSpecializableFor(invocationTarget) ? MethodInvocation.SPECIAL.new Invocation(this.methodDescription, invocationTarget) : StackManipulation.Illegal.INSTANCE;
        }
        
        public StackManipulation dynamic(final String methodName, final TypeDescription returnType, final List<? extends TypeDescription> methodType, final List<? extends JavaConstant> arguments) {
            return this.methodDescription.isInvokeBootstrap(TypeList.Explicit.of(arguments)) ? new DynamicInvocation(methodName, returnType, (List<? extends TypeDescription>)new TypeList.Explicit(methodType), ((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)this.methodDescription).asDefined(), arguments) : StackManipulation.Illegal.INSTANCE;
        }
        
        public StackManipulation onHandle(final HandleType type) {
            return new HandleInvocation(this.methodDescription, type);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && MethodInvocation.this.equals(((Invocation)o).this$0) && this.typeDescription.equals(((Invocation)o).typeDescription) && this.methodDescription.equals(((Invocation)o).methodDescription));
        }
        
        @Override
        public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + MethodInvocation.this.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class DynamicInvocation extends StackManipulation.AbstractBase
    {
        private final String methodName;
        private final TypeDescription returnType;
        private final List<? extends TypeDescription> parameterTypes;
        private final MethodDescription.InDefinedShape bootstrapMethod;
        private final List<? extends JavaConstant> arguments;
        final /* synthetic */ MethodInvocation this$0;
        
        public DynamicInvocation(final String methodName, final TypeDescription returnType, final List<? extends TypeDescription> parameterTypes, final MethodDescription.InDefinedShape bootstrapMethod, final List<? extends JavaConstant> arguments) {
            this.methodName = methodName;
            this.returnType = returnType;
            this.parameterTypes = parameterTypes;
            this.bootstrapMethod = bootstrapMethod;
            this.arguments = arguments;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            final StringBuilder stringBuilder = new StringBuilder("(");
            for (final TypeDescription parameterType : this.parameterTypes) {
                stringBuilder.append(parameterType.getDescriptor());
            }
            final String methodDescriptor = stringBuilder.append(')').append(this.returnType.getDescriptor()).toString();
            final Object[] constant = new Object[this.arguments.size()];
            int index = 0;
            for (final JavaConstant argument : this.arguments) {
                constant[index++] = argument.accept((JavaConstant.Visitor<Object>)JavaConstantValue.Visitor.INSTANCE);
            }
            methodVisitor.visitInvokeDynamicInsn(this.methodName, methodDescriptor, new Handle((MethodInvocation.this.handle == MethodInvocation.this.legacyHandle || implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V11)) ? MethodInvocation.this.handle : MethodInvocation.this.legacyHandle, this.bootstrapMethod.getDeclaringType().getInternalName(), this.bootstrapMethod.getInternalName(), this.bootstrapMethod.getDescriptor(), this.bootstrapMethod.getDeclaringType().isInterface()), constant);
            final int stackSize = this.returnType.getStackSize().getSize() - StackSize.of(this.parameterTypes);
            return new StackManipulation.Size(stackSize, Math.max(stackSize, 0));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && MethodInvocation.this.equals(((DynamicInvocation)o).this$0) && this.methodName.equals(((DynamicInvocation)o).methodName) && this.returnType.equals(((DynamicInvocation)o).returnType) && this.parameterTypes.equals(((DynamicInvocation)o).parameterTypes) && this.bootstrapMethod.equals(((DynamicInvocation)o).bootstrapMethod) && this.arguments.equals(((DynamicInvocation)o).arguments));
        }
        
        @Override
        public int hashCode() {
            return (((((this.getClass().hashCode() * 31 + this.methodName.hashCode()) * 31 + this.returnType.hashCode()) * 31 + this.parameterTypes.hashCode()) * 31 + this.bootstrapMethod.hashCode()) * 31 + this.arguments.hashCode()) * 31 + MethodInvocation.this.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class HandleInvocation extends StackManipulation.AbstractBase
    {
        private static final String METHOD_HANDLE = "java/lang/invoke/MethodHandle";
        private final MethodDescription.InDefinedShape methodDescription;
        private final HandleType type;
        
        protected HandleInvocation(final MethodDescription.InDefinedShape methodDescription, final HandleType type) {
            this.methodDescription = methodDescription;
            this.type = type;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodHandle", this.type.getMethodName(), (this.methodDescription.isStatic() || this.methodDescription.isConstructor()) ? this.methodDescription.getDescriptor() : ("(" + this.methodDescription.getDeclaringType().getDescriptor() + this.methodDescription.getDescriptor().substring(1)), false);
            final int parameterSize = 1 + this.methodDescription.getStackSize();
            final int returnValueSize = this.methodDescription.getReturnType().getStackSize().getSize();
            return new StackManipulation.Size(returnValueSize - parameterSize, Math.max(0, returnValueSize - parameterSize));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((HandleInvocation)o).type) && this.methodDescription.equals(((HandleInvocation)o).methodDescription));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.type.hashCode();
        }
    }
    
    public enum HandleType
    {
        EXACT("invokeExact"), 
        REGULAR("invoke");
        
        private final String methodName;
        
        private HandleType(final String methodName) {
            this.methodName = methodName;
        }
        
        protected String getMethodName() {
            return this.methodName;
        }
    }
    
    public interface WithImplicitInvocationTargetType extends StackManipulation
    {
        StackManipulation virtual(final TypeDescription p0);
        
        StackManipulation special(final TypeDescription p0);
        
        StackManipulation dynamic(final String p0, final TypeDescription p1, final List<? extends TypeDescription> p2, final List<? extends JavaConstant> p3);
        
        StackManipulation onHandle(final HandleType p0);
    }
}
