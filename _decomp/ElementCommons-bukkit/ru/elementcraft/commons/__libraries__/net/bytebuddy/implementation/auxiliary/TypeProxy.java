// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Throw;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Ownership;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TargetType;
import java.lang.reflect.Type;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodAccessorFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class TypeProxy implements AuxiliaryType
{
    public static final String REFLECTION_METHOD = "make";
    public static final String INSTANCE_FIELD = "target";
    private final TypeDescription proxiedType;
    private final Implementation.Target implementationTarget;
    private final InvocationFactory invocationFactory;
    private final boolean ignoreFinalizer;
    private final boolean serializableProxy;
    
    public TypeProxy(final TypeDescription proxiedType, final Implementation.Target implementationTarget, final InvocationFactory invocationFactory, final boolean ignoreFinalizer, final boolean serializableProxy) {
        this.proxiedType = proxiedType;
        this.implementationTarget = implementationTarget;
        this.invocationFactory = invocationFactory;
        this.ignoreFinalizer = ignoreFinalizer;
        this.serializableProxy = serializableProxy;
    }
    
    public String getSuffix() {
        return RandomString.hashOf(this.proxiedType.hashCode()) + (this.ignoreFinalizer ? "I" : "0") + (this.serializableProxy ? "S" : "0");
    }
    
    public DynamicType make(final String auxiliaryTypeName, final ClassFileVersion classFileVersion, final MethodAccessorFactory methodAccessorFactory) {
        return new ByteBuddy(classFileVersion).with(TypeValidation.DISABLED).ignore(this.ignoreFinalizer ? ElementMatchers.isFinalizer() : ElementMatchers.none()).subclass(this.proxiedType).name(auxiliaryTypeName).modifiers(TypeProxy.DEFAULT_TYPE_MODIFIER).implement((Type[])(this.serializableProxy ? new Class[] { Serializable.class } : new Class[0])).method(ElementMatchers.any()).intercept(new MethodCall(methodAccessorFactory)).defineMethod("make", TargetType.class, Ownership.STATIC).intercept(SilentConstruction.INSTANCE).make();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.ignoreFinalizer == ((TypeProxy)o).ignoreFinalizer && this.serializableProxy == ((TypeProxy)o).serializableProxy && this.proxiedType.equals(((TypeProxy)o).proxiedType) && this.implementationTarget.equals(((TypeProxy)o).implementationTarget) && this.invocationFactory.equals(((TypeProxy)o).invocationFactory));
    }
    
    @Override
    public int hashCode() {
        return ((((this.getClass().hashCode() * 31 + this.proxiedType.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + this.invocationFactory.hashCode()) * 31 + (this.ignoreFinalizer ? 1 : 0)) * 31 + (this.serializableProxy ? 1 : 0);
    }
    
    protected enum AbstractMethodErrorThrow implements StackManipulation
    {
        INSTANCE;
        
        private final transient StackManipulation implementation;
        
        private AbstractMethodErrorThrow() {
            final TypeDescription abstractMethodError = TypeDescription.ForLoadedType.of(AbstractMethodError.class);
            final MethodDescription constructor = (MethodDescription)abstractMethodError.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0))).getOnly();
            this.implementation = new Compound(new StackManipulation[] { TypeCreation.of(abstractMethodError), Duplication.SINGLE, MethodInvocation.invoke(constructor), Throw.INSTANCE });
        }
        
        public boolean isValid() {
            return this.implementation.isValid();
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return this.implementation.apply(methodVisitor, implementationContext);
        }
    }
    
    protected enum SilentConstruction implements Implementation
    {
        INSTANCE;
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget.getInstrumentedType());
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Appender implements ByteCodeAppender
        {
            public static final String REFLECTION_FACTORY_INTERNAL_NAME = "sun/reflect/ReflectionFactory";
            public static final String GET_REFLECTION_FACTORY_METHOD_NAME = "getReflectionFactory";
            public static final String GET_REFLECTION_FACTORY_METHOD_DESCRIPTOR = "()Lsun/reflect/ReflectionFactory;";
            public static final String NEW_CONSTRUCTOR_FOR_SERIALIZATION_METHOD_NAME = "newConstructorForSerialization";
            public static final String NEW_CONSTRUCTOR_FOR_SERIALIZATION_METHOD_DESCRIPTOR = "(Ljava/lang/Class;Ljava/lang/reflect/Constructor;)Ljava/lang/reflect/Constructor;";
            public static final String JAVA_LANG_OBJECT_DESCRIPTOR = "Ljava/lang/Object;";
            public static final String JAVA_LANG_OBJECT_INTERNAL_NAME = "java/lang/Object";
            public static final String JAVA_LANG_CONSTRUCTOR_INTERNAL_NAME = "java/lang/reflect/Constructor";
            public static final String NEW_INSTANCE_METHOD_NAME = "newInstance";
            public static final String NEW_INSTANCE_METHOD_DESCRIPTOR = "([Ljava/lang/Object;)Ljava/lang/Object;";
            public static final String JAVA_LANG_CLASS_INTERNAL_NAME = "java/lang/Class";
            public static final String GET_DECLARED_CONSTRUCTOR_METHOD_NAME = "getDeclaredConstructor";
            public static final String GET_DECLARED_CONSTRUCTOR_METHOD_DESCRIPTOR = "([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;";
            private final TypeDescription instrumentedType;
            
            private Appender(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                methodVisitor.visitMethodInsn(184, "sun/reflect/ReflectionFactory", "getReflectionFactory", "()Lsun/reflect/ReflectionFactory;", false);
                methodVisitor.visitLdcInsn(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.instrumentedType.getDescriptor()));
                methodVisitor.visitLdcInsn(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType("Ljava/lang/Object;"));
                methodVisitor.visitInsn(3);
                methodVisitor.visitTypeInsn(189, "java/lang/Class");
                methodVisitor.visitMethodInsn(182, "java/lang/Class", "getDeclaredConstructor", "([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;", false);
                methodVisitor.visitMethodInsn(182, "sun/reflect/ReflectionFactory", "newConstructorForSerialization", "(Ljava/lang/Class;Ljava/lang/reflect/Constructor;)Ljava/lang/reflect/Constructor;", false);
                methodVisitor.visitInsn(3);
                methodVisitor.visitTypeInsn(189, "java/lang/Object");
                methodVisitor.visitMethodInsn(182, "java/lang/reflect/Constructor", "newInstance", "([Ljava/lang/Object;)Ljava/lang/Object;", false);
                methodVisitor.visitTypeInsn(192, this.instrumentedType.getInternalName());
                methodVisitor.visitInsn(176);
                return new Size(4, 0);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Appender)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForSuperMethodByConstructor extends StackManipulation.AbstractBase
    {
        private final TypeDescription proxiedType;
        private final MethodDescription.InDefinedShape constructor;
        private final Implementation.Target implementationTarget;
        private final boolean ignoreFinalizer;
        private final boolean serializableProxy;
        
        public ForSuperMethodByConstructor(final TypeDescription proxiedType, final MethodDescription.InDefinedShape constructor, final Implementation.Target implementationTarget, final boolean ignoreFinalizer, final boolean serializableProxy) {
            this.proxiedType = proxiedType;
            this.constructor = constructor;
            this.implementationTarget = implementationTarget;
            this.ignoreFinalizer = ignoreFinalizer;
            this.serializableProxy = serializableProxy;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            final TypeDescription proxyType = implementationContext.register(new TypeProxy(this.proxiedType, this.implementationTarget, InvocationFactory.Default.SUPER_METHOD, this.ignoreFinalizer, this.serializableProxy));
            final StackManipulation[] constructorValue = new StackManipulation[this.constructor.getParameters().size()];
            int index = 0;
            for (final TypeDescription parameterType : this.constructor.getParameters().asTypeList().asErasures()) {
                constructorValue[index++] = DefaultValue.of(parameterType);
            }
            return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(proxyType), Duplication.SINGLE, new StackManipulation.Compound(constructorValue), MethodInvocation.invoke((MethodDescription.InDefinedShape)proxyType.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(this.constructor.getParameters().asTypeList().asErasures()))).getOnly()), Duplication.SINGLE, MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)proxyType.getDeclaredFields().filter(ElementMatchers.named("target")).getOnly()).write() }).apply(methodVisitor, implementationContext);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.ignoreFinalizer == ((ForSuperMethodByConstructor)o).ignoreFinalizer && this.serializableProxy == ((ForSuperMethodByConstructor)o).serializableProxy && this.proxiedType.equals(((ForSuperMethodByConstructor)o).proxiedType) && this.constructor.equals(((ForSuperMethodByConstructor)o).constructor) && this.implementationTarget.equals(((ForSuperMethodByConstructor)o).implementationTarget));
        }
        
        @Override
        public int hashCode() {
            return ((((this.getClass().hashCode() * 31 + this.proxiedType.hashCode()) * 31 + this.constructor.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + (this.ignoreFinalizer ? 1 : 0)) * 31 + (this.serializableProxy ? 1 : 0);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForSuperMethodByReflectionFactory extends StackManipulation.AbstractBase
    {
        private final TypeDescription proxiedType;
        private final Implementation.Target implementationTarget;
        private final boolean ignoreFinalizer;
        private final boolean serializableProxy;
        
        public ForSuperMethodByReflectionFactory(final TypeDescription proxiedType, final Implementation.Target implementationTarget, final boolean ignoreFinalizer, final boolean serializableProxy) {
            this.proxiedType = proxiedType;
            this.implementationTarget = implementationTarget;
            this.ignoreFinalizer = ignoreFinalizer;
            this.serializableProxy = serializableProxy;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            final TypeDescription proxyType = implementationContext.register(new TypeProxy(this.proxiedType, this.implementationTarget, InvocationFactory.Default.SUPER_METHOD, this.ignoreFinalizer, this.serializableProxy));
            return new StackManipulation.Compound(new StackManipulation[] { MethodInvocation.invoke((MethodDescription.InDefinedShape)proxyType.getDeclaredMethods().filter(ElementMatchers.named("make").and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0))).getOnly()), Duplication.SINGLE, MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)proxyType.getDeclaredFields().filter(ElementMatchers.named("target")).getOnly()).write() }).apply(methodVisitor, implementationContext);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.ignoreFinalizer == ((ForSuperMethodByReflectionFactory)o).ignoreFinalizer && this.serializableProxy == ((ForSuperMethodByReflectionFactory)o).serializableProxy && this.proxiedType.equals(((ForSuperMethodByReflectionFactory)o).proxiedType) && this.implementationTarget.equals(((ForSuperMethodByReflectionFactory)o).implementationTarget));
        }
        
        @Override
        public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.proxiedType.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + (this.ignoreFinalizer ? 1 : 0)) * 31 + (this.serializableProxy ? 1 : 0);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForDefaultMethod extends StackManipulation.AbstractBase
    {
        private final TypeDescription proxiedType;
        private final Implementation.Target implementationTarget;
        private final boolean serializableProxy;
        
        public ForDefaultMethod(final TypeDescription proxiedType, final Implementation.Target implementationTarget, final boolean serializableProxy) {
            this.proxiedType = proxiedType;
            this.implementationTarget = implementationTarget;
            this.serializableProxy = serializableProxy;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            final TypeDescription proxyType = implementationContext.register(new TypeProxy(this.proxiedType, this.implementationTarget, InvocationFactory.Default.DEFAULT_METHOD, true, this.serializableProxy));
            return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(proxyType), Duplication.SINGLE, MethodInvocation.invoke((MethodDescription.InDefinedShape)proxyType.getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()), Duplication.SINGLE, MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)proxyType.getDeclaredFields().filter(ElementMatchers.named("target")).getOnly()).write() }).apply(methodVisitor, implementationContext);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.serializableProxy == ((ForDefaultMethod)o).serializableProxy && this.proxiedType.equals(((ForDefaultMethod)o).proxiedType) && this.implementationTarget.equals(((ForDefaultMethod)o).implementationTarget));
        }
        
        @Override
        public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.proxiedType.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + (this.serializableProxy ? 1 : 0);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class MethodCall implements Implementation
    {
        private final MethodAccessorFactory methodAccessorFactory;
        final /* synthetic */ TypeProxy this$0;
        
        protected MethodCall(final MethodAccessorFactory methodAccessorFactory) {
            this.methodAccessorFactory = methodAccessorFactory;
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType.withField(new FieldDescription.Token("target", 65, TypeProxy.this.implementationTarget.getInstrumentedType().asGenericType()));
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget.getInstrumentedType());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.methodAccessorFactory.equals(((MethodCall)o).methodAccessorFactory) && TypeProxy.this.equals(((MethodCall)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.methodAccessorFactory.hashCode()) * 31 + TypeProxy.this.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Appender implements ByteCodeAppender
        {
            private final StackManipulation fieldLoadingInstruction;
            final /* synthetic */ MethodCall this$1;
            
            protected Appender(final TypeDescription instrumentedType) {
                this.fieldLoadingInstruction = FieldAccess.forField((FieldDescription.InDefinedShape)instrumentedType.getDeclaredFields().filter(ElementMatchers.named("target")).getOnly()).read();
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                final SpecialMethodInvocation specialMethodInvocation = TypeProxy.this.invocationFactory.invoke(TypeProxy.this.implementationTarget, TypeProxy.this.proxiedType, instrumentedMethod);
                final StackManipulation.Size size = (specialMethodInvocation.isValid() ? new AccessorMethodInvocation(instrumentedMethod, specialMethodInvocation) : AbstractMethodErrorThrow.INSTANCE).apply(methodVisitor, implementationContext);
                return new Size(size.getMaximalSize(), instrumentedMethod.getStackSize());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldLoadingInstruction.equals(((Appender)o).fieldLoadingInstruction) && MethodCall.this.equals(((Appender)o).this$1));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.fieldLoadingInstruction.hashCode()) * 31 + MethodCall.this.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class AccessorMethodInvocation implements StackManipulation
            {
                private final MethodDescription instrumentedMethod;
                private final SpecialMethodInvocation specialMethodInvocation;
                final /* synthetic */ Appender this$2;
                
                protected AccessorMethodInvocation(final MethodDescription instrumentedMethod, final SpecialMethodInvocation specialMethodInvocation) {
                    this.instrumentedMethod = instrumentedMethod;
                    this.specialMethodInvocation = specialMethodInvocation;
                }
                
                public boolean isValid() {
                    return this.specialMethodInvocation.isValid();
                }
                
                public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                    final MethodDescription.InDefinedShape proxyMethod = MethodCall.this.methodAccessorFactory.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.DEFAULT);
                    return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), Appender.this.fieldLoadingInstruction, MethodVariableAccess.allArgumentsOf(this.instrumentedMethod).asBridgeOf(proxyMethod), MethodInvocation.invoke(proxyMethod), MethodReturn.of(this.instrumentedMethod.getReturnType()) }).apply(methodVisitor, implementationContext);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedMethod.equals(((AccessorMethodInvocation)o).instrumentedMethod) && this.specialMethodInvocation.equals(((AccessorMethodInvocation)o).specialMethodInvocation) && Appender.this.equals(((AccessorMethodInvocation)o).this$2));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.specialMethodInvocation.hashCode()) * 31 + Appender.this.hashCode();
                }
            }
        }
    }
    
    public interface InvocationFactory
    {
        Implementation.SpecialMethodInvocation invoke(final Implementation.Target p0, final TypeDescription p1, final MethodDescription p2);
        
        public enum Default implements InvocationFactory
        {
            SUPER_METHOD {
                public Implementation.SpecialMethodInvocation invoke(final Implementation.Target implementationTarget, final TypeDescription proxiedType, final MethodDescription instrumentedMethod) {
                    return implementationTarget.invokeDominant(instrumentedMethod.asSignatureToken());
                }
            }, 
            DEFAULT_METHOD {
                public Implementation.SpecialMethodInvocation invoke(final Implementation.Target implementationTarget, final TypeDescription proxiedType, final MethodDescription instrumentedMethod) {
                    return implementationTarget.invokeDefault(instrumentedMethod.asSignatureToken(), proxiedType);
                }
            };
        }
    }
}
