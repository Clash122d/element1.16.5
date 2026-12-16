// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.RecordComponentRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldRegistry;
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
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType.Builder.AbstractBase;

@HashCodeAndEqualsPlugin.Enhance
public class SubclassDynamicTypeBuilder<T> extends Adapter<T>
{
    private final ConstructorStrategy constructorStrategy;
    
    public SubclassDynamicTypeBuilder(final InstrumentedType.WithFlexibleName instrumentedType, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final ConstructorStrategy constructorStrategy) {
        this(instrumentedType, new FieldRegistry.Default(), new MethodRegistry.Default(), new RecordComponentRegistry.Default(), TypeAttributeAppender.ForInstrumentedType.INSTANCE, AsmVisitorWrapper.NoOp.INSTANCE, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, Collections.emptyList(), constructorStrategy);
    }
    
    protected SubclassDynamicTypeBuilder(final InstrumentedType.WithFlexibleName instrumentedType, final FieldRegistry fieldRegistry, final MethodRegistry methodRegistry, final RecordComponentRegistry recordComponentRegistry, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<? extends DynamicType> auxiliaryTypes, final ConstructorStrategy constructorStrategy) {
        super(instrumentedType, fieldRegistry, methodRegistry, recordComponentRegistry, typeAttributeAppender, asmVisitorWrapper, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, auxiliaryTypes);
        this.constructorStrategy = constructorStrategy;
    }
    
    @Override
    protected DynamicType.Builder<T> materialize(final InstrumentedType.WithFlexibleName instrumentedType, final FieldRegistry fieldRegistry, final MethodRegistry methodRegistry, final RecordComponentRegistry recordComponentRegistry, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<? extends DynamicType> auxiliaryTypes) {
        return new SubclassDynamicTypeBuilder(instrumentedType, fieldRegistry, methodRegistry, recordComponentRegistry, typeAttributeAppender, asmVisitorWrapper, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, auxiliaryTypes, this.constructorStrategy);
    }
    
    @Override
    protected TypeWriter<T> toTypeWriter() {
        return this.toTypeWriter(TypePool.ClassLoading.ofSystemLoader());
    }
    
    @Override
    protected TypeWriter<T> toTypeWriter(final TypePool typePool) {
        final MethodRegistry.Compiled methodRegistry = this.constructorStrategy.inject(this.instrumentedType, this.methodRegistry).prepare(this.applyConstructorStrategy(this.instrumentedType), this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, new InstrumentableMatcher(this.ignoredMethods)).compile(SubclassImplementationTarget.Factory.SUPER_CLASS, this.classFileVersion);
        return TypeWriter.Default.forCreation(methodRegistry, this.auxiliaryTypes, this.fieldRegistry.compile(methodRegistry.getInstrumentedType()), this.recordComponentRegistry.compile(methodRegistry.getInstrumentedType()), this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.annotationValueFilterFactory, this.annotationRetention, this.auxiliaryTypeNamingStrategy, this.implementationContextFactory, this.typeValidation, this.classReaderFactory, this.classWriterFactory, TypePool.Explicit.wrap(this.instrumentedType, this.auxiliaryTypes, typePool));
    }
    
    private InstrumentedType applyConstructorStrategy(InstrumentedType instrumentedType) {
        if (!instrumentedType.isInterface()) {
            for (final MethodDescription.Token token : this.constructorStrategy.extractConstructors(instrumentedType)) {
                instrumentedType = instrumentedType.withMethod(token);
            }
        }
        return instrumentedType;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.constructorStrategy.equals(((SubclassDynamicTypeBuilder)o).constructorStrategy)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.constructorStrategy.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class InstrumentableMatcher implements LatentMatcher<MethodDescription>
    {
        private final LatentMatcher<? super MethodDescription> ignoredMethods;
        
        protected InstrumentableMatcher(final LatentMatcher<? super MethodDescription> ignoredMethods) {
            this.ignoredMethods = ignoredMethods;
        }
        
        public ElementMatcher<? super MethodDescription> resolve(final TypeDescription typeDescription) {
            return ElementMatchers.isVirtual().and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isFinal())).and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(typeDescription)).and(ElementMatchers.not((ElementMatcher<? super Object>)this.ignoredMethods.resolve(typeDescription))).or((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(typeDescription));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.ignoredMethods.equals(((InstrumentableMatcher)o).ignoredMethods));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.ignoredMethods.hashCode();
        }
    }
}
