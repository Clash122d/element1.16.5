// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.List;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMappedMarker;

public interface Annotations extends Iterable<AnnotationDescriptor>, KMappedMarker
{
    @NotNull
    public static final Companion Companion = Annotations.Companion.$$INSTANCE;
    
    boolean isEmpty();
    
    @Nullable
    AnnotationDescriptor findAnnotation(@NotNull final FqName p0);
    
    boolean hasAnnotation(@NotNull final FqName p0);
    
    @SourceDebugExtension({ "SMAP\nAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/Annotations$DefaultImpls\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n295#2,2:124\n*S KotlinDebug\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/Annotations$DefaultImpls\n*L\n29#1:124,2\n*E\n" })
    public static final class DefaultImpls
    {
        @Nullable
        public static AnnotationDescriptor findAnnotation(@NotNull final Annotations $this, @NotNull final FqName fqName) {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            final Iterable $this$firstOrNull$iv = $this;
            final int $i$f$firstOrNull = 0;
            for (final Object element$iv : $this$firstOrNull$iv) {
                final AnnotationDescriptor it = (AnnotationDescriptor)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual(it.getFqName(), fqName)) {
                    final Object o = element$iv;
                    return (AnnotationDescriptor)o;
                }
            }
            final Object o = null;
            return (AnnotationDescriptor)o;
        }
        
        public static boolean hasAnnotation(@NotNull final Annotations $this, @NotNull final FqName fqName) {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            return $this.findAnnotation(fqName) != null;
        }
    }
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final Annotations EMPTY;
        
        private Companion() {
        }
        
        @NotNull
        public final Annotations getEMPTY() {
            return Companion.EMPTY;
        }
        
        @NotNull
        public final Annotations create(@NotNull final List<? extends AnnotationDescriptor> annotations) {
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            return annotations.isEmpty() ? Companion.EMPTY : new AnnotationsImpl(annotations);
        }
        
        static {
            $$INSTANCE = new Companion();
            EMPTY = (Annotations)new Annotations$Companion$EMPTY.Annotations$Companion$EMPTY$1();
        }
    }
}
