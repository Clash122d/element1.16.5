// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.sequences.Sequence;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationMapper;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class LazyJavaAnnotations implements Annotations
{
    @NotNull
    private final LazyJavaResolverContext c;
    @NotNull
    private final JavaAnnotationOwner annotationOwner;
    private final boolean areAnnotationsFreshlySupported;
    @NotNull
    private final MemoizedFunctionToNullable<JavaAnnotation, AnnotationDescriptor> annotationDescriptors;
    
    public LazyJavaAnnotations(@NotNull final LazyJavaResolverContext c, @NotNull final JavaAnnotationOwner annotationOwner, final boolean areAnnotationsFreshlySupported) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        this.c = c;
        this.annotationOwner = annotationOwner;
        this.areAnnotationsFreshlySupported = areAnnotationsFreshlySupported;
        this.annotationDescriptors = this.c.getComponents().getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super JavaAnnotation, ? extends AnnotationDescriptor>)new LazyJavaAnnotations$$Lambda$0(this));
    }
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final JavaAnnotation annotation = this.annotationOwner.findAnnotation(fqName);
        AnnotationDescriptor mappedJavaAnnotation;
        if (annotation == null || (mappedJavaAnnotation = this.annotationDescriptors.invoke(annotation)) == null) {
            mappedJavaAnnotation = JavaAnnotationMapper.INSTANCE.findMappedJavaAnnotation(fqName, this.annotationOwner, this.c);
        }
        return mappedJavaAnnotation;
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt___SequencesKt.filterNotNull((Sequence<? extends AnnotationDescriptor>)SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.annotationOwner.getAnnotations()), (Function1<? super Object, ? extends T>)this.annotationDescriptors), (T)JavaAnnotationMapper.INSTANCE.findMappedJavaAnnotation(StandardNames.FqNames.deprecated, this.annotationOwner, this.c))).iterator();
    }
    
    @Override
    public boolean isEmpty() {
        return this.annotationOwner.getAnnotations().isEmpty() && !this.annotationOwner.isDeprecatedInJavaDoc();
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        return DefaultImpls.hasAnnotation(this, fqName);
    }
    
    private static final AnnotationDescriptor annotationDescriptors$lambda$0(final LazyJavaAnnotations this$0, final JavaAnnotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        return JavaAnnotationMapper.INSTANCE.mapOrResolveJavaAnnotation(annotation, this$0.c, this$0.areAnnotationsFreshlySupported);
    }
}
