// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Collection;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/FilteredAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n774#2:124\n865#2,2:125\n1755#2,3:127\n*S KotlinDebug\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/FilteredAnnotations\n*L\n69#1:124\n69#1:125,2\n72#1:127,3\n*E\n" })
public final class FilteredAnnotations implements Annotations
{
    @NotNull
    private final Annotations delegate;
    private final boolean isDefinitelyNewInference;
    @NotNull
    private final Function1<FqName, Boolean> fqNameFilter;
    
    public FilteredAnnotations(@NotNull final Annotations delegate, final boolean isDefinitelyNewInference, @NotNull final Function1<? super FqName, Boolean> fqNameFilter) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
        this.delegate = delegate;
        this.isDefinitelyNewInference = isDefinitelyNewInference;
        this.fqNameFilter = (Function1<FqName, Boolean>)fqNameFilter;
    }
    
    public FilteredAnnotations(@NotNull final Annotations delegate, @NotNull final Function1<? super FqName, Boolean> fqNameFilter) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
        this(delegate, false, fqNameFilter);
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.fqNameFilter.invoke(fqName) && this.delegate.hasAnnotation(fqName);
    }
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.fqNameFilter.invoke(fqName) ? this.delegate.findAnnotation(fqName) : null;
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/FilteredAnnotations.delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1        /* $this$filter$iv */
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$filter */
        //    10: aload_1         /* $this$filter$iv */
        //    11: astore_3       
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: invokespecial   java/util/ArrayList.<init>:()V
        //    19: checkcast       Ljava/util/Collection;
        //    22: astore          destination$iv$iv
        //    24: iconst_0       
        //    25: istore          $i$f$filterTo
        //    27: aload_3         /* $this$filterTo$iv$iv */
        //    28: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    33: astore          6
        //    35: aload           6
        //    37: invokeinterface java/util/Iterator.hasNext:()Z
        //    42: ifeq            86
        //    45: aload           6
        //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    52: astore          element$iv$iv
        //    54: aload           element$iv$iv
        //    56: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    59: astore          p0
        //    61: iconst_0       
        //    62: istore          $i$a$-filter-FilteredAnnotations$iterator$1
        //    64: aload_0         /* this */
        //    65: aload           p0
        //    67: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/FilteredAnnotations.shouldBeReturned:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Z
        //    70: ifeq            35
        //    73: aload           destination$iv$iv
        //    75: aload           element$iv$iv
        //    77: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    82: pop            
        //    83: goto            35
        //    86: aload           destination$iv$iv
        //    88: checkcast       Ljava/util/List;
        //    91: nop            
        //    92: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    97: areturn        
        //    Signature:
        //  ()Ljava/util/Iterator<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;>;
        //    StackMapTable: 00 02 FF 00 23 00 07 07 00 02 00 00 00 07 00 53 00 07 00 57 00 00 FF 00 32 00 05 00 00 00 00 07 00 53 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isEmpty() {
        final Iterable $this$any$iv = this.delegate;
        final int $i$f$any = 0;
        boolean b = false;
        Label_0084: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final AnnotationDescriptor p0 = (AnnotationDescriptor)element$iv;
                    final int n = 0;
                    if (this.shouldBeReturned(p0)) {
                        b = true;
                        break Label_0084;
                    }
                }
                b = false;
            }
        }
        final boolean condition = b;
        return this.isDefinitelyNewInference ? (!condition) : condition;
    }
    
    private final boolean shouldBeReturned(final AnnotationDescriptor annotation) {
        final FqName fqName = annotation.getFqName();
        final int n = 0;
        return fqName != null && this.fqNameFilter.invoke(fqName);
    }
}
