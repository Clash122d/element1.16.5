// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.collectionUtils;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.LinkedHashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nscopeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CollectionUtil.kt\norg/jetbrains/kotlin/utils/CollectionUtilKt\n*L\n1#1,111:1\n4344#2,2:112\n865#3,2:114\n9#4,6:116\n*S KotlinDebug\n*F\n+ 1 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n*L\n85#1:112,2\n88#1:114,2\n109#1:116,6\n*E\n" })
public final class ScopeUtilsKt
{
    @Nullable
    public static final <T> Collection<T> concat(@Nullable final Collection<? extends T> $this$concat, @NotNull final Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (collection.isEmpty()) {
            return (Collection<T>)$this$concat;
        }
        if ($this$concat == null) {
            return (Collection<T>)collection;
        }
        if ($this$concat instanceof LinkedHashSet) {
            ((LinkedHashSet)$this$concat).addAll(collection);
            return (Collection<T>)$this$concat;
        }
        final LinkedHashSet result = new LinkedHashSet((Collection<? extends E>)$this$concat);
        result.addAll(collection);
        return result;
    }
    
    @NotNull
    public static final SmartList<MemberScope> listOfNonEmptyScopes(@NotNull final Iterable<? extends MemberScope> scopes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "scopes"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* scopes */
        //     7: astore_1       
        //     8: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    11: dup            
        //    12: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList.<init>:()V
        //    15: checkcast       Ljava/util/Collection;
        //    18: astore_2        /* destination$iv */
        //    19: iconst_0       
        //    20: istore_3        /* $i$f$filterTo */
        //    21: aload_1         /* $this$filterTo$iv */
        //    22: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    27: astore          4
        //    29: aload           4
        //    31: invokeinterface java/util/Iterator.hasNext:()Z
        //    36: ifeq            91
        //    39: aload           4
        //    41: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    46: astore          element$iv
        //    48: aload           element$iv
        //    50: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    53: astore          it
        //    55: iconst_0       
        //    56: istore          $i$a$-filterTo-ScopeUtilsKt$listOfNonEmptyScopes$2
        //    58: aload           it
        //    60: ifnull          75
        //    63: aload           it
        //    65: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope$Empty.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope$Empty;
        //    68: if_acmpeq       75
        //    71: iconst_1       
        //    72: goto            76
        //    75: iconst_0       
        //    76: ifeq            29
        //    79: aload_2         /* destination$iv */
        //    80: aload           element$iv
        //    82: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    87: pop            
        //    88: goto            29
        //    91: aload_2         /* destination$iv */
        //    92: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    95: areturn        
        //    Signature:
        //  (Ljava/lang/Iterable<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;>;
        //    StackMapTable: 00 04 FF 00 1D 00 05 00 00 07 00 1C 00 07 00 40 00 00 FC 00 2D 07 00 04 40 01 F8 00 0E
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
