// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import java.util.List;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nPackageFragmentProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackageFragmentProviderImpl.kt\norg/jetbrains/kotlin/descriptors/PackageFragmentProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n865#2,2:43\n2632#2,3:45\n774#2:48\n865#2,2:49\n*S KotlinDebug\n*F\n+ 1 PackageFragmentProviderImpl.kt\norg/jetbrains/kotlin/descriptors/PackageFragmentProviderImpl\n*L\n26#1:43,2\n30#1:45,3\n34#1:48\n34#1:49,2\n*E\n" })
public final class PackageFragmentProviderImpl implements PackageFragmentProviderOptimized
{
    @NotNull
    private final Collection<PackageFragmentDescriptor> packageFragments;
    
    public PackageFragmentProviderImpl(@NotNull final Collection<? extends PackageFragmentDescriptor> packageFragments) {
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        this.packageFragments = (Collection<PackageFragmentDescriptor>)packageFragments;
    }
    
    @Override
    public void collectPackageFragments(@NotNull final FqName fqName, @NotNull final Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        final Iterable $this$filterTo$iv = this.packageFragments;
        final int $i$f$filterTo = 0;
        for (final Object element$iv : $this$filterTo$iv) {
            final PackageFragmentDescriptor it = (PackageFragmentDescriptor)element$iv;
            final int n = 0;
            if (Intrinsics.areEqual(it.getFqName(), fqName)) {
                packageFragments.add((PackageFragmentDescriptor)element$iv);
            }
        }
    }
    
    @Override
    public boolean isEmpty(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final Iterable $this$none$iv = this.packageFragments;
        final int $i$f$none = 0;
        boolean b;
        if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
            b = true;
        }
        else {
            for (final Object element$iv : $this$none$iv) {
                final PackageFragmentDescriptor it = (PackageFragmentDescriptor)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual(it.getFqName(), fqName)) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    @Deprecated(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    @Override
    @java.lang.Deprecated
    public List<PackageFragmentDescriptor> getPackageFragments(@NotNull final FqName fqName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "fqName"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProviderImpl.packageFragments:Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_2        /* $this$filter$iv */
        //    14: iconst_0       
        //    15: istore_3        /* $i$f$filter */
        //    16: aload_2         /* $this$filter$iv */
        //    17: astore          4
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: invokespecial   java/util/ArrayList.<init>:()V
        //    26: checkcast       Ljava/util/Collection;
        //    29: astore          destination$iv$iv
        //    31: iconst_0       
        //    32: istore          $i$f$filterTo
        //    34: aload           $this$filterTo$iv$iv
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          7
        //    43: aload           7
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            99
        //    53: aload           7
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv$iv
        //    62: aload           element$iv$iv
        //    64: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //    67: astore          it
        //    69: iconst_0       
        //    70: istore          $i$a$-filter-PackageFragmentProviderImpl$getPackageFragments$1
        //    72: aload           it
        //    74: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor.getFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    79: aload_1         /* fqName */
        //    80: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    83: ifeq            43
        //    86: aload           destination$iv$iv
        //    88: aload           element$iv$iv
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: goto            43
        //    99: aload           destination$iv$iv
        //   101: checkcast       Ljava/util/List;
        //   104: nop            
        //   105: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;>;
        //    StackMapTable: 00 02 FF 00 2B 00 08 00 07 00 2C 00 00 00 07 00 2E 00 07 00 30 00 00 FF 00 37 00 06 00 00 00 00 00 07 00 2E 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection)SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.packageFragments), (Function1<? super Object, ?>)PackageFragmentProviderImpl$$Lambda$0.INSTANCE), (Function1<?, Boolean>)new PackageFragmentProviderImpl$$Lambda$1(fqName)));
    }
    
    private static final FqName getSubPackagesOf$lambda$3(final PackageFragmentDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFqName();
    }
    
    private static final boolean getSubPackagesOf$lambda$4(final FqName $fqName, final FqName it) {
        Intrinsics.checkNotNullParameter($fqName, "$fqName");
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isRoot() && Intrinsics.areEqual(it.parent(), $fqName);
    }
}
