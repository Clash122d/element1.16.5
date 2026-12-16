// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.ExceptionMethod;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodAccessorFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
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
public @interface FieldProxy {
    boolean serializableProxy() default false;
    
    String value() default "";
    
    Class<?> declaringType() default void.class;
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Binder extends TargetMethodAnnotationDrivenBinder.ParameterBinder.ForFieldBinding<FieldProxy>
    {
        private static final MethodDescription.InDefinedShape DECLARING_TYPE;
        private static final MethodDescription.InDefinedShape FIELD_NAME;
        private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
        private final FieldResolver.Factory fieldResolverFactory;
        
        public static TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldProxy> install(final Class<?> type) {
            return install(TypeDescription.ForLoadedType.of(type));
        }
        
        public static TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldProxy> install(final TypeDescription typeDescription) {
            if (!typeDescription.isInterface()) {
                throw new IllegalArgumentException(typeDescription + " is not an interface");
            }
            if (!typeDescription.getInterfaces().isEmpty()) {
                throw new IllegalArgumentException(typeDescription + " must not extend other interfaces");
            }
            if (!typeDescription.isPublic()) {
                throw new IllegalArgumentException(typeDescription + " is not public");
            }
            final MethodList<MethodDescription.InDefinedShape> methodCandidates = typeDescription.getDeclaredMethods().filter(ElementMatchers.isAbstract());
            if (methodCandidates.size() != 2) {
                throw new IllegalArgumentException(typeDescription + " does not declare exactly two non-abstract methods");
            }
            final MethodList<MethodDescription.InDefinedShape> getterCandidates = methodCandidates.filter(ElementMatchers.isGetter(Object.class));
            if (getterCandidates.size() != 1) {
                throw new IllegalArgumentException(typeDescription + " does not declare a getter with an Object type");
            }
            final MethodList<MethodDescription.InDefinedShape> setterCandidates = methodCandidates.filter(ElementMatchers.isSetter(Object.class));
            if (setterCandidates.size() != 1) {
                throw new IllegalArgumentException(typeDescription + " does not declare a setter with an Object type");
            }
            return new Binder(typeDescription, getterCandidates.getOnly(), setterCandidates.getOnly());
        }
        
        public static TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldProxy> install(final Class<?> getterType, final Class<?> setterType) {
            return install(TypeDescription.ForLoadedType.of(getterType), TypeDescription.ForLoadedType.of(setterType));
        }
        
        public static TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldProxy> install(final TypeDescription getterType, final TypeDescription setterType) {
            final MethodDescription.InDefinedShape getterMethod = onlyMethod(getterType);
            if (!getterMethod.getReturnType().asErasure().represents(Object.class)) {
                throw new IllegalArgumentException(getterMethod + " must take a single Object-typed parameter");
            }
            if (getterMethod.getParameters().size() != 0) {
                throw new IllegalArgumentException(getterMethod + " must not declare parameters");
            }
            final MethodDescription.InDefinedShape setterMethod = onlyMethod(setterType);
            if (!setterMethod.getReturnType().asErasure().represents(Void.TYPE)) {
                throw new IllegalArgumentException(setterMethod + " must return void");
            }
            if (setterMethod.getParameters().size() != 1 || !setterMethod.getParameters().get(0).getType().asErasure().represents(Object.class)) {
                throw new IllegalArgumentException(setterMethod + " must declare a single Object-typed parameters");
            }
            return new Binder(getterMethod, setterMethod);
        }
        
        private static MethodDescription.InDefinedShape onlyMethod(final TypeDescription typeDescription) {
            if (!typeDescription.isInterface()) {
                throw new IllegalArgumentException(typeDescription + " is not an interface");
            }
            if (!typeDescription.getInterfaces().isEmpty()) {
                throw new IllegalArgumentException(typeDescription + " must not extend other interfaces");
            }
            if (!typeDescription.isPublic()) {
                throw new IllegalArgumentException(typeDescription + " is not public");
            }
            final MethodList<MethodDescription.InDefinedShape> methodCandidates = typeDescription.getDeclaredMethods().filter(ElementMatchers.isAbstract());
            if (methodCandidates.size() != 1) {
                throw new IllegalArgumentException(typeDescription + " must declare exactly one abstract method");
            }
            return methodCandidates.getOnly();
        }
        
        protected Binder(final MethodDescription.InDefinedShape getterMethod, final MethodDescription.InDefinedShape setterMethod) {
            this(new FieldResolver.Factory.Simplex(getterMethod, setterMethod));
        }
        
        protected Binder(final TypeDescription proxyType, final MethodDescription.InDefinedShape getterMethod, final MethodDescription.InDefinedShape setterMethod) {
            this(new FieldResolver.Factory.Duplex(proxyType, getterMethod, setterMethod));
        }
        
        protected Binder(final FieldResolver.Factory fieldResolverFactory) {
            this.fieldResolverFactory = fieldResolverFactory;
        }
        
        public Class<FieldProxy> getHandledType() {
            return FieldProxy.class;
        }
        
        @Override
        protected String fieldName(final AnnotationDescription.Loadable<FieldProxy> annotation) {
            return annotation.getValue(Binder.FIELD_NAME).resolve((Class<? extends String>)String.class);
        }
        
        @Override
        protected TypeDescription declaringType(final AnnotationDescription.Loadable<FieldProxy> annotation) {
            return annotation.getValue(Binder.DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
        }
        
        @Override
        protected MethodDelegationBinder.ParameterBinding<?> bind(final FieldDescription fieldDescription, final AnnotationDescription.Loadable<FieldProxy> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner) {
            final FieldResolver fieldResolver = this.fieldResolverFactory.resolve(target.getType().asErasure(), fieldDescription);
            if (fieldResolver.isResolved()) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(new AccessorProxy(fieldDescription, implementationTarget.getInstrumentedType(), fieldResolver, assigner, annotation.getValue(Binder.SERIALIZABLE_PROXY).resolve((Class<? extends Boolean>)Boolean.class)));
            }
            return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> methodList = TypeDescription.ForLoadedType.of(FieldProxy.class).getDeclaredMethods();
            DECLARING_TYPE = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("declaringType")).getOnly();
            FIELD_NAME = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("value")).getOnly();
            SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("serializableProxy")).getOnly();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.fieldResolverFactory.equals(((Binder)o).fieldResolverFactory));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldResolverFactory.hashCode();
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
                return instrumentedType.withField(new FieldDescription.Token("instance", 18, this.instrumentedType.asGenericType()));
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
                    this.fieldDescription = (FieldDescription)implementationTarget.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named("instance")).getOnly();
                }
                
                public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                    final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodInvocation.invoke(StaticFieldConstructor.INSTANCE.objectTypeDefaultConstructor), MethodVariableAccess.allArgumentsOf(((ByteCodeElement.TypeDependant<MethodDescription, S>)instrumentedMethod).asDefined()).prependThisReference(), FieldAccess.forField(this.fieldDescription).write(), MethodReturn.VOID }).apply(methodVisitor, implementationContext);
                    return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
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
        protected static class FieldGetter implements Implementation
        {
            private final FieldDescription fieldDescription;
            private final Assigner assigner;
            private final MethodAccessorFactory methodAccessorFactory;
            
            protected FieldGetter(final FieldDescription fieldDescription, final Assigner assigner, final MethodAccessorFactory methodAccessorFactory) {
                this.fieldDescription = fieldDescription;
                this.assigner = assigner;
                this.methodAccessorFactory = methodAccessorFactory;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public ByteCodeAppender appender(final Target implementationTarget) {
                return new Appender(implementationTarget);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((FieldGetter)o).fieldDescription) && this.assigner.equals(((FieldGetter)o).assigner) && this.methodAccessorFactory.equals(((FieldGetter)o).methodAccessorFactory));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.methodAccessorFactory.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class Appender implements ByteCodeAppender
            {
                private final TypeDescription typeDescription;
                final /* synthetic */ FieldGetter this$0;
                
                protected Appender(final Target implementationTarget) {
                    this.typeDescription = implementationTarget.getInstrumentedType();
                }
                
                public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                    final MethodDescription getterMethod = FieldGetter.this.methodAccessorFactory.registerGetterFor(FieldGetter.this.fieldDescription, MethodAccessorFactory.AccessType.DEFAULT);
                    final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { FieldGetter.this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)this.typeDescription.getDeclaredFields().filter(ElementMatchers.named("instance")).getOnly()).read() }), MethodInvocation.invoke(getterMethod), FieldGetter.this.assigner.assign(getterMethod.getReturnType(), instrumentedMethod.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.of(instrumentedMethod.getReturnType().asErasure()) }).apply(methodVisitor, implementationContext);
                    return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Appender)o).typeDescription) && FieldGetter.this.equals(((Appender)o).this$0));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + FieldGetter.this.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class FieldSetter implements Implementation
        {
            private final FieldDescription fieldDescription;
            private final Assigner assigner;
            private final MethodAccessorFactory methodAccessorFactory;
            
            protected FieldSetter(final FieldDescription fieldDescription, final Assigner assigner, final MethodAccessorFactory methodAccessorFactory) {
                this.fieldDescription = fieldDescription;
                this.assigner = assigner;
                this.methodAccessorFactory = methodAccessorFactory;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public ByteCodeAppender appender(final Target implementationTarget) {
                return new Appender(implementationTarget);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((FieldSetter)o).fieldDescription) && this.assigner.equals(((FieldSetter)o).assigner) && this.methodAccessorFactory.equals(((FieldSetter)o).methodAccessorFactory));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.methodAccessorFactory.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class Appender implements ByteCodeAppender
            {
                private final TypeDescription typeDescription;
                final /* synthetic */ FieldSetter this$0;
                
                protected Appender(final Target implementationTarget) {
                    this.typeDescription = implementationTarget.getInstrumentedType();
                }
                
                public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                    final TypeDescription.Generic parameterType = instrumentedMethod.getParameters().get(0).getType();
                    final MethodDescription setterMethod = FieldSetter.this.methodAccessorFactory.registerSetterFor(FieldSetter.this.fieldDescription, MethodAccessorFactory.AccessType.DEFAULT);
                    final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { FieldSetter.this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)this.typeDescription.getDeclaredFields().filter(ElementMatchers.named("instance")).getOnly()).read() }), MethodVariableAccess.of(parameterType).loadFrom(1), FieldSetter.this.assigner.assign(parameterType, setterMethod.getParameters().get(0).getType(), Assigner.Typing.DYNAMIC), MethodInvocation.invoke(setterMethod), MethodReturn.VOID }).apply(methodVisitor, implementationContext);
                    return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Appender)o).typeDescription) && FieldSetter.this.equals(((Appender)o).this$0));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + FieldSetter.this.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected static class AccessorProxy extends StackManipulation.AbstractBase implements AuxiliaryType
        {
            protected static final String FIELD_NAME = "instance";
            private final FieldDescription fieldDescription;
            private final TypeDescription instrumentedType;
            private final FieldResolver fieldResolver;
            private final Assigner assigner;
            private final boolean serializableProxy;
            
            protected AccessorProxy(final FieldDescription fieldDescription, final TypeDescription instrumentedType, final FieldResolver fieldResolver, final Assigner assigner, final boolean serializableProxy) {
                this.fieldDescription = fieldDescription;
                this.instrumentedType = instrumentedType;
                this.fieldResolver = fieldResolver;
                this.assigner = assigner;
                this.serializableProxy = serializableProxy;
            }
            
            public String getSuffix() {
                return RandomString.hashOf(this.fieldDescription.hashCode()) + (this.serializableProxy ? "S" : "0");
            }
            
            public DynamicType make(final String auxiliaryTypeName, final ClassFileVersion classFileVersion, final MethodAccessorFactory methodAccessorFactory) {
                return this.fieldResolver.apply(new ByteBuddy(classFileVersion).with(TypeValidation.DISABLED).subclass(this.fieldResolver.getProxyType(), ConstructorStrategy.Default.NO_CONSTRUCTORS).name(auxiliaryTypeName).modifiers(AccessorProxy.DEFAULT_TYPE_MODIFIER).implement((Type[])(this.serializableProxy ? new Class[] { Serializable.class } : new Class[0])).defineConstructor(new ModifierContributor.ForMethod[0]).withParameters(this.fieldDescription.isStatic() ? Collections.emptyList() : Collections.singletonList(this.instrumentedType)).intercept(this.fieldDescription.isStatic() ? StaticFieldConstructor.INSTANCE : new InstanceFieldConstructor(this.instrumentedType)), this.fieldDescription, this.assigner, methodAccessorFactory).make();
            }
            
            public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                final TypeDescription auxiliaryType = implementationContext.register(this);
                return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(auxiliaryType), Duplication.SINGLE, this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), MethodInvocation.invoke((MethodDescription.InDefinedShape)auxiliaryType.getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()) }).apply(methodVisitor, implementationContext);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.serializableProxy == ((AccessorProxy)o).serializableProxy && this.fieldDescription.equals(((AccessorProxy)o).fieldDescription) && this.instrumentedType.equals(((AccessorProxy)o).instrumentedType) && this.fieldResolver.equals(((AccessorProxy)o).fieldResolver) && this.assigner.equals(((AccessorProxy)o).assigner));
            }
            
            @Override
            public int hashCode() {
                return ((((this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.fieldResolver.hashCode()) * 31 + this.assigner.hashCode()) * 31 + (this.serializableProxy ? 1 : 0);
            }
        }
        
        protected interface FieldResolver
        {
            boolean isResolved();
            
            TypeDescription getProxyType();
            
            DynamicType.Builder<?> apply(final DynamicType.Builder<?> p0, final FieldDescription p1, final Assigner p2, final MethodAccessorFactory p3);
            
            public enum Unresolved implements FieldResolver
            {
                INSTANCE;
                
                public boolean isResolved() {
                    return false;
                }
                
                public TypeDescription getProxyType() {
                    throw new IllegalStateException("Cannot read type for unresolved field resolver");
                }
                
                public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder, final FieldDescription fieldDescription, final Assigner assigner, final MethodAccessorFactory methodAccessorFactory) {
                    throw new IllegalStateException("Cannot apply unresolved field resolver");
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForGetter implements FieldResolver
            {
                private final MethodDescription.InDefinedShape getterMethod;
                
                protected ForGetter(final MethodDescription.InDefinedShape getterMethod) {
                    this.getterMethod = getterMethod;
                }
                
                public boolean isResolved() {
                    return true;
                }
                
                public TypeDescription getProxyType() {
                    return this.getterMethod.getDeclaringType();
                }
                
                public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder, final FieldDescription fieldDescription, final Assigner assigner, final MethodAccessorFactory methodAccessorFactory) {
                    return builder.method(ElementMatchers.definedMethod(ElementMatchers.is(this.getterMethod))).intercept(new FieldGetter(fieldDescription, assigner, methodAccessorFactory));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.getterMethod.equals(((ForGetter)o).getterMethod));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.getterMethod.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForSetter implements FieldResolver
            {
                private final MethodDescription.InDefinedShape setterMethod;
                
                protected ForSetter(final MethodDescription.InDefinedShape setterMethod) {
                    this.setterMethod = setterMethod;
                }
                
                public boolean isResolved() {
                    return true;
                }
                
                public TypeDescription getProxyType() {
                    return this.setterMethod.getDeclaringType();
                }
                
                public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder, final FieldDescription fieldDescription, final Assigner assigner, final MethodAccessorFactory methodAccessorFactory) {
                    return builder.method(ElementMatchers.is(this.setterMethod)).intercept(new FieldSetter(fieldDescription, assigner, methodAccessorFactory));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.setterMethod.equals(((ForSetter)o).setterMethod));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.setterMethod.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForGetterSetterPair implements FieldResolver
            {
                private final TypeDescription proxyType;
                private final MethodDescription.InDefinedShape getterMethod;
                private final MethodDescription.InDefinedShape setterMethod;
                
                protected ForGetterSetterPair(final TypeDescription proxyType, final MethodDescription.InDefinedShape getterMethod, final MethodDescription.InDefinedShape setterMethod) {
                    this.proxyType = proxyType;
                    this.getterMethod = getterMethod;
                    this.setterMethod = setterMethod;
                }
                
                public boolean isResolved() {
                    return true;
                }
                
                public TypeDescription getProxyType() {
                    return this.proxyType;
                }
                
                public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder, final FieldDescription fieldDescription, final Assigner assigner, final MethodAccessorFactory methodAccessorFactory) {
                    return builder.method(ElementMatchers.is(this.getterMethod)).intercept(new FieldGetter(fieldDescription, assigner, methodAccessorFactory)).method(ElementMatchers.is(this.setterMethod)).intercept(fieldDescription.isFinal() ? ExceptionMethod.throwing(UnsupportedOperationException.class, "Cannot set final field " + fieldDescription) : new FieldSetter(fieldDescription, assigner, methodAccessorFactory));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.proxyType.equals(((ForGetterSetterPair)o).proxyType) && this.getterMethod.equals(((ForGetterSetterPair)o).getterMethod) && this.setterMethod.equals(((ForGetterSetterPair)o).setterMethod));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.proxyType.hashCode()) * 31 + this.getterMethod.hashCode()) * 31 + this.setterMethod.hashCode();
                }
            }
            
            public interface Factory
            {
                FieldResolver resolve(final TypeDescription p0, final FieldDescription p1);
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Duplex implements Factory
                {
                    private final TypeDescription proxyType;
                    private final MethodDescription.InDefinedShape getterMethod;
                    private final MethodDescription.InDefinedShape setterMethod;
                    
                    protected Duplex(final TypeDescription proxyType, final MethodDescription.InDefinedShape getterMethod, final MethodDescription.InDefinedShape setterMethod) {
                        this.proxyType = proxyType;
                        this.getterMethod = getterMethod;
                        this.setterMethod = setterMethod;
                    }
                    
                    public FieldResolver resolve(final TypeDescription parameterType, final FieldDescription fieldDescription) {
                        if (parameterType.equals(this.proxyType)) {
                            return new ForGetterSetterPair(this.proxyType, this.getterMethod, this.setterMethod);
                        }
                        throw new IllegalStateException("Cannot use @FieldProxy on a non-installed type");
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.proxyType.equals(((Duplex)o).proxyType) && this.getterMethod.equals(((Duplex)o).getterMethod) && this.setterMethod.equals(((Duplex)o).setterMethod));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.proxyType.hashCode()) * 31 + this.getterMethod.hashCode()) * 31 + this.setterMethod.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Simplex implements Factory
                {
                    private final MethodDescription.InDefinedShape getterMethod;
                    private final MethodDescription.InDefinedShape setterMethod;
                    
                    protected Simplex(final MethodDescription.InDefinedShape getterMethod, final MethodDescription.InDefinedShape setterMethod) {
                        this.getterMethod = getterMethod;
                        this.setterMethod = setterMethod;
                    }
                    
                    public FieldResolver resolve(final TypeDescription parameterType, final FieldDescription fieldDescription) {
                        if (parameterType.equals(this.getterMethod.getDeclaringType())) {
                            return new ForGetter(this.getterMethod);
                        }
                        if (parameterType.equals(this.setterMethod.getDeclaringType())) {
                            return fieldDescription.isFinal() ? Unresolved.INSTANCE : new ForSetter(this.setterMethod);
                        }
                        throw new IllegalStateException("Cannot use @FieldProxy on a non-installed type");
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.getterMethod.equals(((Simplex)o).getterMethod) && this.setterMethod.equals(((Simplex)o).setterMethod));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.getterMethod.hashCode()) * 31 + this.setterMethod.hashCode();
                    }
                }
            }
        }
    }
}
