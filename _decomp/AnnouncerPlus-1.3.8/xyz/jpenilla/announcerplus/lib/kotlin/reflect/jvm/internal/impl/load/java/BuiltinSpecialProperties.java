// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nBuiltinSpecialProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/BuiltinSpecialProperties\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,47:1\n1557#2:48\n1628#2,3:49\n1498#2:52\n1528#2,3:53\n1531#2,3:63\n1246#2,4:68\n1557#2:75\n1628#2,3:76\n381#3,7:56\n462#3:66\n412#3:67\n153#4,3:72\n*S KotlinDebug\n*F\n+ 1 BuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/BuiltinSpecialProperties\n*L\n28#1:48\n28#1:49,3\n29#1:52\n29#1:53,3\n29#1:63,3\n30#1:68,4\n39#1:75\n39#1:76,3\n29#1:56,7\n30#1:66\n30#1:67\n34#1:72,3\n*E\n" })
public final class BuiltinSpecialProperties
{
    @NotNull
    public static final BuiltinSpecialProperties INSTANCE;
    @NotNull
    private static final Map<FqName, Name> PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP;
    @NotNull
    private static final Map<Name, List<Name>> GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP;
    @NotNull
    private static final Set<FqName> GETTER_FQ_NAMES;
    @NotNull
    private static final Set<FqName> SPECIAL_FQ_NAMES;
    @NotNull
    private static final Set<Name> SPECIAL_SHORT_NAMES;
    
    private BuiltinSpecialProperties() {
    }
    
    @NotNull
    public final Map<FqName, Name> getPROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP() {
        return BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP;
    }
    
    @NotNull
    public final Set<FqName> getSPECIAL_FQ_NAMES() {
        return BuiltinSpecialProperties.SPECIAL_FQ_NAMES;
    }
    
    @NotNull
    public final Set<Name> getSPECIAL_SHORT_NAMES() {
        return BuiltinSpecialProperties.SPECIAL_SHORT_NAMES;
    }
    
    @NotNull
    public final List<Name> getPropertyNameCandidatesBySpecialGetterName(@NotNull final Name name1) {
        Intrinsics.checkNotNullParameter(name1, "name1");
        List<Object> emptyList;
        if ((emptyList = (List<Object>)BuiltinSpecialProperties.GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP.get(name1)) == null) {
            emptyList = (List<Object>)CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<Name>)emptyList;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.<init>:()V
        //     7: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties;
        //    10: bipush          8
        //    12: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    15: astore_0       
        //    16: aload_0        
        //    17: iconst_0       
        //    18: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._enum:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //    21: ldc             "name"
        //    23: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialPropertiesKt.access$childSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    26: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    32: aastore        
        //    33: aload_0        
        //    34: iconst_1       
        //    35: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._enum:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //    38: ldc             "ordinal"
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialPropertiesKt.access$childSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    43: ldc             "ordinal"
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    48: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    51: aastore        
        //    52: aload_0        
        //    53: iconst_2       
        //    54: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collection:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    57: ldc             "size"
        //    59: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialPropertiesKt.access$child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    62: ldc             "size"
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    67: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    70: aastore        
        //    71: aload_0        
        //    72: iconst_3       
        //    73: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    76: ldc             "size"
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialPropertiesKt.access$child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    81: ldc             "size"
        //    83: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    86: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    89: aastore        
        //    90: aload_0        
        //    91: iconst_4       
        //    92: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.charSequence:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //    95: ldc             "length"
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialPropertiesKt.access$childSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   100: ldc             "length"
        //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   108: aastore        
        //   109: aload_0        
        //   110: iconst_5       
        //   111: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   114: ldc             "keys"
        //   116: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialPropertiesKt.access$child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   119: ldc             "keySet"
        //   121: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   124: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   127: aastore        
        //   128: aload_0        
        //   129: bipush          6
        //   131: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   134: ldc             "values"
        //   136: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialPropertiesKt.access$child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   139: ldc             "values"
        //   141: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   144: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   147: aastore        
        //   148: aload_0        
        //   149: bipush          7
        //   151: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   154: ldc             "entries"
        //   156: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialPropertiesKt.access$child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   159: ldc             "entrySet"
        //   161: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   164: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   167: aastore        
        //   168: aload_0        
        //   169: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapOf:([Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;)Ljava/util/Map;
        //   172: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP:Ljava/util/Map;
        //   175: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties;
        //   178: pop            
        //   179: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP:Ljava/util/Map;
        //   182: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   187: checkcast       Ljava/lang/Iterable;
        //   190: astore_0       
        //   191: nop            
        //   192: iconst_0       
        //   193: istore_1        /* $i$f$map */
        //   194: aload_0         /* $this$map$iv */
        //   195: astore_2       
        //   196: new             Ljava/util/ArrayList;
        //   199: dup            
        //   200: aload_0         /* $this$map$iv */
        //   201: bipush          10
        //   203: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   206: invokespecial   java/util/ArrayList.<init>:(I)V
        //   209: checkcast       Ljava/util/Collection;
        //   212: astore_3        /* destination$iv$iv */
        //   213: iconst_0       
        //   214: istore          $i$f$mapTo
        //   216: aload_2         /* $this$mapTo$iv$iv */
        //   217: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   222: astore          5
        //   224: aload           5
        //   226: invokeinterface java/util/Iterator.hasNext:()Z
        //   231: ifeq            295
        //   234: aload           5
        //   236: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   241: astore          item$iv$iv
        //   243: aload_3         /* destination$iv$iv */
        //   244: aload           item$iv$iv
        //   246: checkcast       Ljava/util/Map$Entry;
        //   249: astore          7
        //   251: astore          15
        //   253: iconst_0       
        //   254: istore          $i$a$-map-BuiltinSpecialProperties$GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP$1
        //   256: new             Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   259: dup            
        //   260: aload           it
        //   262: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   267: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   270: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   273: aload           it
        //   275: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   280: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   283: aload           15
        //   285: swap           
        //   286: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   291: pop            
        //   292: goto            224
        //   295: aload_3         /* destination$iv$iv */
        //   296: checkcast       Ljava/util/List;
        //   299: nop            
        //   300: checkcast       Ljava/lang/Iterable;
        //   303: astore_0       
        //   304: nop            
        //   305: iconst_0       
        //   306: istore_1        /* $i$f$groupBy */
        //   307: aload_0         /* $this$groupBy$iv */
        //   308: astore_2       
        //   309: new             Ljava/util/LinkedHashMap;
        //   312: dup            
        //   313: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   316: checkcast       Ljava/util/Map;
        //   319: astore_3        /* destination$iv$iv */
        //   320: iconst_0       
        //   321: istore          $i$f$groupByTo
        //   323: aload_2         /* $this$groupByTo$iv$iv */
        //   324: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   329: astore          5
        //   331: aload           5
        //   333: invokeinterface java/util/Iterator.hasNext:()Z
        //   338: ifeq            466
        //   341: aload           5
        //   343: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   348: astore          element$iv$iv
        //   350: aload           element$iv$iv
        //   352: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   355: astore          it
        //   357: iconst_0       
        //   358: istore          $i$a$-groupBy-BuiltinSpecialProperties$GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP$2
        //   360: aload           it
        //   362: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   365: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   368: astore          key$iv$iv
        //   370: aload_3         /* destination$iv$iv */
        //   371: astore          $this$getOrPut$iv$iv$iv
        //   373: iconst_0       
        //   374: istore          $i$f$getOrPut
        //   376: aload           $this$getOrPut$iv$iv$iv
        //   378: aload           key$iv$iv
        //   380: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   385: astore          value$iv$iv$iv
        //   387: aload           value$iv$iv$iv
        //   389: ifnonnull       424
        //   392: iconst_0       
        //   393: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$2$iv$iv
        //   395: new             Ljava/util/ArrayList;
        //   398: dup            
        //   399: invokespecial   java/util/ArrayList.<init>:()V
        //   402: checkcast       Ljava/util/List;
        //   405: astore          answer$iv$iv$iv
        //   407: aload           $this$getOrPut$iv$iv$iv
        //   409: aload           key$iv$iv
        //   411: aload           answer$iv$iv$iv
        //   413: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   418: pop            
        //   419: aload           answer$iv$iv$iv
        //   421: goto            426
        //   424: aload           value$iv$iv$iv
        //   426: nop            
        //   427: checkcast       Ljava/util/List;
        //   430: astore          list$iv$iv
        //   432: aload           list$iv$iv
        //   434: aload           element$iv$iv
        //   436: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   439: astore          8
        //   441: astore          15
        //   443: iconst_0       
        //   444: istore          $i$a$-groupBy-BuiltinSpecialProperties$GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP$3
        //   446: aload           it
        //   448: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   451: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   454: aload           15
        //   456: swap           
        //   457: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   462: pop            
        //   463: goto            331
        //   466: aload_3         /* destination$iv$iv */
        //   467: nop            
        //   468: astore_0        /* $this$groupBy$iv */
        //   469: nop            
        //   470: iconst_0       
        //   471: istore_1        /* $i$f$mapValues */
        //   472: aload_0         /* $this$mapValues$iv */
        //   473: astore_2       
        //   474: new             Ljava/util/LinkedHashMap;
        //   477: dup            
        //   478: aload_0         /* $this$mapValues$iv */
        //   479: invokeinterface java/util/Map.size:()I
        //   484: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //   487: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   490: checkcast       Ljava/util/Map;
        //   493: astore_3        /* destination$iv$iv */
        //   494: iconst_0       
        //   495: istore          $i$f$mapValuesTo
        //   497: aload_2         /* $this$mapValuesTo$iv$iv */
        //   498: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   503: checkcast       Ljava/lang/Iterable;
        //   506: astore          $this$associateByTo$iv$iv$iv
        //   508: iconst_0       
        //   509: istore          $i$f$associateByTo
        //   511: aload           $this$associateByTo$iv$iv$iv
        //   513: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   518: astore          7
        //   520: aload           7
        //   522: invokeinterface java/util/Iterator.hasNext:()Z
        //   527: ifeq            606
        //   530: aload           7
        //   532: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   537: astore          element$iv$iv$iv
        //   539: aload_3         /* destination$iv$iv */
        //   540: aload           element$iv$iv$iv
        //   542: checkcast       Ljava/util/Map$Entry;
        //   545: astore          9
        //   547: astore          10
        //   549: iconst_0       
        //   550: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //   552: aload           it$iv$iv
        //   554: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   559: aload           10
        //   561: swap           
        //   562: aload           element$iv$iv$iv
        //   564: checkcast       Ljava/util/Map$Entry;
        //   567: astore          12
        //   569: astore          16
        //   571: astore          15
        //   573: iconst_0       
        //   574: istore          $i$a$-mapValues-BuiltinSpecialProperties$GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP$4
        //   576: aload           it
        //   578: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   583: checkcast       Ljava/lang/Iterable;
        //   586: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.distinct:(Ljava/lang/Iterable;)Ljava/util/List;
        //   589: astore          17
        //   591: aload           15
        //   593: aload           16
        //   595: aload           17
        //   597: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   602: pop            
        //   603: goto            520
        //   606: aload_3         /* destination$iv$iv */
        //   607: nop            
        //   608: nop            
        //   609: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP:Ljava/util/Map;
        //   612: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties;
        //   615: pop            
        //   616: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP:Ljava/util/Map;
        //   619: astore_0       
        //   620: new             Ljava/util/LinkedHashSet;
        //   623: dup            
        //   624: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   627: checkcast       Ljava/util/Set;
        //   630: checkcast       Ljava/util/Collection;
        //   633: astore_1       
        //   634: nop            
        //   635: iconst_0       
        //   636: istore_2        /* $i$f$mapTo */
        //   637: aload_0         /* $this$mapTo$iv */
        //   638: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   643: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   648: astore_3       
        //   649: aload_3        
        //   650: invokeinterface java/util/Iterator.hasNext:()Z
        //   655: ifeq            739
        //   658: aload_3        
        //   659: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   664: checkcast       Ljava/util/Map$Entry;
        //   667: astore          item$iv
        //   669: aload_1         /* destination$iv */
        //   670: aload           item$iv
        //   672: astore          5
        //   674: astore          15
        //   676: iconst_0       
        //   677: istore          $i$a$-mapTo-BuiltinSpecialProperties$GETTER_FQ_NAMES$1
        //   679: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   682: aload           it
        //   684: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   689: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   692: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.parent:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   695: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.toUnsafe:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   698: dup            
        //   699: ldc             "toUnsafe(...)"
        //   701: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   704: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mapKotlinToJava:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   707: dup            
        //   708: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   711: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   714: aload           it
        //   716: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   721: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   724: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   727: aload           15
        //   729: swap           
        //   730: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   735: pop            
        //   736: goto            649
        //   739: aload_1         /* destination$iv */
        //   740: checkcast       Ljava/util/Set;
        //   743: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.GETTER_FQ_NAMES:Ljava/util/Set;
        //   746: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties;
        //   749: pop            
        //   750: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP:Ljava/util/Map;
        //   753: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   758: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.SPECIAL_FQ_NAMES:Ljava/util/Set;
        //   761: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties;
        //   764: pop            
        //   765: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.SPECIAL_FQ_NAMES:Ljava/util/Set;
        //   768: checkcast       Ljava/lang/Iterable;
        //   771: astore_0        /* $this$map$iv */
        //   772: iconst_0       
        //   773: istore_1        /* $i$f$map */
        //   774: aload_0         /* $this$map$iv */
        //   775: astore_2       
        //   776: new             Ljava/util/ArrayList;
        //   779: dup            
        //   780: aload_0         /* $this$map$iv */
        //   781: bipush          10
        //   783: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   786: invokespecial   java/util/ArrayList.<init>:(I)V
        //   789: checkcast       Ljava/util/Collection;
        //   792: astore_3        /* destination$iv$iv */
        //   793: iconst_0       
        //   794: istore          $i$f$mapTo
        //   796: aload_2         /* $this$mapTo$iv$iv */
        //   797: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   802: astore          5
        //   804: aload           5
        //   806: invokeinterface java/util/Iterator.hasNext:()Z
        //   811: ifeq            853
        //   814: aload           5
        //   816: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   821: astore          item$iv$iv
        //   823: aload_3         /* destination$iv$iv */
        //   824: aload           item$iv$iv
        //   826: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   829: astore          7
        //   831: astore          15
        //   833: iconst_0       
        //   834: istore          $i$a$-map-BuiltinSpecialProperties$SPECIAL_SHORT_NAMES$1
        //   836: aload           p0
        //   838: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   841: aload           15
        //   843: swap           
        //   844: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   849: pop            
        //   850: goto            804
        //   853: aload_3         /* destination$iv$iv */
        //   854: checkcast       Ljava/util/List;
        //   857: nop            
        //   858: checkcast       Ljava/lang/Iterable;
        //   861: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   864: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinSpecialProperties.SPECIAL_SHORT_NAMES:Ljava/util/Set;
        //   867: return         
        //    StackMapTable: 00 0C FF 00 E0 00 06 00 00 00 07 00 A1 00 07 00 A7 00 00 F9 00 46 FF 00 23 00 06 00 00 00 07 00 0C 00 07 00 A7 00 00 FF 00 5C 00 0D 00 00 00 07 00 0C 00 07 00 A7 07 00 04 00 00 00 00 00 07 00 04 00 00 FF 00 01 00 07 00 00 00 07 00 0C 00 07 00 A7 07 00 04 00 01 07 00 04 F8 00 27 FF 00 35 00 08 00 00 00 07 00 0C 00 00 00 07 00 A7 00 00 FF 00 55 00 04 00 00 00 07 00 0C 00 00 FF 00 2A 00 04 00 07 00 A1 00 07 00 A7 00 00 F9 00 59 FF 00 40 00 06 00 00 00 07 00 A1 00 07 00 A7 00 00 F9 00 30
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
