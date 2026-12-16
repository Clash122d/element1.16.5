// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeVariableToken;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.Transformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationRetention;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType.Builder.AbstractBase;

@HashCodeAndEqualsPlugin.Enhance
public class DecoratingDynamicTypeBuilder<T> extends UsingTypeWriter<T>
{
    private final TypeDescription instrumentedType;
    private final TypeAttributeAppender typeAttributeAppender;
    private final AsmVisitorWrapper asmVisitorWrapper;
    private final ClassFileVersion classFileVersion;
    private final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
    private final AnnotationValueFilter.Factory annotationValueFilterFactory;
    private final AnnotationRetention annotationRetention;
    private final Implementation.Context.Factory implementationContextFactory;
    private final MethodGraph.Compiler methodGraphCompiler;
    private final TypeValidation typeValidation;
    private final AsmClassReader.Factory classReaderFactory;
    private final AsmClassWriter.Factory classWriterFactory;
    private final LatentMatcher<? super MethodDescription> ignoredMethods;
    private final List<DynamicType> auxiliaryTypes;
    private final ClassFileLocator classFileLocator;
    
    public DecoratingDynamicTypeBuilder(final TypeDescription instrumentedType, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final ClassFileLocator classFileLocator) {
        this(instrumentedType, annotationRetention.isEnabled() ? new TypeAttributeAppender.ForInstrumentedType.Differentiating(instrumentedType) : TypeAttributeAppender.ForInstrumentedType.INSTANCE, AsmVisitorWrapper.NoOp.INSTANCE, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, classReaderFactory, classWriterFactory, ignoredMethods, Collections.emptyList(), classFileLocator);
    }
    
    protected DecoratingDynamicTypeBuilder(final TypeDescription instrumentedType, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<DynamicType> auxiliaryTypes, final ClassFileLocator classFileLocator) {
        this.instrumentedType = instrumentedType;
        this.typeAttributeAppender = typeAttributeAppender;
        this.asmVisitorWrapper = asmVisitorWrapper;
        this.classFileVersion = classFileVersion;
        this.auxiliaryTypeNamingStrategy = auxiliaryTypeNamingStrategy;
        this.annotationValueFilterFactory = annotationValueFilterFactory;
        this.annotationRetention = annotationRetention;
        this.implementationContextFactory = implementationContextFactory;
        this.methodGraphCompiler = methodGraphCompiler;
        this.typeValidation = typeValidation;
        this.classReaderFactory = classReaderFactory;
        this.classWriterFactory = classWriterFactory;
        this.ignoredMethods = ignoredMethods;
        this.auxiliaryTypes = auxiliaryTypes;
        this.classFileLocator = classFileLocator;
    }
    
    public DynamicType.Builder<T> visit(final AsmVisitorWrapper asmVisitorWrapper) {
        return new DecoratingDynamicTypeBuilder(this.instrumentedType, this.typeAttributeAppender, new AsmVisitorWrapper.Compound(new AsmVisitorWrapper[] { this.asmVisitorWrapper, asmVisitorWrapper }), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes, this.classFileLocator);
    }
    
    public DynamicType.Builder<T> suffix(final String suffix) {
        throw new UnsupportedOperationException("Cannot change name of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> name(final String name) {
        throw new UnsupportedOperationException("Cannot change name of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> modifiers(final int modifiers) {
        throw new UnsupportedOperationException("Cannot change modifiers of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> merge(final Collection<? extends ModifierContributor.ForType> modifierContributors) {
        throw new UnsupportedOperationException("Cannot change modifiers of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> topLevelType() {
        throw new UnsupportedOperationException("Cannot change type declaration of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.InnerTypeDefinition.ForType<T> innerTypeOf(final TypeDescription type) {
        throw new UnsupportedOperationException("Cannot change type declaration of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.InnerTypeDefinition<T> innerTypeOf(final MethodDescription.InDefinedShape methodDescription) {
        throw new UnsupportedOperationException("Cannot change type declaration of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> declaredTypes(final Collection<? extends TypeDescription> types) {
        throw new UnsupportedOperationException("Cannot change type declaration of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> nestHost(final TypeDescription type) {
        throw new UnsupportedOperationException("Cannot change type declaration of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> nestMembers(final Collection<? extends TypeDescription> types) {
        throw new UnsupportedOperationException("Cannot change type declaration of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> permittedSubclass(final Collection<? extends TypeDescription> types) {
        throw new UnsupportedOperationException("Cannot change permitted subclasses of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> unsealed() {
        throw new UnsupportedOperationException("Cannot unseal decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> attribute(final TypeAttributeAppender typeAttributeAppender) {
        return new DecoratingDynamicTypeBuilder(this.instrumentedType, new TypeAttributeAppender.Compound(new TypeAttributeAppender[] { this.typeAttributeAppender, typeAttributeAppender }), this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes, this.classFileLocator);
    }
    
    public DynamicType.Builder<T> annotateType(final Collection<? extends AnnotationDescription> annotations) {
        return this.attribute(new TypeAttributeAppender.Explicit(new ArrayList<AnnotationDescription>(annotations)));
    }
    
    public DynamicType.Builder.MethodDefinition.ImplementationDefinition.Optional<T> implement(final Collection<? extends TypeDefinition> interfaceTypes) {
        throw new UnsupportedOperationException("Cannot implement interface for decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> initializer(final ByteCodeAppender byteCodeAppender) {
        throw new UnsupportedOperationException("Cannot add initializer of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> initializer(final LoadedTypeInitializer loadedTypeInitializer) {
        throw new UnsupportedOperationException("Cannot add initializer of decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.TypeVariableDefinition<T> typeVariable(final String symbol, final Collection<? extends TypeDefinition> bounds) {
        throw new UnsupportedOperationException("Cannot add type variable to decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> transform(final ElementMatcher<? super TypeDescription.Generic> matcher, final Transformer<TypeVariableToken> transformer) {
        throw new UnsupportedOperationException("Cannot transform decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.FieldDefinition.Optional.Valuable<T> defineField(final String name, final TypeDefinition type, final int modifiers) {
        throw new UnsupportedOperationException("Cannot define field for decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.FieldDefinition.Valuable<T> field(final LatentMatcher<? super FieldDescription> matcher) {
        throw new UnsupportedOperationException("Cannot change field for decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> ignoreAlso(final LatentMatcher<? super MethodDescription> ignoredMethods) {
        return new DecoratingDynamicTypeBuilder(this.instrumentedType, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classReaderFactory, this.classWriterFactory, new LatentMatcher.Disjunction<Object>((LatentMatcher<? super MethodDescription>[])new LatentMatcher[] { this.ignoredMethods, ignoredMethods }), this.auxiliaryTypes, this.classFileLocator);
    }
    
    public DynamicType.Builder.MethodDefinition.ParameterDefinition.Initial<T> defineMethod(final String name, final TypeDefinition returnType, final int modifiers) {
        throw new UnsupportedOperationException("Cannot define method for decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.MethodDefinition.ParameterDefinition.Initial<T> defineConstructor(final int modifiers) {
        throw new UnsupportedOperationException("Cannot define constructor for decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.MethodDefinition.ImplementationDefinition<T> invokable(final LatentMatcher<? super MethodDescription> matcher) {
        throw new UnsupportedOperationException("Cannot intercept method for decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.RecordComponentDefinition.Optional<T> defineRecordComponent(final String name, final TypeDefinition type) {
        throw new UnsupportedOperationException("Cannot define record component for decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder.RecordComponentDefinition<T> recordComponent(final LatentMatcher<? super RecordComponentDescription> matcher) {
        throw new UnsupportedOperationException("Cannot change record component for decorated type: " + this.instrumentedType);
    }
    
    public DynamicType.Builder<T> require(final Collection<DynamicType> auxiliaryTypes) {
        return new DecoratingDynamicTypeBuilder(this.instrumentedType, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, CompoundList.of((List<? extends DynamicType>)this.auxiliaryTypes, (List<? extends DynamicType>)new ArrayList<DynamicType>(auxiliaryTypes)), this.classFileLocator);
    }
    
    @Override
    protected TypeWriter<T> toTypeWriter() {
        return this.toTypeWriter(TypePool.Empty.INSTANCE);
    }
    
    @Override
    protected TypeWriter<T> toTypeWriter(final TypePool typePool) {
        return TypeWriter.Default.forDecoration(this.instrumentedType, this.classFileVersion, this.auxiliaryTypes, CompoundList.of(this.methodGraphCompiler.compile((TypeDefinition)this.instrumentedType).listNodes().asMethodList().filter(ElementMatchers.not((ElementMatcher<? super Object>)this.ignoredMethods.resolve(this.instrumentedType))), this.instrumentedType.getDeclaredMethods().filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isVirtual()))), this.typeAttributeAppender, this.asmVisitorWrapper, this.annotationValueFilterFactory, this.annotationRetention, this.auxiliaryTypeNamingStrategy, this.implementationContextFactory, this.typeValidation, this.classReaderFactory, this.classWriterFactory, TypePool.Explicit.wrap(this.instrumentedType, this.auxiliaryTypes, typePool), this.classFileLocator);
    }
    
    public TypeDescription toTypeDescription() {
        return this.instrumentedType;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.annotationRetention.equals(((DecoratingDynamicTypeBuilder)o).annotationRetention) && this.typeValidation.equals(((DecoratingDynamicTypeBuilder)o).typeValidation) && this.instrumentedType.equals(((DecoratingDynamicTypeBuilder)o).instrumentedType) && this.typeAttributeAppender.equals(((DecoratingDynamicTypeBuilder)o).typeAttributeAppender) && this.asmVisitorWrapper.equals(((DecoratingDynamicTypeBuilder)o).asmVisitorWrapper) && this.classFileVersion.equals(((DecoratingDynamicTypeBuilder)o).classFileVersion) && this.auxiliaryTypeNamingStrategy.equals(((DecoratingDynamicTypeBuilder)o).auxiliaryTypeNamingStrategy) && this.annotationValueFilterFactory.equals(((DecoratingDynamicTypeBuilder)o).annotationValueFilterFactory) && this.implementationContextFactory.equals(((DecoratingDynamicTypeBuilder)o).implementationContextFactory) && this.methodGraphCompiler.equals(((DecoratingDynamicTypeBuilder)o).methodGraphCompiler) && this.classReaderFactory.equals(((DecoratingDynamicTypeBuilder)o).classReaderFactory) && this.classWriterFactory.equals(((DecoratingDynamicTypeBuilder)o).classWriterFactory) && this.ignoredMethods.equals(((DecoratingDynamicTypeBuilder)o).ignoredMethods) && this.auxiliaryTypes.equals(((DecoratingDynamicTypeBuilder)o).auxiliaryTypes) && this.classFileLocator.equals(((DecoratingDynamicTypeBuilder)o).classFileLocator));
    }
    
    @Override
    public int hashCode() {
        return ((((((((((((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.typeAttributeAppender.hashCode()) * 31 + this.asmVisitorWrapper.hashCode()) * 31 + this.classFileVersion.hashCode()) * 31 + this.auxiliaryTypeNamingStrategy.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.annotationRetention.hashCode()) * 31 + this.implementationContextFactory.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.typeValidation.hashCode()) * 31 + this.classReaderFactory.hashCode()) * 31 + this.classWriterFactory.hashCode()) * 31 + this.ignoredMethods.hashCode()) * 31 + this.auxiliaryTypes.hashCode()) * 31 + this.classFileLocator.hashCode();
    }
}
