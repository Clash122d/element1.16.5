// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.RecordComponentRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationRetention;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class RebaseDynamicTypeBuilder<T> extends AbstractInliningDynamicTypeBuilder<T>
{
    private final MethodNameTransformer methodNameTransformer;
    
    public RebaseDynamicTypeBuilder(final InstrumentedType.WithFlexibleName instrumentedType, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final TypeDescription originalType, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
        this(instrumentedType, new FieldRegistry.Default(), new MethodRegistry.Default(), new RecordComponentRegistry.Default(), annotationRetention.isEnabled() ? new TypeAttributeAppender.ForInstrumentedType.Differentiating(originalType) : TypeAttributeAppender.ForInstrumentedType.INSTANCE, AsmVisitorWrapper.NoOp.INSTANCE, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, Collections.emptyList(), originalType, classFileLocator, methodNameTransformer);
    }
    
    protected RebaseDynamicTypeBuilder(final InstrumentedType.WithFlexibleName instrumentedType, final FieldRegistry fieldRegistry, final MethodRegistry methodRegistry, final RecordComponentRegistry recordComponentRegistry, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<? extends DynamicType> auxiliaryTypes, final TypeDescription originalType, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
        super(instrumentedType, fieldRegistry, methodRegistry, recordComponentRegistry, typeAttributeAppender, asmVisitorWrapper, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, auxiliaryTypes, originalType, classFileLocator);
        this.methodNameTransformer = methodNameTransformer;
    }
    
    @Override
    protected DynamicType.Builder<T> materialize(final InstrumentedType.WithFlexibleName instrumentedType, final FieldRegistry fieldRegistry, final MethodRegistry methodRegistry, final RecordComponentRegistry recordComponentRegistry, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<? extends DynamicType> auxiliaryTypes) {
        return new RebaseDynamicTypeBuilder(instrumentedType, fieldRegistry, methodRegistry, recordComponentRegistry, typeAttributeAppender, asmVisitorWrapper, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, auxiliaryTypes, this.originalType, this.classFileLocator, this.methodNameTransformer);
    }
    
    @Override
    protected TypeWriter<T> toTypeWriter(final TypePool typePool) {
        final MethodRegistry.Prepared methodRegistry = this.methodRegistry.prepare(this.instrumentedType, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, InliningImplementationMatcher.of(this.ignoredMethods, this.originalType));
        final HashSet<MethodDescription.SignatureToken> rebaseables = new HashSet<MethodDescription.SignatureToken>(this.originalType.getDeclaredMethods().asSignatureTokenList(ElementMatchers.is(this.originalType), this.instrumentedType));
        rebaseables.retainAll(methodRegistry.getInstrumentedMethods().asSignatureTokenList());
        final MethodRebaseResolver methodRebaseResolver = MethodRebaseResolver.Default.make(methodRegistry.getInstrumentedType(), rebaseables, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.methodNameTransformer);
        return TypeWriter.Default.forRebasing(methodRegistry, this.auxiliaryTypes, this.fieldRegistry.compile(methodRegistry.getInstrumentedType()), this.recordComponentRegistry.compile(methodRegistry.getInstrumentedType()), this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.annotationValueFilterFactory, this.annotationRetention, this.auxiliaryTypeNamingStrategy, this.implementationContextFactory, this.typeValidation, this.classReaderFactory, this.classWriterFactory, TypePool.Explicit.wrap(this.instrumentedType, this.auxiliaryTypes, typePool), this.originalType, this.classFileLocator, methodRebaseResolver);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.methodNameTransformer.equals(((RebaseDynamicTypeBuilder)o).methodNameTransformer)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.methodNameTransformer.hashCode();
    }
}
