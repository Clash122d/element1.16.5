// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nKotlinTypeRefiner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypeRefiner.kt\norg/jetbrains/kotlin/types/checker/KotlinTypeRefinerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1557#2:91\n1628#2,3:92\n*S KotlinDebug\n*F\n+ 1 KotlinTypeRefiner.kt\norg/jetbrains/kotlin/types/checker/KotlinTypeRefinerKt\n*L\n78#1:91\n78#1:92,3\n*E\n" })
public final class KotlinTypeRefinerKt
{
    @NotNull
    private static final ModuleCapability<Ref<TypeRefinementSupport>> REFINER_CAPABILITY;
    
    @NotNull
    public static final List<KotlinType> refineTypes(@NotNull final KotlinTypeRefiner $this$refineTypes, @NotNull final Iterable<? extends KotlinType> types) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* types */
        //     7: ldc             "types"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* types */
        //    13: astore_2        /* $this$map$iv */
        //    14: iconst_0       
        //    15: istore_3        /* $i$f$map */
        //    16: aload_2         /* $this$map$iv */
        //    17: astore          4
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: aload_2         /* $this$map$iv */
        //    24: bipush          10
        //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    29: invokespecial   java/util/ArrayList.<init>:(I)V
        //    32: checkcast       Ljava/util/Collection;
        //    35: astore          destination$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$mapTo
        //    40: aload           $this$mapTo$iv$iv
        //    42: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    47: astore          7
        //    49: aload           7
        //    51: invokeinterface java/util/Iterator.hasNext:()Z
        //    56: ifeq            103
        //    59: aload           7
        //    61: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    66: astore          item$iv$iv
        //    68: aload           destination$iv$iv
        //    70: aload           item$iv$iv
        //    72: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    75: astore          9
        //    77: astore          11
        //    79: iconst_0       
        //    80: istore          $i$a$-map-KotlinTypeRefinerKt$refineTypes$1
        //    82: aload_0         /* $this$refineTypes */
        //    83: aload           it
        //    85: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner.refineType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    91: aload           11
        //    93: swap           
        //    94: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    99: pop            
        //   100: goto            49
        //   103: aload           destination$iv$iv
        //   105: checkcast       Ljava/util/List;
        //   108: nop            
        //   109: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;Ljava/lang/Iterable<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 02 FF 00 31 00 08 07 00 2F 00 00 00 00 07 00 27 00 07 00 31 00 00 FF 00 35 00 06 00 00 00 00 00 07 00 27 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final ModuleCapability<Ref<TypeRefinementSupport>> getREFINER_CAPABILITY() {
        return KotlinTypeRefinerKt.REFINER_CAPABILITY;
    }
    
    static {
        REFINER_CAPABILITY = new ModuleCapability<Ref<TypeRefinementSupport>>("KotlinTypeRefiner");
    }
}
