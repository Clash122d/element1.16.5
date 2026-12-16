// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/TypeEnhancementInfo\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,347:1\n462#2:348\n412#2:349\n1246#3,4:350\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/TypeEnhancementInfo\n*L\n28#1:348\n28#1:349\n28#1:350,4\n*E\n" })
public final class TypeEnhancementInfo
{
    @NotNull
    private final Map<Integer, JavaTypeQualifiers> map;
    
    public TypeEnhancementInfo(@NotNull final Map<Integer, JavaTypeQualifiers> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.map = map;
    }
    
    @NotNull
    public final Map<Integer, JavaTypeQualifiers> getMap() {
        return this.map;
    }
    
    @NotNull
    public final TypeEnhancementInfo copyForWarnings() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo.map:Ljava/util/Map;
        //     4: astore_1        /* $this$mapValues$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$mapValues */
        //     7: aload_1         /* $this$mapValues$iv */
        //     8: astore_3       
        //     9: new             Ljava/util/LinkedHashMap;
        //    12: dup            
        //    13: aload_1         /* $this$mapValues$iv */
        //    14: invokeinterface java/util/Map.size:()I
        //    19: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    22: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    25: checkcast       Ljava/util/Map;
        //    28: astore          destination$iv$iv
        //    30: iconst_0       
        //    31: istore          $i$f$mapValuesTo
        //    33: aload_3         /* $this$mapValuesTo$iv$iv */
        //    34: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    39: checkcast       Ljava/lang/Iterable;
        //    42: astore          $this$associateByTo$iv$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$associateByTo
        //    47: aload           $this$associateByTo$iv$iv$iv
        //    49: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    54: astore          8
        //    56: aload           8
        //    58: invokeinterface java/util/Iterator.hasNext:()Z
        //    63: ifeq            150
        //    66: aload           8
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: astore          element$iv$iv$iv
        //    75: aload           destination$iv$iv
        //    77: aload           element$iv$iv$iv
        //    79: checkcast       Ljava/util/Map$Entry;
        //    82: astore          10
        //    84: astore          11
        //    86: iconst_0       
        //    87: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //    89: aload           it$iv$iv
        //    91: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    96: aload           11
        //    98: swap           
        //    99: aload           element$iv$iv$iv
        //   101: checkcast       Ljava/util/Map$Entry;
        //   104: astore          13
        //   106: astore          16
        //   108: astore          15
        //   110: iconst_0       
        //   111: istore          $i$a$-mapValues-TypeEnhancementInfo$copyForWarnings$1
        //   113: aload           it
        //   115: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   120: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   123: aconst_null    
        //   124: aconst_null    
        //   125: iconst_0       
        //   126: iconst_1       
        //   127: bipush          7
        //   129: aconst_null    
        //   130: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.copy$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   133: astore          17
        //   135: aload           15
        //   137: aload           16
        //   139: aload           17
        //   141: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   146: pop            
        //   147: goto            56
        //   150: aload           destination$iv$iv
        //   152: nop            
        //   153: nop            
        //   154: astore          18
        //   156: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   159: dup            
        //   160: aload           18
        //   162: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo.<init>:(Ljava/util/Map;)V
        //   165: areturn        
        //    StackMapTable: 00 02 FF 00 38 00 09 00 00 00 00 07 00 0C 00 00 00 07 00 42 00 00 FF 00 5D 00 05 00 00 00 00 07 00 0C 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
