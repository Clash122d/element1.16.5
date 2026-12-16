// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nFakePureImplementationsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FakePureImplementationsProvider.kt\norg/jetbrains/kotlin/load/java/FakePureImplementationsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,38:1\n1293#2,4:39\n11102#3:43\n11437#3,3:44\n126#4:47\n153#4,3:48\n*S KotlinDebug\n*F\n+ 1 FakePureImplementationsProvider.kt\norg/jetbrains/kotlin/load/java/FakePureImplementationsProvider\n*L\n18#1:39,4\n36#1:43\n36#1:44,3\n32#1:47\n32#1:48,3\n*E\n" })
public final class FakePureImplementationsProvider
{
    @NotNull
    public static final FakePureImplementationsProvider INSTANCE;
    @NotNull
    private static final Map<ClassId, ClassId> pureImplementationsClassIds;
    @NotNull
    private static final Map<FqName, FqName> pureImplementationsFqNames;
    
    private FakePureImplementationsProvider() {
    }
    
    @Nullable
    public final FqName getPurelyImplementedInterface(@NotNull final FqName classFqName) {
        Intrinsics.checkNotNullParameter(classFqName, "classFqName");
        return FakePureImplementationsProvider.pureImplementationsFqNames.get(classFqName);
    }
    
    private final void implementedWith(final ClassId $this$implementedWith, final List<ClassId> implementations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore_3       
        //     5: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.pureImplementationsClassIds:Ljava/util/Map;
        //     8: astore          destination$iv
        //    10: iconst_0       
        //    11: istore          $i$f$associateWithTo
        //    13: aload_3         /* $this$associateWithTo$iv */
        //    14: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    19: astore          6
        //    21: aload           6
        //    23: invokeinterface java/util/Iterator.hasNext:()Z
        //    28: ifeq            76
        //    31: aload           6
        //    33: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    38: astore          element$iv
        //    40: aload           destination$iv
        //    42: aload           element$iv
        //    44: aload           element$iv
        //    46: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    49: astore          8
        //    51: astore          11
        //    53: astore          10
        //    55: iconst_0       
        //    56: istore          $i$a$-associateWithTo-FakePureImplementationsProvider$implementedWith$1
        //    58: aload_1         /* $this$implementedWith */
        //    59: astore          12
        //    61: aload           10
        //    63: aload           11
        //    65: aload           12
        //    67: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    72: pop            
        //    73: goto            21
        //    76: nop            
        //    77: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;>;)V
        //    StackMapTable: 00 02 FF 00 15 00 07 00 07 00 11 00 00 07 00 0C 00 07 00 40 00 00 FF 00 36 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final List<ClassId> fqNameListOf(final String... names) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* $this$map$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$map */
        //     4: aload_2         /* $this$map$iv */
        //     5: astore          4
        //     7: new             Ljava/util/ArrayList;
        //    10: dup            
        //    11: aload_2         /* $this$map$iv */
        //    12: arraylength    
        //    13: invokespecial   java/util/ArrayList.<init>:(I)V
        //    16: checkcast       Ljava/util/Collection;
        //    19: astore          destination$iv$iv
        //    21: iconst_0       
        //    22: istore          $i$f$mapTo
        //    24: iconst_0       
        //    25: istore          7
        //    27: aload           $this$mapTo$iv$iv
        //    29: arraylength    
        //    30: istore          8
        //    32: iload           7
        //    34: iload           8
        //    36: if_icmpge       87
        //    39: aload           $this$mapTo$iv$iv
        //    41: iload           7
        //    43: aaload         
        //    44: astore          item$iv$iv
        //    46: aload           destination$iv$iv
        //    48: aload           item$iv$iv
        //    50: astore          10
        //    52: astore          12
        //    54: iconst_0       
        //    55: istore          $i$a$-map-FakePureImplementationsProvider$fqNameListOf$1
        //    57: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //    60: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    63: dup            
        //    64: aload           it
        //    66: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //    69: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    72: aload           12
        //    74: swap           
        //    75: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    80: pop            
        //    81: iinc            7, 1
        //    84: goto            32
        //    87: aload           destination$iv$iv
        //    89: checkcast       Ljava/util/List;
        //    92: nop            
        //    93: areturn        
        //    Signature:
        //  ([Ljava/lang/String;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;>;
        //    StackMapTable: 00 02 FF 00 20 00 09 00 00 00 00 07 00 65 07 00 63 00 01 01 00 00 FF 00 36 00 06 00 00 00 00 00 07 00 63 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.<init>:()V
        //     7: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //    10: new             Ljava/util/LinkedHashMap;
        //    13: dup            
        //    14: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    17: checkcast       Ljava/util/Map;
        //    20: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.pureImplementationsClassIds:Ljava/util/Map;
        //    23: nop            
        //    24: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //    27: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    30: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.getMutableList:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    33: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //    36: iconst_2       
        //    37: anewarray       Ljava/lang/String;
        //    40: astore_0       
        //    41: aload_0        
        //    42: iconst_0       
        //    43: ldc             "java.util.ArrayList"
        //    45: aastore        
        //    46: aload_0        
        //    47: iconst_1       
        //    48: ldc             "java.util.LinkedList"
        //    50: aastore        
        //    51: aload_0        
        //    52: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.fqNameListOf:([Ljava/lang/String;)Ljava/util/List;
        //    55: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.implementedWith:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Ljava/util/List;)V
        //    58: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //    61: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    64: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.getMutableSet:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    67: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //    70: iconst_3       
        //    71: anewarray       Ljava/lang/String;
        //    74: astore_0       
        //    75: aload_0        
        //    76: iconst_0       
        //    77: ldc             "java.util.HashSet"
        //    79: aastore        
        //    80: aload_0        
        //    81: iconst_1       
        //    82: ldc             "java.util.TreeSet"
        //    84: aastore        
        //    85: aload_0        
        //    86: iconst_2       
        //    87: ldc             "java.util.LinkedHashSet"
        //    89: aastore        
        //    90: aload_0        
        //    91: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.fqNameListOf:([Ljava/lang/String;)Ljava/util/List;
        //    94: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.implementedWith:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Ljava/util/List;)V
        //    97: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //   100: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   103: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.getMutableMap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   106: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //   109: iconst_5       
        //   110: anewarray       Ljava/lang/String;
        //   113: astore_0       
        //   114: aload_0        
        //   115: iconst_0       
        //   116: ldc             "java.util.HashMap"
        //   118: aastore        
        //   119: aload_0        
        //   120: iconst_1       
        //   121: ldc             "java.util.TreeMap"
        //   123: aastore        
        //   124: aload_0        
        //   125: iconst_2       
        //   126: ldc             "java.util.LinkedHashMap"
        //   128: aastore        
        //   129: aload_0        
        //   130: iconst_3       
        //   131: ldc             "java.util.concurrent.ConcurrentHashMap"
        //   133: aastore        
        //   134: aload_0        
        //   135: iconst_4       
        //   136: ldc             "java.util.concurrent.ConcurrentSkipListMap"
        //   138: aastore        
        //   139: aload_0        
        //   140: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.fqNameListOf:([Ljava/lang/String;)Ljava/util/List;
        //   143: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.implementedWith:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Ljava/util/List;)V
        //   146: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //   149: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   152: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   155: dup            
        //   156: ldc             "java.util.function.Function"
        //   158: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //   161: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   164: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //   167: iconst_1       
        //   168: anewarray       Ljava/lang/String;
        //   171: astore_0       
        //   172: aload_0        
        //   173: iconst_0       
        //   174: ldc             "java.util.function.UnaryOperator"
        //   176: aastore        
        //   177: aload_0        
        //   178: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.fqNameListOf:([Ljava/lang/String;)Ljava/util/List;
        //   181: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.implementedWith:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Ljava/util/List;)V
        //   184: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //   187: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   190: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   193: dup            
        //   194: ldc             "java.util.function.BiFunction"
        //   196: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //   199: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   202: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
        //   205: iconst_1       
        //   206: anewarray       Ljava/lang/String;
        //   209: astore_0       
        //   210: aload_0        
        //   211: iconst_0       
        //   212: ldc             "java.util.function.BinaryOperator"
        //   214: aastore        
        //   215: aload_0        
        //   216: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.fqNameListOf:([Ljava/lang/String;)Ljava/util/List;
        //   219: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.implementedWith:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Ljava/util/List;)V
        //   222: nop            
        //   223: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.pureImplementationsClassIds:Ljava/util/Map;
        //   226: astore_0        /* $this$map$iv */
        //   227: iconst_0       
        //   228: istore_1        /* $i$f$map */
        //   229: aload_0         /* $this$map$iv */
        //   230: astore_2       
        //   231: new             Ljava/util/ArrayList;
        //   234: dup            
        //   235: aload_0         /* $this$map$iv */
        //   236: invokeinterface java/util/Map.size:()I
        //   241: invokespecial   java/util/ArrayList.<init>:(I)V
        //   244: checkcast       Ljava/util/Collection;
        //   247: astore_3        /* destination$iv$iv */
        //   248: iconst_0       
        //   249: istore          $i$f$mapTo
        //   251: aload_2         /* $this$mapTo$iv$iv */
        //   252: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   257: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   262: astore          5
        //   264: aload           5
        //   266: invokeinterface java/util/Iterator.hasNext:()Z
        //   271: ifeq            345
        //   274: aload           5
        //   276: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   281: checkcast       Ljava/util/Map$Entry;
        //   284: astore          item$iv$iv
        //   286: aload_3         /* destination$iv$iv */
        //   287: aload           item$iv$iv
        //   289: astore          7
        //   291: astore          11
        //   293: iconst_0       
        //   294: istore          $i$a$-map-FakePureImplementationsProvider$pureImplementationsFqNames$1
        //   296: aload           7
        //   298: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   303: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   306: astore          key
        //   308: aload           7
        //   310: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   315: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   318: astore          value
        //   320: aload           key
        //   322: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   325: aload           value
        //   327: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   330: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   333: aload           11
        //   335: swap           
        //   336: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   341: pop            
        //   342: goto            264
        //   345: aload_3         /* destination$iv$iv */
        //   346: checkcast       Ljava/util/List;
        //   349: nop            
        //   350: checkcast       Ljava/lang/Iterable;
        //   353: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   356: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.pureImplementationsFqNames:Ljava/util/Map;
        //   359: return         
        //    StackMapTable: 00 02 FF 01 08 00 06 00 00 00 07 00 63 00 07 00 40 00 00 F9 00 50
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
