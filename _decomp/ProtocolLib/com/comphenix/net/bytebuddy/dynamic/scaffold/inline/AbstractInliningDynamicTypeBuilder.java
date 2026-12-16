// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.dynamic.scaffold.inline;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.pool.TypePool;
import com.comphenix.net.bytebuddy.dynamic.scaffold.TypeWriter;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;
import java.util.List;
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
import com.comphenix.net.bytebuddy.asm.AsmVisitorWrapper;
import com.comphenix.net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import com.comphenix.net.bytebuddy.dynamic.scaffold.RecordComponentRegistry;
import com.comphenix.net.bytebuddy.dynamic.scaffold.MethodRegistry;
import com.comphenix.net.bytebuddy.dynamic.scaffold.FieldRegistry;
import com.comphenix.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import com.comphenix.net.bytebuddy.dynamic.ClassFileLocator;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.dynamic.DynamicType.Builder.AbstractBase;

@HashCodeAndEqualsPlugin.Enhance
public abstract class AbstractInliningDynamicTypeBuilder<T> extends Adapter<T>
{
    protected final TypeDescription originalType;
    protected final ClassFileLocator classFileLocator;
    
    protected AbstractInliningDynamicTypeBuilder(final InstrumentedType.WithFlexibleName instrumentedType, final FieldRegistry fieldRegistry, final MethodRegistry methodRegistry, final RecordComponentRegistry recordComponentRegistry, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<? extends DynamicType> auxiliaryTypes, final TypeDescription originalType, final ClassFileLocator classFileLocator) {
        super(instrumentedType, fieldRegistry, methodRegistry, recordComponentRegistry, typeAttributeAppender, asmVisitorWrapper, classFileVersion, auxiliaryTypeNamingStrategy, annotationValueFilterFactory, annotationRetention, implementationContextFactory, methodGraphCompiler, typeValidation, visibilityBridgeStrategy, classReaderFactory, classWriterFactory, ignoredMethods, auxiliaryTypes);
        this.originalType = originalType;
        this.classFileLocator = classFileLocator;
    }
    
    @Override
    protected TypeWriter<T> toTypeWriter() {
        return this.toTypeWriter(TypePool.Default.of(this.classFileLocator));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.originalType.equals(((AbstractInliningDynamicTypeBuilder)o).originalType) && this.classFileLocator.equals(((AbstractInliningDynamicTypeBuilder)o).classFileLocator)));
    }
    
    @Override
    public int hashCode() {
        return (super.hashCode() * 31 + this.originalType.hashCode()) * 31 + this.classFileLocator.hashCode();
    }
}
