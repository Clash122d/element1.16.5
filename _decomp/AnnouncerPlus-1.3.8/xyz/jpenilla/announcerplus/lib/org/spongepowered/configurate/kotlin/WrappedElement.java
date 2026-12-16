// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin;

import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.annotation.Annotation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KAnnotatedElement;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.lang.reflect.AnnotatedElement;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J'\u0010\u0005\u001a\u0004\u0018\u0001H\u0006\"\b\b\u0000\u0010\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\tH\u0016¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/WrappedElement;", "Ljava/lang/reflect/AnnotatedElement;", "backing", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KAnnotatedElement;", "(Lkotlin/reflect/KAnnotatedElement;)V", "getAnnotation", "T", "", "annotationClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;", "getAnnotations", "", "()[Ljava/lang/annotation/Annotation;", "getDeclaredAnnotations", "extra-kotlin" })
final class WrappedElement implements AnnotatedElement
{
    private final KAnnotatedElement backing;
    
    @Nullable
    @Override
    public <T extends Annotation> T getAnnotation(@NotNull final Class<T> annotationClass) {
        Intrinsics.checkNotNullParameter(annotationClass, "annotationClass");
        final Iterable $this$firstOrNull$iv = this.backing.getAnnotations();
        final int $i$f$firstOrNull = 0;
        for (final Object element$iv : $this$firstOrNull$iv) {
            final Annotation it = (Annotation)element$iv;
            final int n = 0;
            if (Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it)), annotationClass)) {
                final Object o = element$iv;
                return (T)o;
            }
        }
        final Object o = null;
        return (T)o;
    }
    
    @NotNull
    @Override
    public Annotation[] getAnnotations() {
        final Collection $this$toTypedArray$iv = this.backing.getAnnotations();
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        final Annotation[] array = thisCollection$iv.toArray(new Annotation[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return array;
    }
    
    @NotNull
    @Override
    public Annotation[] getDeclaredAnnotations() {
        return this.getAnnotations();
    }
    
    public WrappedElement(@NotNull final KAnnotatedElement backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        this.backing = backing;
    }
}
