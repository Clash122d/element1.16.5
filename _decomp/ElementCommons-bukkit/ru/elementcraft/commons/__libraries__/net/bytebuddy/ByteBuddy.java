// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.Transformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import java.lang.annotation.ElementType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.GraalImageCode;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.GetSystemPropertyAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.ClassWriterStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.DecoratingDynamicTypeBuilder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.PackageDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.RebaseDynamicTypeBuilder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.RedefinitionDynamicTypeBuilder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Ownership;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.SuperMethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.EnumerationState;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TargetType;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import java.util.Arrays;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.SubclassDynamicTypeBuilder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.TypeManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationRetention;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class ByteBuddy
{
    public static final String DEFAULT_NAMING_PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.naming";
    public static final String DEFAULT_VALIDATION_PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.validation";
    private static final String BYTE_BUDDY_DEFAULT_PREFIX = "ByteBuddy";
    private static final String BYTE_BUDDY_DEFAULT_SUFFIX = "auxiliary";
    private static final String BYTE_BUDDY_DEFAULT_CONTEXT_NAME = "synthetic";
    private static final TypeValidation DEFAULT_TYPE_VALIDATION;
    @MaybeNull
    private static final NamingStrategy DEFAULT_NAMING_STRATEGY;
    @MaybeNull
    private static final AuxiliaryType.NamingStrategy DEFAULT_AUXILIARY_NAMING_STRATEGY;
    @MaybeNull
    private static final Implementation.Context.Factory DEFAULT_IMPLEMENTATION_CONTEXT_FACTORY;
    protected final ClassFileVersion classFileVersion;
    protected final NamingStrategy namingStrategy;
    protected final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
    protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
    protected final AnnotationRetention annotationRetention;
    protected final Implementation.Context.Factory implementationContextFactory;
    protected final MethodGraph.Compiler methodGraphCompiler;
    protected final InstrumentedType.Factory instrumentedTypeFactory;
    protected final LatentMatcher<? super MethodDescription> ignoredMethods;
    protected final TypeValidation typeValidation;
    protected final VisibilityBridgeStrategy visibilityBridgeStrategy;
    protected final AsmClassReader.Factory classReaderFactory;
    protected final AsmClassWriter.Factory classWriterFactory;
    private static final boolean ACCESS_CONTROLLER;
    
    @MaybeNull
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (ByteBuddy.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    public ByteBuddy() {
        this(ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5));
    }
    
    public ByteBuddy(final ClassFileVersion classFileVersion) {
        this(classFileVersion, (ByteBuddy.DEFAULT_NAMING_STRATEGY == null) ? new NamingStrategy.SuffixingRandom("ByteBuddy") : ByteBuddy.DEFAULT_NAMING_STRATEGY, (ByteBuddy.DEFAULT_AUXILIARY_NAMING_STRATEGY == null) ? new AuxiliaryType.NamingStrategy.SuffixingRandom("auxiliary") : ByteBuddy.DEFAULT_AUXILIARY_NAMING_STRATEGY, AnnotationValueFilter.Default.APPEND_DEFAULTS, AnnotationRetention.ENABLED, (ByteBuddy.DEFAULT_IMPLEMENTATION_CONTEXT_FACTORY == null) ? Implementation.Context.Default.Factory.INSTANCE : ByteBuddy.DEFAULT_IMPLEMENTATION_CONTEXT_FACTORY, MethodGraph.Compiler.DEFAULT, InstrumentedType.Factory.Default.MODIFIABLE, ByteBuddy.DEFAULT_TYPE_VALIDATION, VisibilityBridgeStrategy.Default.ALWAYS, AsmClassReader.Factory.Default.INSTANCE, AsmClassWriter.Factory.Default.INSTANCE, new LatentMatcher.Resolved<Object>(ElementMatchers.isSynthetic().or((ElementMatcher<? super Object>)ElementMatchers.isDefaultFinalizer())));
    }
    
    protected ByteBuddy(final ClassFileVersion classFileVersion, final NamingStrategy namingStrategy, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final InstrumentedType.Factory instrumentedTypeFactory, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods) {
        this.classFileVersion = classFileVersion;
        this.namingStrategy = namingStrategy;
        this.auxiliaryTypeNamingStrategy = auxiliaryTypeNamingStrategy;
        this.annotationValueFilterFactory = annotationValueFilterFactory;
        this.annotationRetention = annotationRetention;
        this.implementationContextFactory = implementationContextFactory;
        this.methodGraphCompiler = methodGraphCompiler;
        this.instrumentedTypeFactory = instrumentedTypeFactory;
        this.typeValidation = typeValidation;
        this.visibilityBridgeStrategy = visibilityBridgeStrategy;
        this.classReaderFactory = classReaderFactory;
        this.classWriterFactory = classWriterFactory;
        this.ignoredMethods = ignoredMethods;
    }
    
    public <T> DynamicType.Builder<T> subclass(final Class<T> superType) {
        return (DynamicType.Builder<T>)this.subclass(TypeDescription.ForLoadedType.of(superType));
    }
    
    public <T> DynamicType.Builder<T> subclass(final Class<T> superType, final ConstructorStrategy constructorStrategy) {
        return (DynamicType.Builder<T>)this.subclass(TypeDescription.ForLoadedType.of(superType), constructorStrategy);
    }
    
    public DynamicType.Builder<?> subclass(final Type superType) {
        return this.subclass(TypeDefinition.Sort.describe(superType));
    }
    
    public DynamicType.Builder<?> subclass(final Type superType, final ConstructorStrategy constructorStrategy) {
        return this.subclass(TypeDefinition.Sort.describe(superType), constructorStrategy);
    }
    
    public DynamicType.Builder<?> subclass(final TypeDefinition superType) {
        return this.subclass(superType, ConstructorStrategy.Default.IMITATE_SUPER_CLASS_OPENING);
    }
    
    public DynamicType.Builder<?> subclass(final TypeDefinition superType, final ConstructorStrategy constructorStrategy) {
        if (superType.isPrimitive() || superType.isArray() || superType.isFinal()) {
            throw new IllegalArgumentException("Cannot subclass primitive, array or final types: " + superType);
        }
        TypeDescription.Generic actualSuperType;
        TypeList.Generic interfaceTypes;
        if (superType.isInterface()) {
            actualSuperType = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
            interfaceTypes = new TypeList.Generic.Explicit(new TypeDefinition[] { superType });
        }
        else {
            actualSuperType = superType.asGenericType();
            interfaceTypes = new TypeList.Generic.Empty();
        }
        return new SubclassDynamicTypeBuilder<Object>(this.instrumentedTypeFactory.subclass(this.namingStrategy.subclass(superType.asGenericType()), ModifierContributor.Resolver.of(Visibility.PUBLIC, TypeManifestation.PLAIN).resolve(superType.getModifiers()), actualSuperType).withInterfaces(interfaceTypes), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, constructorStrategy);
    }
    
    public DynamicType.Builder<?> makeInterface() {
        return this.makeInterface((Collection<? extends TypeDefinition>)Collections.emptyList());
    }
    
    public <T> DynamicType.Builder<T> makeInterface(final Class<T> interfaceType) {
        return (DynamicType.Builder<T>)this.makeInterface(Collections.singletonList(interfaceType));
    }
    
    public DynamicType.Builder<?> makeInterface(final Type... interfaceType) {
        return this.makeInterface(Arrays.asList(interfaceType));
    }
    
    public DynamicType.Builder<?> makeInterface(final List<? extends Type> interfaceTypes) {
        return this.makeInterface((Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes(interfaceTypes));
    }
    
    public DynamicType.Builder<?> makeInterface(final TypeDefinition... interfaceType) {
        return this.makeInterface(Arrays.asList(interfaceType));
    }
    
    public DynamicType.Builder<?> makeInterface(final Collection<? extends TypeDefinition> interfaceTypes) {
        return this.subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).implement(interfaceTypes).modifiers(TypeManifestation.INTERFACE, Visibility.PUBLIC);
    }
    
    public DynamicType.Builder<?> makePackage(final String name) {
        return new SubclassDynamicTypeBuilder<Object>(this.instrumentedTypeFactory.subclass(name + "." + "package-info", 5632, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, ConstructorStrategy.Default.NO_CONSTRUCTORS);
    }
    
    public DynamicType.Builder<?> makeRecord() {
        final TypeDescription.Generic record = InstrumentedType.Default.of(JavaType.RECORD.getTypeStub().getName(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Visibility.PUBLIC).withMethod(new MethodDescription.Token(4)).withMethod(new MethodDescription.Token("hashCode", 1025, TypeDescription.ForLoadedType.of(Integer.TYPE).asGenericType())).withMethod(new MethodDescription.Token("equals", 1025, TypeDescription.ForLoadedType.of(Boolean.TYPE).asGenericType(), Collections.singletonList(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)))).withMethod(new MethodDescription.Token("toString", 1025, TypeDescription.ForLoadedType.of(String.class).asGenericType())).asGenericType();
        return new SubclassDynamicTypeBuilder(this.instrumentedTypeFactory.subclass(this.namingStrategy.subclass(record), 17, record).withRecord(true), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, RecordConstructorStrategy.INSTANCE).method(ElementMatchers.isHashCode()).intercept(RecordObjectMethod.HASH_CODE).method(ElementMatchers.isEquals()).intercept(RecordObjectMethod.EQUALS).method(ElementMatchers.isToString()).intercept(RecordObjectMethod.TO_STRING);
    }
    
    public DynamicType.Builder<? extends Annotation> makeAnnotation() {
        return new SubclassDynamicTypeBuilder<Annotation>(this.instrumentedTypeFactory.subclass(this.namingStrategy.subclass(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Annotation.class)), ModifierContributor.Resolver.of(Visibility.PUBLIC, TypeManifestation.ANNOTATION).resolve(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)).withInterfaces((TypeList.Generic)new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Annotation.class) })), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, ConstructorStrategy.Default.NO_CONSTRUCTORS);
    }
    
    public DynamicType.Builder<? extends Enum<?>> makeEnumeration(final String... value) {
        return this.makeEnumeration(Arrays.asList(value));
    }
    
    public DynamicType.Builder<? extends Enum<?>> makeEnumeration(final Collection<? extends String> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("Require at least one enumeration constant");
        }
        final TypeDescription.Generic enumType = TypeDescription.Generic.Builder.parameterizedType(Enum.class, TargetType.class).build();
        return new SubclassDynamicTypeBuilder(this.instrumentedTypeFactory.subclass(this.namingStrategy.subclass(enumType), ModifierContributor.Resolver.of(Visibility.PUBLIC, TypeManifestation.FINAL, EnumerationState.ENUMERATION).resolve(), enumType), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, ConstructorStrategy.Default.NO_CONSTRUCTORS).defineConstructor(Visibility.PRIVATE).withParameters(String.class, Integer.TYPE).intercept(SuperMethodCall.INSTANCE).defineMethod("valueOf", TargetType.class, Visibility.PUBLIC, Ownership.STATIC).withParameters(String.class).intercept(MethodCall.invoke((MethodDescription)enumType.getDeclaredMethods().filter(ElementMatchers.named("valueOf").and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(Class.class, String.class))).getOnly()).withOwnType().withArgument(0).withAssigner(Assigner.DEFAULT, Assigner.Typing.DYNAMIC)).defineMethod("values", TargetType[].class, Visibility.PUBLIC, Ownership.STATIC).intercept(new EnumerationImplementation(new ArrayList<String>(values)));
    }
    
    public <T> DynamicType.Builder<T> redefine(final Class<T> type) {
        return this.redefine(type, ClassFileLocator.ForClassLoader.of(type.getClassLoader()));
    }
    
    public <T> DynamicType.Builder<T> redefine(final Class<T> type, final ClassFileLocator classFileLocator) {
        return this.redefine(TypeDescription.ForLoadedType.of(type), classFileLocator);
    }
    
    public <T> DynamicType.Builder<T> redefine(final TypeDescription type, final ClassFileLocator classFileLocator) {
        if (type.isArray() || type.isPrimitive()) {
            throw new IllegalArgumentException("Cannot redefine array or primitive type: " + type);
        }
        return new RedefinitionDynamicTypeBuilder<T>(this.instrumentedTypeFactory.represent(type), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, type, classFileLocator);
    }
    
    public <T> DynamicType.Builder<T> rebase(final Class<T> type) {
        return this.rebase(type, ClassFileLocator.ForClassLoader.of(type.getClassLoader()));
    }
    
    public <T> DynamicType.Builder<T> rebase(final Class<T> type, final ClassFileLocator classFileLocator) {
        return this.rebase(TypeDescription.ForLoadedType.of(type), classFileLocator);
    }
    
    public <T> DynamicType.Builder<T> rebase(final Class<T> type, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
        return this.rebase(TypeDescription.ForLoadedType.of(type), classFileLocator, methodNameTransformer);
    }
    
    public <T> DynamicType.Builder<T> rebase(final TypeDescription type, final ClassFileLocator classFileLocator) {
        return this.rebase(type, classFileLocator, MethodNameTransformer.Suffixing.withRandomSuffix());
    }
    
    public <T> DynamicType.Builder<T> rebase(final TypeDescription type, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
        if (type.isArray() || type.isPrimitive()) {
            throw new IllegalArgumentException("Cannot rebase array or primitive type: " + type);
        }
        return new RebaseDynamicTypeBuilder<T>(this.instrumentedTypeFactory.represent(type), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, type, classFileLocator, methodNameTransformer);
    }
    
    public DynamicType.Builder<?> rebase(final Package aPackage, final ClassFileLocator classFileLocator) {
        return this.rebase(new PackageDescription.ForLoadedPackage(aPackage), classFileLocator);
    }
    
    public DynamicType.Builder<?> rebase(final PackageDescription aPackage, final ClassFileLocator classFileLocator) {
        return this.rebase(new TypeDescription.ForPackageDescription(aPackage), classFileLocator);
    }
    
    public <T> DynamicType.Builder<T> decorate(final Class<T> type) {
        return this.decorate(type, ClassFileLocator.ForClassLoader.of(type.getClassLoader()));
    }
    
    public <T> DynamicType.Builder<T> decorate(final Class<T> type, final ClassFileLocator classFileLocator) {
        return this.decorate(TypeDescription.ForLoadedType.of(type), classFileLocator);
    }
    
    public <T> DynamicType.Builder<T> decorate(final TypeDescription type, final ClassFileLocator classFileLocator) {
        if (type.isArray() || type.isPrimitive()) {
            throw new IllegalArgumentException("Cannot decorate array or primitive type: " + type);
        }
        return new DecoratingDynamicTypeBuilder<T>(type, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, classFileLocator);
    }
    
    public ByteBuddy with(final ClassFileVersion classFileVersion) {
        return new ByteBuddy(classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final NamingStrategy namingStrategy) {
        return new ByteBuddy(this.classFileVersion, namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final AnnotationValueFilter.Factory annotationValueFilterFactory) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final AnnotationRetention annotationRetention) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final Implementation.Context.Factory implementationContextFactory) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final MethodGraph.Compiler methodGraphCompiler) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final InstrumentedType.Factory instrumentedTypeFactory) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final TypeValidation typeValidation) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final VisibilityBridgeStrategy visibilityBridgeStrategy) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    @Deprecated
    public ByteBuddy with(final ClassWriterStrategy classWriterStrategy) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, new ClassWriterStrategy.Delegating(classWriterStrategy), this.ignoredMethods);
    }
    
    public ByteBuddy with(final AsmClassReader.Factory classReaderFactory) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, classReaderFactory, this.classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy with(final AsmClassWriter.Factory classWriterFactory) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, classWriterFactory, this.ignoredMethods);
    }
    
    public ByteBuddy withIgnoredClassReader() {
        if (this.classWriterFactory instanceof AsmClassWriter.Factory.Suppressing) {
            return this;
        }
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, new AsmClassWriter.Factory.Suppressing(this.classWriterFactory), this.ignoredMethods);
    }
    
    public ByteBuddy ignore(final ElementMatcher<? super MethodDescription> ignoredMethods) {
        return this.ignore(new LatentMatcher.Resolved<Object>(ignoredMethods));
    }
    
    public ByteBuddy ignore(final LatentMatcher<? super MethodDescription> ignoredMethods) {
        return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, ignoredMethods);
    }
    
    static {
        try {
            Class.forName("java.security.AccessController", false, null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
        }
        catch (final ClassNotFoundException ex) {
            ACCESS_CONTROLLER = false;
        }
        catch (final SecurityException ex2) {
            ACCESS_CONTROLLER = true;
        }
        String validation;
        try {
            validation = doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("ru.elementcraft.commons.__libraries__.net.bytebuddy.validation"));
        }
        catch (final Throwable ignored) {
            validation = null;
        }
        DEFAULT_TYPE_VALIDATION = ((validation == null || Boolean.parseBoolean(validation)) ? TypeValidation.ENABLED : TypeValidation.DISABLED);
        String naming;
        try {
            naming = doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("ru.elementcraft.commons.__libraries__.net.bytebuddy.naming"));
        }
        catch (final Throwable ignored2) {
            naming = null;
        }
        NamingStrategy namingStrategy;
        AuxiliaryType.NamingStrategy auxiliaryNamingStrategy;
        Implementation.Context.Factory implementationContextFactory;
        if (naming == null) {
            if (GraalImageCode.getCurrent().isDefined()) {
                namingStrategy = new NamingStrategy.Suffixing("ByteBuddy", new NamingStrategy.Suffixing.BaseNameResolver.WithCallerSuffix(NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE), "ru.elementcraft.commons.__libraries__.net.bytebuddy.renamed");
                auxiliaryNamingStrategy = new AuxiliaryType.NamingStrategy.Suffixing("auxiliary");
                implementationContextFactory = new Implementation.Context.Default.Factory.WithFixedSuffix("synthetic");
            }
            else {
                namingStrategy = null;
                auxiliaryNamingStrategy = null;
                implementationContextFactory = null;
            }
        }
        else if (naming.equalsIgnoreCase("fixed")) {
            namingStrategy = new NamingStrategy.Suffixing("ByteBuddy", NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE, "ru.elementcraft.commons.__libraries__.net.bytebuddy.renamed");
            auxiliaryNamingStrategy = new AuxiliaryType.NamingStrategy.Suffixing("auxiliary");
            implementationContextFactory = new Implementation.Context.Default.Factory.WithFixedSuffix("synthetic");
        }
        else if (naming.equalsIgnoreCase("caller")) {
            namingStrategy = new NamingStrategy.Suffixing("ByteBuddy", new NamingStrategy.Suffixing.BaseNameResolver.WithCallerSuffix(NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE), "ru.elementcraft.commons.__libraries__.net.bytebuddy.renamed");
            auxiliaryNamingStrategy = new AuxiliaryType.NamingStrategy.Suffixing("auxiliary");
            implementationContextFactory = new Implementation.Context.Default.Factory.WithFixedSuffix("synthetic");
        }
        else {
            long seed;
            try {
                seed = Long.parseLong(naming);
            }
            catch (final Exception ignored3) {
                throw new IllegalStateException("'net.bytebuddy.naming' is set to an unknown, non-numeric value: " + naming);
            }
            namingStrategy = new NamingStrategy.SuffixingRandom("ByteBuddy", NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE, "ru.elementcraft.commons.__libraries__.net.bytebuddy.renamed", new RandomString(8, new Random(seed)));
            auxiliaryNamingStrategy = new AuxiliaryType.NamingStrategy.Suffixing("auxiliary");
            implementationContextFactory = new Implementation.Context.Default.Factory.WithFixedSuffix("synthetic");
        }
        DEFAULT_NAMING_STRATEGY = namingStrategy;
        DEFAULT_AUXILIARY_NAMING_STRATEGY = auxiliaryNamingStrategy;
        DEFAULT_IMPLEMENTATION_CONTEXT_FACTORY = implementationContextFactory;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.annotationRetention.equals(((ByteBuddy)o).annotationRetention) && this.typeValidation.equals(((ByteBuddy)o).typeValidation) && this.classFileVersion.equals(((ByteBuddy)o).classFileVersion) && this.namingStrategy.equals(((ByteBuddy)o).namingStrategy) && this.auxiliaryTypeNamingStrategy.equals(((ByteBuddy)o).auxiliaryTypeNamingStrategy) && this.annotationValueFilterFactory.equals(((ByteBuddy)o).annotationValueFilterFactory) && this.implementationContextFactory.equals(((ByteBuddy)o).implementationContextFactory) && this.methodGraphCompiler.equals(((ByteBuddy)o).methodGraphCompiler) && this.instrumentedTypeFactory.equals(((ByteBuddy)o).instrumentedTypeFactory) && this.ignoredMethods.equals(((ByteBuddy)o).ignoredMethods) && this.visibilityBridgeStrategy.equals(((ByteBuddy)o).visibilityBridgeStrategy) && this.classReaderFactory.equals(((ByteBuddy)o).classReaderFactory) && this.classWriterFactory.equals(((ByteBuddy)o).classWriterFactory));
    }
    
    @Override
    public int hashCode() {
        return ((((((((((((this.getClass().hashCode() * 31 + this.classFileVersion.hashCode()) * 31 + this.namingStrategy.hashCode()) * 31 + this.auxiliaryTypeNamingStrategy.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.annotationRetention.hashCode()) * 31 + this.implementationContextFactory.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.instrumentedTypeFactory.hashCode()) * 31 + this.ignoredMethods.hashCode()) * 31 + this.typeValidation.hashCode()) * 31 + this.visibilityBridgeStrategy.hashCode()) * 31 + this.classReaderFactory.hashCode()) * 31 + this.classWriterFactory.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class EnumerationImplementation implements Implementation
    {
        protected static final String CLONE_METHOD_NAME = "clone";
        protected static final String ENUM_VALUE_OF_METHOD_NAME = "valueOf";
        protected static final String ENUM_VALUES_METHOD_NAME = "values";
        private static final int ENUM_FIELD_MODIFIERS = 25;
        private static final String ENUM_VALUES = "$VALUES";
        private final List<String> values;
        
        protected EnumerationImplementation(final List<String> values) {
            this.values = values;
        }
        
        public InstrumentedType prepare(InstrumentedType instrumentedType) {
            for (final String value : this.values) {
                instrumentedType = instrumentedType.withField(new FieldDescription.Token(value, 16409, TargetType.DESCRIPTION.asGenericType()));
            }
            return instrumentedType.withField(new FieldDescription.Token("$VALUES", 4121, TypeDescription.ArrayProjection.of(TargetType.DESCRIPTION).asGenericType())).withInitializer(new InitializationAppender(this.values));
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new ValuesMethodAppender(implementationTarget.getInstrumentedType());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.values.equals(((EnumerationImplementation)o).values));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.values.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ValuesMethodAppender implements ByteCodeAppender
        {
            private final TypeDescription instrumentedType;
            
            protected ValuesMethodAppender(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                final FieldDescription valuesField = (FieldDescription)this.instrumentedType.getDeclaredFields().filter(ElementMatchers.named("$VALUES")).getOnly();
                final MethodDescription cloneMethod = (MethodDescription)TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.named("clone")).getOnly();
                return new Size(new StackManipulation.Compound(new StackManipulation[] { FieldAccess.forField(valuesField).read(), MethodInvocation.invoke(cloneMethod).virtual(valuesField.getType().asErasure()), TypeCasting.to(valuesField.getType().asErasure()), MethodReturn.REFERENCE }).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ValuesMethodAppender)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class InitializationAppender implements ByteCodeAppender
        {
            private final List<String> values;
            
            protected InitializationAppender(final List<String> values) {
                this.values = values;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                final TypeDescription instrumentedType = instrumentedMethod.getDeclaringType().asErasure();
                final MethodDescription enumConstructor = (MethodDescription)instrumentedType.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(String.class, Integer.TYPE))).getOnly();
                int ordinal = 0;
                StackManipulation stackManipulation = StackManipulation.Trivial.INSTANCE;
                final List<FieldDescription> enumerationFields = new ArrayList<FieldDescription>(this.values.size());
                for (final String value : this.values) {
                    final FieldDescription fieldDescription = (FieldDescription)instrumentedType.getDeclaredFields().filter(ElementMatchers.named(value)).getOnly();
                    stackManipulation = new StackManipulation.Compound(new StackManipulation[] { stackManipulation, TypeCreation.of(instrumentedType), Duplication.SINGLE, new TextConstant(value), IntegerConstant.forValue(ordinal++), MethodInvocation.invoke(enumConstructor), FieldAccess.forField(fieldDescription).write() });
                    enumerationFields.add(fieldDescription);
                }
                final List<StackManipulation> fieldGetters = new ArrayList<StackManipulation>(this.values.size());
                final Iterator<FieldDescription> iterator2 = enumerationFields.iterator();
                while (iterator2.hasNext()) {
                    final FieldDescription fieldDescription = iterator2.next();
                    fieldGetters.add(FieldAccess.forField(fieldDescription).read());
                }
                stackManipulation = new StackManipulation.Compound(new StackManipulation[] { stackManipulation, ArrayFactory.forType(instrumentedType.asGenericType()).withValues(fieldGetters), FieldAccess.forField((FieldDescription.InDefinedShape)instrumentedType.getDeclaredFields().filter(ElementMatchers.named("$VALUES")).getOnly()).write() });
                return new Size(stackManipulation.apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.values.equals(((InitializationAppender)o).values));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.values.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected enum RecordConstructorStrategy implements ConstructorStrategy, Implementation
    {
        INSTANCE;
        
        public List<MethodDescription.Token> extractConstructors(final TypeDescription instrumentedType) {
            final List<ParameterDescription.Token> tokens = new ArrayList<ParameterDescription.Token>(instrumentedType.getRecordComponents().size());
            for (final RecordComponentDescription.InDefinedShape recordComponent : instrumentedType.getRecordComponents()) {
                tokens.add(new ParameterDescription.Token(recordComponent.getType(), ((FilterableList<Object, List<? extends AnnotationDescription>>)recordComponent.getDeclaredAnnotations()).filter(ElementMatchers.targetsElement(ElementType.CONSTRUCTOR)), recordComponent.getActualName(), 0));
            }
            return Collections.singletonList(new MethodDescription.Token("<init>", 1, Collections.emptyList(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE), tokens, Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED));
        }
        
        public MethodRegistry inject(final TypeDescription instrumentedType, final MethodRegistry methodRegistry) {
            return methodRegistry.prepend(new LatentMatcher.Resolved<Object>(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesGenericArguments(instrumentedType.getRecordComponents().asTypeList()))), new MethodRegistry.Handler.ForImplementation(this), MethodAttributeAppender.ForInstrumentedMethod.EXCLUDING_RECEIVER, Transformer.NoOp.make());
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget.getInstrumentedType());
        }
        
        public InstrumentedType prepare(InstrumentedType instrumentedType) {
            for (final RecordComponentDescription.InDefinedShape recordComponent : instrumentedType.getRecordComponents()) {
                instrumentedType = instrumentedType.withField(new FieldDescription.Token(recordComponent.getActualName(), 18, recordComponent.getType(), ((FilterableList<Object, List<? extends AnnotationDescription>>)recordComponent.getDeclaredAnnotations()).filter(ElementMatchers.targetsElement(ElementType.FIELD)))).withMethod(new MethodDescription.Token(recordComponent.getActualName(), 1, Collections.emptyList(), recordComponent.getType(), Collections.emptyList(), Collections.emptyList(), ((FilterableList<Object, List<? extends AnnotationDescription>>)recordComponent.getDeclaredAnnotations()).filter(ElementMatchers.targetsElement(ElementType.METHOD)), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED));
            }
            return instrumentedType;
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Appender implements ByteCodeAppender
        {
            private final TypeDescription instrumentedType;
            
            protected Appender(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                if (instrumentedMethod.isMethod()) {
                    return new ByteCodeAppender.Simple(new StackManipulation[] { MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)this.instrumentedType.getDeclaredFields().filter(ElementMatchers.named(instrumentedMethod.getName())).getOnly()).read(), MethodReturn.of(instrumentedMethod.getReturnType()) }).apply(methodVisitor, implementationContext, instrumentedMethod);
                }
                final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(this.instrumentedType.getRecordComponents().size() * 3 + 2);
                stackManipulations.add(MethodVariableAccess.loadThis());
                stackManipulations.add(MethodInvocation.invoke(new MethodDescription.Latent(JavaType.RECORD.getTypeStub(), new MethodDescription.Token(1))));
                int offset = 1;
                for (final RecordComponentDescription.InDefinedShape recordComponent : this.instrumentedType.getRecordComponents()) {
                    stackManipulations.add(MethodVariableAccess.loadThis());
                    stackManipulations.add(MethodVariableAccess.of(recordComponent.getType()).loadFrom(offset));
                    stackManipulations.add(FieldAccess.forField((FieldDescription.InDefinedShape)this.instrumentedType.getDeclaredFields().filter(ElementMatchers.named(recordComponent.getActualName())).getOnly()).write());
                    offset += recordComponent.getType().getStackSize().getSize();
                }
                stackManipulations.add(MethodReturn.VOID);
                return new ByteCodeAppender.Simple(stackManipulations).apply(methodVisitor, implementationContext, instrumentedMethod);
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
    protected enum RecordObjectMethod implements Implementation
    {
        HASH_CODE("hashCode", (StackManipulation)StackManipulation.Trivial.INSTANCE, (Class<?>)Integer.TYPE, (Class<?>[])new Class[0]), 
        EQUALS("equals", MethodVariableAccess.REFERENCE.loadFrom(1), (Class<?>)Boolean.TYPE, (Class<?>[])new Class[] { Object.class }), 
        TO_STRING("toString", (StackManipulation)StackManipulation.Trivial.INSTANCE, (Class<?>)String.class, (Class<?>[])new Class[0]);
        
        private final String name;
        private final StackManipulation stackManipulation;
        private final TypeDescription returnType;
        private final List<? extends TypeDescription> arguments;
        
        private RecordObjectMethod(final String name, final StackManipulation stackManipulation, final Class<?> returnType, final Class<?>[] arguments) {
            this.name = name;
            this.stackManipulation = stackManipulation;
            this.returnType = TypeDescription.ForLoadedType.of(returnType);
            this.arguments = (List<? extends TypeDescription>)new TypeList.ForLoadedTypes(arguments);
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            final StringBuilder stringBuilder = new StringBuilder();
            final List<JavaConstant> methodHandles = new ArrayList<JavaConstant>(implementationTarget.getInstrumentedType().getRecordComponents().size());
            for (final RecordComponentDescription.InDefinedShape recordComponent : implementationTarget.getInstrumentedType().getRecordComponents()) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(";");
                }
                stringBuilder.append(recordComponent.getActualName());
                methodHandles.add(JavaConstant.MethodHandle.ofGetter((FieldDescription.InDefinedShape)implementationTarget.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named(recordComponent.getActualName())).getOnly()));
            }
            return new ByteCodeAppender.Simple(new StackManipulation[] { MethodVariableAccess.loadThis(), this.stackManipulation, MethodInvocation.invoke(new MethodDescription.Latent(JavaType.OBJECT_METHODS.getTypeStub(), new MethodDescription.Token("bootstrap", 9, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType(), TypeDescription.ForLoadedType.of(String.class).asGenericType(), JavaType.TYPE_DESCRIPTOR.getTypeStub().asGenericType(), TypeDescription.ForLoadedType.of(Class.class).asGenericType(), TypeDescription.ForLoadedType.of(String.class).asGenericType(), TypeDescription.ArrayProjection.of(JavaType.METHOD_HANDLE.getTypeStub()).asGenericType())))).dynamic(this.name, this.returnType, CompoundList.of(implementationTarget.getInstrumentedType(), this.arguments), CompoundList.of((List<? extends JavaConstant>)Arrays.asList(JavaConstant.Simple.of(implementationTarget.getInstrumentedType()), JavaConstant.Simple.ofLoaded(stringBuilder.toString())), (List<? extends JavaConstant>)methodHandles)), MethodReturn.of(this.returnType) });
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
    }
}
