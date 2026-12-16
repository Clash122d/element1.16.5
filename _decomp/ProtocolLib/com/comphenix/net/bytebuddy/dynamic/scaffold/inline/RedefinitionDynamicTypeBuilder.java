// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.dynamic.scaffold.inline;

import com.comphenix.net.bytebuddy.dynamic.scaffold.TypeWriter;
import com.comphenix.net.bytebuddy.pool.TypePool;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;
import java.util.List;
import java.util.Collections;
import com.comphenix.net.bytebuddy.asm.AsmVisitorWrapper;
import com.comphenix.net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import com.comphenix.net.bytebuddy.dynamic.scaffold.RecordComponentRegistry;
import com.comphenix.net.bytebuddy.dynamic.scaffold.MethodRegistry;
import com.comphenix.net.bytebuddy.dynamic.scaffold.FieldRegistry;
import com.comphenix.net.bytebuddy.dynamic.ClassFileLocator;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.matcher.LatentMatcher;
import com.comphenix.net.bytebuddy.utility.AsmClassWriter;
import com.comphenix.net.bytebuddy.utility.AsmClassReader;
import com.comphenix.net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import com.comphenix.net.bytebuddy.dynamic.scaffold.TypeValidation;
import com.comphenix.net.bytebuddy.dynamic.scaffold.MethodGraph;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.implementation.attribute.AnnotationRetention;
import com.comphenix.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import com.comphenix.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import com.comphenix.net.bytebuddy.ClassFileVersion;
import com.comphenix.net.bytebuddy.dynamic.scaffold.InstrumentedType;

public class RedefinitionDynamicTypeBuilder<T> extends AbstractInliningDynamicTypeBuilder<T>
{
    public RedefinitionDynamicTypeBuilder(final InstrumentedType.WithFlexibleName instrumentedType, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final TypeDescription originalType, final ClassFileLocator classFileLocator) {
        this(instrumentedType, new FieldRegistry.Default(), new MethodRegistry.Default(), new RecordComponentRegistry.Default(), annotationRetention.isEnabled() ? new TypeAttributeAppender.ForInstrumentedType.Differentiating(originalType) : TypeAttributeAppender.ForInstrumentedType.INSTANCE, AsmVisitorWrapper.NoOp.INSTANCE, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, Collections.emptyList(), originalType, classFileLocator);
    }
    
    protected RedefinitionDynamicTypeBuilder(final InstrumentedType.WithFlexibleName instrumentedType, final FieldRegistry fieldRegistry, final MethodRegistry methodRegistry, final RecordComponentRegistry recordComponentRegistry, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<? extends DynamicType> auxiliaryTypes, final TypeDescription originalType, final ClassFileLocator classFileLocator) {
        super(instrumentedType, fieldRegistry, methodRegistry, recordComponentRegistry, typeAttributeAppender, asmVisitorWrapper, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, auxiliaryTypes, originalType, classFileLocator);
    }
    
    @Override
    protected DynamicType.Builder<T> materialize(final InstrumentedType.WithFlexibleName instrumentedType, final FieldRegistry fieldRegistry, final MethodRegistry methodRegistry, final RecordComponentRegistry recordComponentRegistry, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<? extends DynamicType> auxiliaryTypes) {
        return new RedefinitionDynamicTypeBuilder(instrumentedType, fieldRegistry, methodRegistry, recordComponentRegistry, typeAttributeAppender, asmVisitorWrapper, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, auxiliaryTypes, this.originalType, this.classFileLocator);
    }
    
    @Override
    protected TypeWriter<T> toTypeWriter(final TypePool typePool) {
        final MethodRegistry.Prepared methodRegistry = this.methodRegistry.prepare(this.instrumentedType, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, InliningImplementationMatcher.of(this.ignoredMethods, this.originalType));
        return TypeWriter.Default.forRedefinition(methodRegistry, this.auxiliaryTypes, this.fieldRegistry.compile(methodRegistry.getInstrumentedType()), this.recordComponentRegistry.compile(methodRegistry.getInstrumentedType()), this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.annotationValueFilterFactory, this.annotationRetention, this.auxiliaryTypeNamingStrategy, this.implementationContextFactory, this.typeValidation, this.classReaderFactory, this.classWriterFactory, TypePool.Explicit.wrap(this.instrumentedType, this.auxiliaryTypes, typePool), this.originalType, this.classFileLocator);
    }
}
