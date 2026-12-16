// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodAccessorFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface Morph {
    boolean serializableProxy() default false;
    
    boolean defaultMethod() default false;
    
    Class<?> defaultTarget() default void.class;
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Morph>
    {
        private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
        private static final MethodDescription.InDefinedShape DEFAULT_METHOD;
        private static final MethodDescription.InDefinedShape DEFAULT_TARGET;
        private final MethodDescription forwardingMethod;
        
        protected Binder(final MethodDescription forwardingMethod) {
            this.forwardingMethod = forwardingMethod;
        }
        
        public static TargetMethodAnnotationDrivenBinder.ParameterBinder<Morph> install(final Class<?> type) {
            return install(TypeDescription.ForLoadedType.of(type));
        }
        
        public static TargetMethodAnnotationDrivenBinder.ParameterBinder<Morph> install(final TypeDescription typeDescription) {
            return new Binder(onlyMethod(typeDescription));
        }
        
        private static MethodDescription onlyMethod(final TypeDescription typeDescription) {
            if (!typeDescription.isInterface()) {
                throw new IllegalArgumentException(typeDescription + " is not an interface");
            }
            if (!typeDescription.getInterfaces().isEmpty()) {
                throw new IllegalArgumentException(typeDescription + " must not extend other interfaces");
            }
            if (!typeDescription.isPublic()) {
                throw new IllegalArgumentException(typeDescription + " is mot public");
            }
            final MethodList<?> methodCandidates = typeDescription.getDeclaredMethods().filter(ElementMatchers.isAbstract());
            if (methodCandidates.size() != 1) {
                throw new IllegalArgumentException(typeDescription + " must declare exactly one abstract method");
            }
            final MethodDescription methodDescription = methodCandidates.getOnly();
            if (!methodDescription.getReturnType().asErasure().represents(Object.class)) {
                throw new IllegalArgumentException(methodDescription + " does not return an Object-type");
            }
            if (methodDescription.getParameters().size() != 1 || !methodDescription.getParameters().get(0).getType().asErasure().represents(Object[].class)) {
                throw new IllegalArgumentException(methodDescription + " does not take a single argument of type Object[]");
            }
            return methodDescription;
        }
        
        public Class<Morph> getHandledType() {
            return Morph.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<Morph> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            if (!target.getType().asErasure().equals(this.forwardingMethod.getDeclaringType())) {
                throw new IllegalStateException("Illegal use of @Morph for " + target + " which was installed for " + this.forwardingMethod.getDeclaringType());
            }
            final TypeDescription typeDescription = annotation.getValue(Binder.DEFAULT_TARGET).resolve((Class<? extends TypeDescription>)TypeDescription.class);
            Implementation.SpecialMethodInvocation specialMethodInvocation;
            if (typeDescription.represents(Void.TYPE) && !annotation.getValue(Binder.DEFAULT_METHOD).resolve((Class<? extends Boolean>)Boolean.class)) {
                specialMethodInvocation = implementationTarget.invokeSuper(source.asSignatureToken()).withCheckedCompatibilityTo(source.asTypeToken());
            }
            else {
                specialMethodInvocation = (typeDescription.represents(Void.TYPE) ? DefaultMethodLocator.Implicit.INSTANCE : new DefaultMethodLocator.Explicit(typeDescription)).resolve(implementationTarget, source);
            }
            return (MethodDelegationBinder.ParameterBinding<?>)(specialMethodInvocation.isValid() ? new MethodDelegationBinder.ParameterBinding.Anonymous(new RedirectionProxy(this.forwardingMethod.getDeclaringType().asErasure(), implementationTarget.getInstrumentedType(), specialMethodInvocation, assigner, annotation.getValue(Binder.SERIALIZABLE_PROXY).resolve((Class<? extends Boolean>)Boolean.class))) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> methodList = TypeDescription.ForLoadedType.of(Morph.class).getDeclaredMethods();
            SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("serializableProxy")).getOnly();
            DEFAULT_METHOD = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("defaultMethod")).getOnly();
            DEFAULT_TARGET = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("defaultTarget")).getOnly();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.forwardingMethod.equals(((Binder)o).forwardingMethod));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.forwardingMethod.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class RedirectionProxy extends StackManipulation.AbstractBase implements AuxiliaryType
        {
            protected static final String FIELD_NAME = "target";
            private final TypeDescription morphingType;
            private final TypeDescription instrumentedType;
            private final Implementation.SpecialMethodInvocation specialMethodInvocation;
            private final Assigner assigner;
            private final boolean serializableProxy;
            
            protected RedirectionProxy(final TypeDescription morphingType, final TypeDescription instrumentedType, final Implementation.SpecialMethodInvocation specialMethodInvocation, final Assigner assigner, final boolean serializableProxy) {
                this.morphingType = morphingType;
                this.instrumentedType = instrumentedType;
                this.specialMethodInvocation = specialMethodInvocation;
                this.assigner = assigner;
                this.serializableProxy = serializableProxy;
            }
            
            public String getSuffix() {
                return RandomString.hashOf(this.morphingType.hashCode()) + (this.serializableProxy ? "S" : "0");
            }
            
            public DynamicType make(final String auxiliaryTypeName, final ClassFileVersion classFileVersion, final MethodAccessorFactory methodAccessorFactory) {
                return new ByteBuddy(classFileVersion).with(TypeValidation.DISABLED).subclass(this.morphingType, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(auxiliaryTypeName).modifiers(RedirectionProxy.DEFAULT_TYPE_MODIFIER).implement((Type[])(this.serializableProxy ? new Class[] { Serializable.class } : new Class[0])).defineConstructor(new ModifierContributor.ForMethod[0]).withParameters(this.specialMethodInvocation.getMethodDescription().isStatic() ? Collections.emptyList() : Collections.singletonList(this.instrumentedType)).intercept(this.specialMethodInvocation.getMethodDescription().isStatic() ? StaticFieldConstructor.INSTANCE : new InstanceFieldConstructor(this.instrumentedType)).method(ElementMatchers.isAbstract().and((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(this.morphingType))).intercept(new MethodCall(methodAccessorFactory.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.DEFAULT), this.assigner)).make();
            }
            
            public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                final TypeDescription forwardingType = implementationContext.register(this);
                return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(forwardingType), Duplication.SINGLE, this.specialMethodInvocation.getMethodDescription().isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), MethodInvocation.invoke((MethodDescription.InDefinedShape)forwardingType.getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()) }).apply(methodVisitor, implementationContext);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.serializableProxy == ((RedirectionProxy)o).serializableProxy && this.morphingType.equals(((RedirectionProxy)o).morphingType) && this.instrumentedType.equals(((RedirectionProxy)o).instrumentedType) && this.specialMethodInvocation.equals(((RedirectionProxy)o).specialMethodInvocation) && this.assigner.equals(((RedirectionProxy)o).assigner));
            }
            
            @Override
            public int hashCode() {
                return ((((this.getClass().hashCode() * 31 + this.morphingType.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.specialMethodInvocation.hashCode()) * 31 + this.assigner.hashCode()) * 31 + (this.serializableProxy ? 1 : 0);
            }
            
            protected enum StaticFieldConstructor implements Implementation
            {
                INSTANCE;
                
                private final MethodDescription objectTypeDefaultConstructor;
                
                private StaticFieldConstructor() {
                    this.objectTypeDefaultConstructor = (MethodDescription)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly();
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ByteCodeAppender appender(final Target implementationTarget) {
                    return new ByteCodeAppender.Simple(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodInvocation.invoke(this.objectTypeDefaultConstructor), MethodReturn.VOID });
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class InstanceFieldConstructor implements Implementation
            {
                private final TypeDescription instrumentedType;
                
                protected InstanceFieldConstructor(final TypeDescription instrumentedType) {
                    this.instrumentedType = instrumentedType;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType.withField(new FieldDescription.Token("target", 18, this.instrumentedType.asGenericType()));
                }
                
                public ByteCodeAppender appender(final Target implementationTarget) {
                    return new Appender(implementationTarget);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((InstanceFieldConstructor)o).instrumentedType));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Appender implements ByteCodeAppender
                {
                    private final FieldDescription fieldDescription;
                    
                    protected Appender(final Target implementationTarget) {
                        this.fieldDescription = (FieldDescription)implementationTarget.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named("target")).getOnly();
                    }
                    
                    public ByteCodeAppender.Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                        final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodInvocation.invoke(StaticFieldConstructor.INSTANCE.objectTypeDefaultConstructor), MethodVariableAccess.allArgumentsOf(instrumentedMethod).prependThisReference(), FieldAccess.forField(this.fieldDescription).write(), MethodReturn.VOID }).apply(methodVisitor, implementationContext);
                        return new ByteCodeAppender.Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Appender)o).fieldDescription));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class MethodCall implements Implementation
            {
                private final MethodDescription accessorMethod;
                private final Assigner assigner;
                
                protected MethodCall(final MethodDescription accessorMethod, final Assigner assigner) {
                    this.accessorMethod = accessorMethod;
                    this.assigner = assigner;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ByteCodeAppender appender(final Target implementationTarget) {
                    return new Appender(implementationTarget);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.accessorMethod.equals(((MethodCall)o).accessorMethod) && this.assigner.equals(((MethodCall)o).assigner));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.accessorMethod.hashCode()) * 31 + this.assigner.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class Appender implements ByteCodeAppender
                {
                    private final TypeDescription typeDescription;
                    final /* synthetic */ MethodCall this$0;
                    
                    protected Appender(final Target implementationTarget) {
                        this.typeDescription = implementationTarget.getInstrumentedType();
                    }
                    
                    public ByteCodeAppender.Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                        final StackManipulation arrayReference = MethodVariableAccess.REFERENCE.loadFrom(1);
                        final StackManipulation[] parameterLoading = new StackManipulation[MethodCall.this.accessorMethod.getParameters().size()];
                        int index = 0;
                        for (final TypeDescription.Generic parameterType : MethodCall.this.accessorMethod.getParameters().asTypeList()) {
                            parameterLoading[index] = new StackManipulation.Compound(new StackManipulation[] { arrayReference, IntegerConstant.forValue(index), ArrayAccess.REFERENCE.load(), MethodCall.this.assigner.assign(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), parameterType, Assigner.Typing.DYNAMIC) });
                            ++index;
                        }
                        final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { MethodCall.this.accessorMethod.isStatic() ? StackManipulation.Trivial.INSTANCE : new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)this.typeDescription.getDeclaredFields().filter(ElementMatchers.named("target")).getOnly()).read() }), new StackManipulation.Compound(parameterLoading), MethodInvocation.invoke(MethodCall.this.accessorMethod), MethodCall.this.assigner.assign(MethodCall.this.accessorMethod.getReturnType(), instrumentedMethod.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.REFERENCE }).apply(methodVisitor, implementationContext);
                        return new ByteCodeAppender.Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Appender)o).typeDescription) && MethodCall.this.equals(((Appender)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + MethodCall.this.hashCode();
                    }
                }
            }
        }
        
        protected interface DefaultMethodLocator
        {
            Implementation.SpecialMethodInvocation resolve(final Implementation.Target p0, final MethodDescription p1);
            
            public enum Implicit implements DefaultMethodLocator
            {
                INSTANCE;
                
                public Implementation.SpecialMethodInvocation resolve(final Implementation.Target implementationTarget, final MethodDescription source) {
                    return implementationTarget.invokeDefault(source.asSignatureToken()).withCheckedCompatibilityTo(source.asTypeToken());
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Explicit implements DefaultMethodLocator
            {
                private final TypeDescription typeDescription;
                
                public Explicit(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public Implementation.SpecialMethodInvocation resolve(final Implementation.Target implementationTarget, final MethodDescription source) {
                    if (!this.typeDescription.isInterface()) {
                        throw new IllegalStateException(source + " method carries default method call parameter on non-interface type");
                    }
                    return implementationTarget.invokeDefault(source.asSignatureToken(), this.typeDescription).withCheckedCompatibilityTo(source.asTypeToken());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Explicit)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
        }
    }
}
