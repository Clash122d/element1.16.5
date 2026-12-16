// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Iterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/CompositeAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,123:1\n1734#2,3:124\n1368#2:129\n1454#2,5:130\n1251#3,2:127\n*S KotlinDebug\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/CompositeAnnotations\n*L\n105#1:124,3\n112#1:129\n112#1:130,5\n107#1:127,2\n*E\n" })
public final class CompositeAnnotations implements Annotations
{
    @NotNull
    private final List<Annotations> delegates;
    
    public CompositeAnnotations(@NotNull final List<? extends Annotations> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.delegates = (List<Annotations>)delegates;
    }
    
    public CompositeAnnotations(@NotNull final Annotations... delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this(ArraysKt___ArraysKt.toList(delegates));
    }
    
    @Override
    public boolean isEmpty() {
        final Iterable $this$all$iv = this.delegates;
        final int $i$f$all = 0;
        boolean b;
        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            b = true;
        }
        else {
            for (final Object element$iv : $this$all$iv) {
                final Annotations it = (Annotations)element$iv;
                final int n = 0;
                if (!it.isEmpty()) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final Sequence $this$any$iv = CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.delegates);
        final int $i$f$any = 0;
        for (final Object element$iv : $this$any$iv) {
            final Annotations it = (Annotations)element$iv;
            final int n = 0;
            if (it.hasAnnotation(fqName)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.delegates), (Function1<? super Object, ? extends AnnotationDescriptor>)new CompositeAnnotations$$Lambda$0(fqName)));
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt___SequencesKt.flatMap(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.delegates), (Function1<? super Object, ? extends Sequence<? extends AnnotationDescriptor>>)CompositeAnnotations$$Lambda$1.INSTANCE).iterator();
    }
    
    private static final AnnotationDescriptor findAnnotation$lambda$2(final FqName $fqName, final Annotations it) {
        Intrinsics.checkNotNullParameter($fqName, "$fqName");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.findAnnotation($fqName);
    }
    
    private static final Sequence iterator$lambda$4(final Annotations it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt___CollectionsKt.asSequence((Iterable<?>)it);
    }
}
