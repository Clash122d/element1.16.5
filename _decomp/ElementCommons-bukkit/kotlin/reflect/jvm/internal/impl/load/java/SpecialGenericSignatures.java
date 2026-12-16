// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.jvm.internal.Intrinsics;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;
import java.util.Map;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nSpecialGenericSignatures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialGenericSignatures.kt\norg/jetbrains/kotlin/load/java/SpecialGenericSignatures\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,155:1\n1557#2:156\n1628#2,3:157\n1557#2:160\n1628#2,3:161\n1557#2:164\n1628#2,3:165\n1246#2,4:171\n1557#2:175\n1628#2,3:176\n1557#2:179\n1628#2,3:180\n1246#2,4:186\n1628#2,3:193\n1557#2:196\n1628#2,3:197\n1216#2,2:200\n1246#2,4:202\n13#3:168\n13#3:183\n477#4:169\n423#4:170\n477#4:184\n423#4:185\n153#5,3:190\n*S KotlinDebug\n*F\n+ 1 SpecialGenericSignatures.kt\norg/jetbrains/kotlin/load/java/SpecialGenericSignatures\n*L\n57#1:156\n57#1:157,3\n59#1:160\n59#1:161,3\n60#1:164\n60#1:165,3\n98#1:171,4\n104#1:175\n104#1:176,3\n105#1:179\n105#1:180,3\n129#1:186,4\n137#1:193,3\n141#1:196\n141#1:197,3\n142#1:200,2\n142#1:202,4\n63#1:168\n114#1:183\n98#1:169\n98#1:170\n129#1:184\n129#1:185\n133#1:190,3\n*E\n" })
public class SpecialGenericSignatures
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final List<Companion.NameAndSignature> ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
    @NotNull
    private static final List<String> ERASED_COLLECTION_PARAMETER_SIGNATURES;
    @NotNull
    private static final List<String> ERASED_COLLECTION_PARAMETER_NAMES;
    @NotNull
    private static final Map<Companion.NameAndSignature, TypeSafeBarrierDescription> GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP;
    @NotNull
    private static final Map<String, TypeSafeBarrierDescription> SIGNATURE_TO_DEFAULT_VALUES_MAP;
    @NotNull
    private static final Set<Name> ERASED_VALUE_PARAMETERS_SHORT_NAMES;
    @NotNull
    private static final Set<String> ERASED_VALUE_PARAMETERS_SIGNATURES;
    @NotNull
    private static final Companion.NameAndSignature REMOVE_AT_NAME_AND_SIGNATURE;
    @NotNull
    private static final Map<Companion.NameAndSignature, Name> NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP;
    @NotNull
    private static final Map<String, Name> SIGNATURE_TO_JVM_REPRESENTATION_NAME;
    @NotNull
    private static final Set<String> JVM_SIGNATURES_FOR_RENAMED_BUILT_INS;
    @NotNull
    private static final Set<Name> ORIGINAL_SHORT_NAMES;
    @NotNull
    private static final Map<Name, Name> JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP;
    
    public static final /* synthetic */ List access$getERASED_COLLECTION_PARAMETER_SIGNATURES$cp() {
        return SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_SIGNATURES;
    }
    
    public static final /* synthetic */ Map access$getSIGNATURE_TO_DEFAULT_VALUES_MAP$cp() {
        return SpecialGenericSignatures.SIGNATURE_TO_DEFAULT_VALUES_MAP;
    }
    
    public static final /* synthetic */ Set access$getERASED_VALUE_PARAMETERS_SHORT_NAMES$cp() {
        return SpecialGenericSignatures.ERASED_VALUE_PARAMETERS_SHORT_NAMES;
    }
    
    public static final /* synthetic */ Set access$getERASED_VALUE_PARAMETERS_SIGNATURES$cp() {
        return SpecialGenericSignatures.ERASED_VALUE_PARAMETERS_SIGNATURES;
    }
    
    public static final /* synthetic */ Companion.NameAndSignature access$getREMOVE_AT_NAME_AND_SIGNATURE$cp() {
        return SpecialGenericSignatures.REMOVE_AT_NAME_AND_SIGNATURE;
    }
    
    public static final /* synthetic */ Map access$getSIGNATURE_TO_JVM_REPRESENTATION_NAME$cp() {
        return SpecialGenericSignatures.SIGNATURE_TO_JVM_REPRESENTATION_NAME;
    }
    
    public static final /* synthetic */ Set access$getORIGINAL_SHORT_NAMES$cp() {
        return SpecialGenericSignatures.ORIGINAL_SHORT_NAMES;
    }
    
    public static final /* synthetic */ Map access$getJVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP$cp() {
        return SpecialGenericSignatures.JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aconst_null    
        //     5: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.<init>:(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
        //     8: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //    11: iconst_3       
        //    12: anewarray       Ljava/lang/String;
        //    15: astore_0       
        //    16: aload_0        
        //    17: iconst_0       
        //    18: ldc             "containsAll"
        //    20: aastore        
        //    21: aload_0        
        //    22: iconst_1       
        //    23: ldc             "removeAll"
        //    25: aastore        
        //    26: aload_0        
        //    27: iconst_2       
        //    28: ldc             "retainAll"
        //    30: aastore        
        //    31: aload_0        
        //    32: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //    35: checkcast       Ljava/lang/Iterable;
        //    38: astore_0       
        //    39: nop            
        //    40: iconst_0       
        //    41: istore_1        /* $i$f$map */
        //    42: aload_0         /* $this$map$iv */
        //    43: astore_2       
        //    44: new             Ljava/util/ArrayList;
        //    47: dup            
        //    48: aload_0         /* $this$map$iv */
        //    49: bipush          10
        //    51: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    54: invokespecial   java/util/ArrayList.<init>:(I)V
        //    57: checkcast       Ljava/util/Collection;
        //    60: astore_3        /* destination$iv$iv */
        //    61: iconst_0       
        //    62: istore          $i$f$mapTo
        //    64: aload_2         /* $this$mapTo$iv$iv */
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore          5
        //    72: aload           5
        //    74: invokeinterface java/util/Iterator.hasNext:()Z
        //    79: ifeq            140
        //    82: aload           5
        //    84: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    89: astore          item$iv$iv
        //    91: aload_3         /* destination$iv$iv */
        //    92: aload           item$iv$iv
        //    94: checkcast       Ljava/lang/String;
        //    97: astore          7
        //    99: astore          15
        //   101: iconst_0       
        //   102: istore          $i$a$-map-SpecialGenericSignatures$Companion$ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES$1
        //   104: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   107: ldc             "java/util/Collection"
        //   109: aload           it
        //   111: ldc             "Ljava/util/Collection;"
        //   113: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   116: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   119: dup            
        //   120: ldc             "getDesc(...)"
        //   122: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   125: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   128: aload           15
        //   130: swap           
        //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   136: pop            
        //   137: goto            72
        //   140: aload_3         /* destination$iv$iv */
        //   141: checkcast       Ljava/util/List;
        //   144: nop            
        //   145: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES:Ljava/util/List;
        //   148: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES:Ljava/util/List;
        //   151: checkcast       Ljava/lang/Iterable;
        //   154: astore_0        /* $this$map$iv */
        //   155: iconst_0       
        //   156: istore_1        /* $i$f$map */
        //   157: aload_0         /* $this$map$iv */
        //   158: astore_2       
        //   159: new             Ljava/util/ArrayList;
        //   162: dup            
        //   163: aload_0         /* $this$map$iv */
        //   164: bipush          10
        //   166: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   169: invokespecial   java/util/ArrayList.<init>:(I)V
        //   172: checkcast       Ljava/util/Collection;
        //   175: astore_3        /* destination$iv$iv */
        //   176: iconst_0       
        //   177: istore          $i$f$mapTo
        //   179: aload_2         /* $this$mapTo$iv$iv */
        //   180: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   185: astore          5
        //   187: aload           5
        //   189: invokeinterface java/util/Iterator.hasNext:()Z
        //   194: ifeq            236
        //   197: aload           5
        //   199: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   204: astore          item$iv$iv
        //   206: aload_3         /* destination$iv$iv */
        //   207: aload           item$iv$iv
        //   209: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   212: astore          7
        //   214: astore          15
        //   216: iconst_0       
        //   217: istore          $i$a$-map-SpecialGenericSignatures$Companion$ERASED_COLLECTION_PARAMETER_SIGNATURES$1
        //   219: aload           it
        //   221: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getSignature:()Ljava/lang/String;
        //   224: aload           15
        //   226: swap           
        //   227: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   232: pop            
        //   233: goto            187
        //   236: aload_3         /* destination$iv$iv */
        //   237: checkcast       Ljava/util/List;
        //   240: nop            
        //   241: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_SIGNATURES:Ljava/util/List;
        //   244: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES:Ljava/util/List;
        //   247: checkcast       Ljava/lang/Iterable;
        //   250: astore_0        /* $this$map$iv */
        //   251: iconst_0       
        //   252: istore_1        /* $i$f$map */
        //   253: aload_0         /* $this$map$iv */
        //   254: astore_2       
        //   255: new             Ljava/util/ArrayList;
        //   258: dup            
        //   259: aload_0         /* $this$map$iv */
        //   260: bipush          10
        //   262: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   265: invokespecial   java/util/ArrayList.<init>:(I)V
        //   268: checkcast       Ljava/util/Collection;
        //   271: astore_3        /* destination$iv$iv */
        //   272: iconst_0       
        //   273: istore          $i$f$mapTo
        //   275: aload_2         /* $this$mapTo$iv$iv */
        //   276: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   281: astore          5
        //   283: aload           5
        //   285: invokeinterface java/util/Iterator.hasNext:()Z
        //   290: ifeq            335
        //   293: aload           5
        //   295: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   300: astore          item$iv$iv
        //   302: aload_3         /* destination$iv$iv */
        //   303: aload           item$iv$iv
        //   305: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   308: astore          7
        //   310: astore          15
        //   312: iconst_0       
        //   313: istore          $i$a$-map-SpecialGenericSignatures$Companion$ERASED_COLLECTION_PARAMETER_NAMES$1
        //   315: aload           it
        //   317: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   320: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   323: aload           15
        //   325: swap           
        //   326: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   331: pop            
        //   332: goto            283
        //   335: aload_3         /* destination$iv$iv */
        //   336: checkcast       Ljava/util/List;
        //   339: nop            
        //   340: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_NAMES:Ljava/util/List;
        //   343: iconst_0       
        //   344: istore_0        /* $i$f$signatures */
        //   345: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   348: astore_1        /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   349: iconst_0       
        //   350: istore_2        /* $i$a$-signatures-SpecialGenericSignatures$Companion$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP$1 */
        //   351: bipush          10
        //   353: anewarray       Lkotlin/Pair;
        //   356: astore_3       
        //   357: aload_3        
        //   358: iconst_0       
        //   359: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   362: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   363: ldc             "Collection"
        //   365: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   368: ldc             "contains"
        //   370: ldc             "Ljava/lang/Object;"
        //   372: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   375: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   378: dup            
        //   379: ldc             "getDesc(...)"
        //   381: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   384: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   387: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   390: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   393: aastore        
        //   394: aload_3        
        //   395: iconst_1       
        //   396: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   399: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   400: ldc             "Collection"
        //   402: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   405: ldc             "remove"
        //   407: ldc             "Ljava/lang/Object;"
        //   409: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   412: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   415: dup            
        //   416: ldc             "getDesc(...)"
        //   418: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   421: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   424: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   427: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   430: aastore        
        //   431: aload_3        
        //   432: iconst_2       
        //   433: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   436: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   437: ldc             "Map"
        //   439: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   442: ldc             "containsKey"
        //   444: ldc             "Ljava/lang/Object;"
        //   446: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   449: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   452: dup            
        //   453: ldc             "getDesc(...)"
        //   455: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   458: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   461: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   464: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   467: aastore        
        //   468: aload_3        
        //   469: iconst_3       
        //   470: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   473: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   474: ldc             "Map"
        //   476: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   479: ldc             "containsValue"
        //   481: ldc             "Ljava/lang/Object;"
        //   483: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   486: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   489: dup            
        //   490: ldc             "getDesc(...)"
        //   492: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   495: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   498: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   501: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   504: aastore        
        //   505: aload_3        
        //   506: iconst_4       
        //   507: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   510: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   511: ldc             "Map"
        //   513: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   516: ldc             "remove"
        //   518: ldc             "Ljava/lang/Object;Ljava/lang/Object;"
        //   520: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BOOLEAN:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   523: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   526: dup            
        //   527: ldc             "getDesc(...)"
        //   529: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   532: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   535: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.FALSE:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   538: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   541: aastore        
        //   542: aload_3        
        //   543: iconst_5       
        //   544: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   547: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   548: ldc             "Map"
        //   550: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   553: ldc             "getOrDefault"
        //   555: ldc             "Ljava/lang/Object;Ljava/lang/Object;"
        //   557: ldc             "Ljava/lang/Object;"
        //   559: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   562: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   565: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   568: aastore        
        //   569: aload_3        
        //   570: bipush          6
        //   572: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   575: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   576: ldc             "Map"
        //   578: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   581: ldc             "get"
        //   583: ldc             "Ljava/lang/Object;"
        //   585: ldc             "Ljava/lang/Object;"
        //   587: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   590: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.NULL:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   593: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   596: aastore        
        //   597: aload_3        
        //   598: bipush          7
        //   600: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   603: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   604: ldc             "Map"
        //   606: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   609: ldc             "remove"
        //   611: ldc             "Ljava/lang/Object;"
        //   613: ldc             "Ljava/lang/Object;"
        //   615: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   618: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.NULL:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   621: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   624: aastore        
        //   625: aload_3        
        //   626: bipush          8
        //   628: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   631: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   632: ldc             "List"
        //   634: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   637: ldc             "indexOf"
        //   639: ldc             "Ljava/lang/Object;"
        //   641: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   644: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   647: dup            
        //   648: ldc             "getDesc(...)"
        //   650: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   653: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   656: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.INDEX:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   659: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   662: aastore        
        //   663: aload_3        
        //   664: bipush          9
        //   666: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //   669: aload_1         /* $this$GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP_u24lambda_u243 */
        //   670: ldc             "List"
        //   672: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   675: ldc             "lastIndexOf"
        //   677: ldc             "Ljava/lang/Object;"
        //   679: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   682: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //   685: dup            
        //   686: ldc             "getDesc(...)"
        //   688: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   691: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   694: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription.INDEX:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$TypeSafeBarrierDescription;
        //   697: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   700: aastore        
        //   701: aload_3        
        //   702: invokestatic    kotlin/collections/MapsKt.mapOf:([Lkotlin/Pair;)Ljava/util/Map;
        //   705: nop            
        //   706: nop            
        //   707: nop            
        //   708: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP:Ljava/util/Map;
        //   711: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP:Ljava/util/Map;
        //   714: astore_0        /* $this$mapKeys$iv */
        //   715: iconst_0       
        //   716: istore_1        /* $i$f$mapKeys */
        //   717: aload_0         /* $this$mapKeys$iv */
        //   718: astore_2       
        //   719: new             Ljava/util/LinkedHashMap;
        //   722: dup            
        //   723: aload_0         /* $this$mapKeys$iv */
        //   724: invokeinterface java/util/Map.size:()I
        //   729: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   732: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   735: checkcast       Ljava/util/Map;
        //   738: astore_3        /* destination$iv$iv */
        //   739: iconst_0       
        //   740: istore          $i$f$mapKeysTo
        //   742: aload_2         /* $this$mapKeysTo$iv$iv */
        //   743: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   748: checkcast       Ljava/lang/Iterable;
        //   751: astore          $this$associateByTo$iv$iv$iv
        //   753: iconst_0       
        //   754: istore          $i$f$associateByTo
        //   756: aload           $this$associateByTo$iv$iv$iv
        //   758: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   763: astore          7
        //   765: aload           7
        //   767: invokeinterface java/util/Iterator.hasNext:()Z
        //   772: ifeq            851
        //   775: aload           7
        //   777: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   782: astore          element$iv$iv$iv
        //   784: aload_3         /* destination$iv$iv */
        //   785: aload           element$iv$iv$iv
        //   787: checkcast       Ljava/util/Map$Entry;
        //   790: astore          9
        //   792: astore          15
        //   794: iconst_0       
        //   795: istore          $i$a$-mapKeys-SpecialGenericSignatures$Companion$SIGNATURE_TO_DEFAULT_VALUES_MAP$1
        //   797: aload           it
        //   799: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   804: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   807: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getSignature:()Ljava/lang/String;
        //   810: aload           15
        //   812: swap           
        //   813: aload           element$iv$iv$iv
        //   815: checkcast       Ljava/util/Map$Entry;
        //   818: astore          11
        //   820: astore          12
        //   822: astore          13
        //   824: iconst_0       
        //   825: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapKeysTo$1$iv$iv
        //   827: aload           it$iv$iv
        //   829: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   834: astore          9
        //   836: aload           13
        //   838: aload           12
        //   840: aload           9
        //   842: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   847: pop            
        //   848: goto            765
        //   851: aload_3         /* destination$iv$iv */
        //   852: nop            
        //   853: nop            
        //   854: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.SIGNATURE_TO_DEFAULT_VALUES_MAP:Ljava/util/Map;
        //   857: nop            
        //   858: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP:Ljava/util/Map;
        //   861: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   866: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES:Ljava/util/List;
        //   869: checkcast       Ljava/lang/Iterable;
        //   872: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
        //   875: astore_0        /* allMethods */
        //   876: aload_0         /* allMethods */
        //   877: checkcast       Ljava/lang/Iterable;
        //   880: astore_1        /* $this$map$iv */
        //   881: iconst_0       
        //   882: istore_2        /* $i$f$map */
        //   883: aload_1         /* $this$map$iv */
        //   884: astore_3       
        //   885: new             Ljava/util/ArrayList;
        //   888: dup            
        //   889: aload_1         /* $this$map$iv */
        //   890: bipush          10
        //   892: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   895: invokespecial   java/util/ArrayList.<init>:(I)V
        //   898: checkcast       Ljava/util/Collection;
        //   901: astore          destination$iv$iv
        //   903: iconst_0       
        //   904: istore          $i$f$mapTo
        //   906: aload_3         /* $this$mapTo$iv$iv */
        //   907: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   912: astore          6
        //   914: aload           6
        //   916: invokeinterface java/util/Iterator.hasNext:()Z
        //   921: ifeq            964
        //   924: aload           6
        //   926: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   931: astore          item$iv$iv
        //   933: aload           destination$iv$iv
        //   935: aload           item$iv$iv
        //   937: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //   940: astore          8
        //   942: astore          15
        //   944: iconst_0       
        //   945: istore          $i$a$-map-SpecialGenericSignatures$Companion$1
        //   947: aload           it
        //   949: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   952: aload           15
        //   954: swap           
        //   955: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   960: pop            
        //   961: goto            914
        //   964: aload           destination$iv$iv
        //   966: checkcast       Ljava/util/List;
        //   969: nop            
        //   970: checkcast       Ljava/lang/Iterable;
        //   973: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   976: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ERASED_VALUE_PARAMETERS_SHORT_NAMES:Ljava/util/Set;
        //   979: aload_0         /* allMethods */
        //   980: checkcast       Ljava/lang/Iterable;
        //   983: astore_1        /* $this$map$iv */
        //   984: iconst_0       
        //   985: istore_2        /* $i$f$map */
        //   986: aload_1         /* $this$map$iv */
        //   987: astore_3       
        //   988: new             Ljava/util/ArrayList;
        //   991: dup            
        //   992: aload_1         /* $this$map$iv */
        //   993: bipush          10
        //   995: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   998: invokespecial   java/util/ArrayList.<init>:(I)V
        //  1001: checkcast       Ljava/util/Collection;
        //  1004: astore          destination$iv$iv
        //  1006: iconst_0       
        //  1007: istore          $i$f$mapTo
        //  1009: aload_3         /* $this$mapTo$iv$iv */
        //  1010: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1015: astore          6
        //  1017: aload           6
        //  1019: invokeinterface java/util/Iterator.hasNext:()Z
        //  1024: ifeq            1067
        //  1027: aload           6
        //  1029: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1034: astore          item$iv$iv
        //  1036: aload           destination$iv$iv
        //  1038: aload           item$iv$iv
        //  1040: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1043: astore          8
        //  1045: astore          15
        //  1047: iconst_0       
        //  1048: istore          $i$a$-map-SpecialGenericSignatures$Companion$2
        //  1050: aload           it
        //  1052: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getSignature:()Ljava/lang/String;
        //  1055: aload           15
        //  1057: swap           
        //  1058: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1063: pop            
        //  1064: goto            1017
        //  1067: aload           destination$iv$iv
        //  1069: checkcast       Ljava/util/List;
        //  1072: nop            
        //  1073: checkcast       Ljava/lang/Iterable;
        //  1076: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //  1079: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ERASED_VALUE_PARAMETERS_SIGNATURES:Ljava/util/Set;
        //  1082: nop            
        //  1083: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //  1086: ldc_w           "java/util/List"
        //  1089: ldc_w           "removeAt"
        //  1092: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1095: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1098: dup            
        //  1099: ldc             "getDesc(...)"
        //  1101: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1104: ldc             "Ljava/lang/Object;"
        //  1106: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1109: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.REMOVE_AT_NAME_AND_SIGNATURE:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1112: iconst_0       
        //  1113: istore_0        /* $i$f$signatures */
        //  1114: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //  1117: astore_1        /* $this$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP_u24lambda_u247 */
        //  1118: iconst_0       
        //  1119: istore_2        /* $i$a$-signatures-SpecialGenericSignatures$Companion$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP$1 */
        //  1120: bipush          8
        //  1122: anewarray       Lkotlin/Pair;
        //  1125: astore_3       
        //  1126: aload_3        
        //  1127: iconst_0       
        //  1128: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //  1131: aload_1         /* $this$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP_u24lambda_u247 */
        //  1132: ldc_w           "Number"
        //  1135: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1138: ldc_w           "toByte"
        //  1141: ldc_w           ""
        //  1144: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.BYTE:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1147: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1150: dup            
        //  1151: ldc             "getDesc(...)"
        //  1153: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1156: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1159: ldc_w           "byteValue"
        //  1162: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1165: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1168: aastore        
        //  1169: aload_3        
        //  1170: iconst_1       
        //  1171: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //  1174: aload_1         /* $this$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP_u24lambda_u247 */
        //  1175: ldc_w           "Number"
        //  1178: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1181: ldc_w           "toShort"
        //  1184: ldc_w           ""
        //  1187: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.SHORT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1190: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1193: dup            
        //  1194: ldc             "getDesc(...)"
        //  1196: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1199: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1202: ldc_w           "shortValue"
        //  1205: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1208: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1211: aastore        
        //  1212: aload_3        
        //  1213: iconst_2       
        //  1214: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //  1217: aload_1         /* $this$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP_u24lambda_u247 */
        //  1218: ldc_w           "Number"
        //  1221: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1224: ldc_w           "toInt"
        //  1227: ldc_w           ""
        //  1230: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1233: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1236: dup            
        //  1237: ldc             "getDesc(...)"
        //  1239: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1242: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1245: ldc_w           "intValue"
        //  1248: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1251: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1254: aastore        
        //  1255: aload_3        
        //  1256: iconst_3       
        //  1257: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //  1260: aload_1         /* $this$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP_u24lambda_u247 */
        //  1261: ldc_w           "Number"
        //  1264: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1267: ldc_w           "toLong"
        //  1270: ldc_w           ""
        //  1273: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.LONG:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1276: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1279: dup            
        //  1280: ldc             "getDesc(...)"
        //  1282: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1285: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1288: ldc_w           "longValue"
        //  1291: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1294: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1297: aastore        
        //  1298: aload_3        
        //  1299: iconst_4       
        //  1300: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //  1303: aload_1         /* $this$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP_u24lambda_u247 */
        //  1304: ldc_w           "Number"
        //  1307: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1310: ldc_w           "toFloat"
        //  1313: ldc_w           ""
        //  1316: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.FLOAT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1319: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1322: dup            
        //  1323: ldc             "getDesc(...)"
        //  1325: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1328: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1331: ldc_w           "floatValue"
        //  1334: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1337: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1340: aastore        
        //  1341: aload_3        
        //  1342: iconst_5       
        //  1343: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //  1346: aload_1         /* $this$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP_u24lambda_u247 */
        //  1347: ldc_w           "Number"
        //  1350: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1353: ldc_w           "toDouble"
        //  1356: ldc_w           ""
        //  1359: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.DOUBLE:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1362: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1365: dup            
        //  1366: ldc             "getDesc(...)"
        //  1368: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1371: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1374: ldc_w           "doubleValue"
        //  1377: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1380: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1383: aastore        
        //  1384: aload_3        
        //  1385: bipush          6
        //  1387: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.REMOVE_AT_NAME_AND_SIGNATURE:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1390: ldc             "remove"
        //  1392: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1395: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1398: aastore        
        //  1399: aload_3        
        //  1400: bipush          7
        //  1402: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //  1405: aload_1         /* $this$NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP_u24lambda_u247 */
        //  1406: ldc_w           "CharSequence"
        //  1409: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1412: ldc             "get"
        //  1414: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.INT:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1417: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1420: dup            
        //  1421: ldc             "getDesc(...)"
        //  1423: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1426: getstatic       kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.CHAR:Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //  1429: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getDesc:()Ljava/lang/String;
        //  1432: dup            
        //  1433: ldc             "getDesc(...)"
        //  1435: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1438: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.access$method:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1441: ldc_w           "charAt"
        //  1444: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1447: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1450: aastore        
        //  1451: aload_3        
        //  1452: invokestatic    kotlin/collections/MapsKt.mapOf:([Lkotlin/Pair;)Ljava/util/Map;
        //  1455: nop            
        //  1456: nop            
        //  1457: nop            
        //  1458: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //  1461: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //  1464: astore_0        /* $this$mapKeys$iv */
        //  1465: iconst_0       
        //  1466: istore_1        /* $i$f$mapKeys */
        //  1467: aload_0         /* $this$mapKeys$iv */
        //  1468: astore_2       
        //  1469: new             Ljava/util/LinkedHashMap;
        //  1472: dup            
        //  1473: aload_0         /* $this$mapKeys$iv */
        //  1474: invokeinterface java/util/Map.size:()I
        //  1479: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //  1482: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //  1485: checkcast       Ljava/util/Map;
        //  1488: astore_3        /* destination$iv$iv */
        //  1489: iconst_0       
        //  1490: istore          $i$f$mapKeysTo
        //  1492: aload_2         /* $this$mapKeysTo$iv$iv */
        //  1493: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //  1498: checkcast       Ljava/lang/Iterable;
        //  1501: astore          $this$associateByTo$iv$iv$iv
        //  1503: iconst_0       
        //  1504: istore          $i$f$associateByTo
        //  1506: aload           $this$associateByTo$iv$iv$iv
        //  1508: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1513: astore          7
        //  1515: aload           7
        //  1517: invokeinterface java/util/Iterator.hasNext:()Z
        //  1522: ifeq            1601
        //  1525: aload           7
        //  1527: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1532: astore          element$iv$iv$iv
        //  1534: aload_3         /* destination$iv$iv */
        //  1535: aload           element$iv$iv$iv
        //  1537: checkcast       Ljava/util/Map$Entry;
        //  1540: astore          9
        //  1542: astore          15
        //  1544: iconst_0       
        //  1545: istore          $i$a$-mapKeys-SpecialGenericSignatures$Companion$SIGNATURE_TO_JVM_REPRESENTATION_NAME$1
        //  1547: aload           it
        //  1549: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //  1554: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1557: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getSignature:()Ljava/lang/String;
        //  1560: aload           15
        //  1562: swap           
        //  1563: aload           element$iv$iv$iv
        //  1565: checkcast       Ljava/util/Map$Entry;
        //  1568: astore          11
        //  1570: astore          12
        //  1572: astore          13
        //  1574: iconst_0       
        //  1575: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapKeysTo$1$iv$iv
        //  1577: aload           it$iv$iv
        //  1579: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //  1584: astore          9
        //  1586: aload           13
        //  1588: aload           12
        //  1590: aload           9
        //  1592: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1597: pop            
        //  1598: goto            1515
        //  1601: aload_3         /* destination$iv$iv */
        //  1602: nop            
        //  1603: nop            
        //  1604: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.SIGNATURE_TO_JVM_REPRESENTATION_NAME:Ljava/util/Map;
        //  1607: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //  1610: astore_0       
        //  1611: new             Ljava/util/LinkedHashSet;
        //  1614: dup            
        //  1615: invokespecial   java/util/LinkedHashSet.<init>:()V
        //  1618: checkcast       Ljava/util/Set;
        //  1621: checkcast       Ljava/util/Collection;
        //  1624: astore_1       
        //  1625: nop            
        //  1626: iconst_0       
        //  1627: istore_2        /* $i$f$mapTo */
        //  1628: aload_0         /* $this$mapTo$iv */
        //  1629: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //  1634: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //  1639: astore_3       
        //  1640: aload_3        
        //  1641: invokeinterface java/util/Iterator.hasNext:()Z
        //  1646: ifeq            1722
        //  1649: aload_3        
        //  1650: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1655: checkcast       Ljava/util/Map$Entry;
        //  1658: astore          item$iv
        //  1660: aload_1         /* destination$iv */
        //  1661: aload           item$iv
        //  1663: astore          5
        //  1665: astore          15
        //  1667: iconst_0       
        //  1668: istore          $i$a$-mapTo-SpecialGenericSignatures$Companion$JVM_SIGNATURES_FOR_RENAMED_BUILT_INS$1
        //  1670: aload           5
        //  1672: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //  1677: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1680: astore          signatureAndName
        //  1682: aload           5
        //  1684: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //  1689: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1692: astore          jdkName
        //  1694: aload           signatureAndName
        //  1696: aconst_null    
        //  1697: aload           jdkName
        //  1699: aconst_null    
        //  1700: aconst_null    
        //  1701: bipush          13
        //  1703: aconst_null    
        //  1704: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.copy$default:(Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;Ljava/lang/String;Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1707: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getSignature:()Ljava/lang/String;
        //  1710: aload           15
        //  1712: swap           
        //  1713: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1718: pop            
        //  1719: goto            1640
        //  1722: aload_1         /* destination$iv */
        //  1723: checkcast       Ljava/util/Set;
        //  1726: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.JVM_SIGNATURES_FOR_RENAMED_BUILT_INS:Ljava/util/Set;
        //  1729: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //  1732: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //  1737: checkcast       Ljava/lang/Iterable;
        //  1740: astore_0       
        //  1741: new             Ljava/util/HashSet;
        //  1744: dup            
        //  1745: invokespecial   java/util/HashSet.<init>:()V
        //  1748: checkcast       Ljava/util/Collection;
        //  1751: astore_1        /* destination$iv */
        //  1752: iconst_0       
        //  1753: istore_2        /* $i$f$mapTo */
        //  1754: aload_0         /* $this$mapTo$iv */
        //  1755: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1760: astore_3       
        //  1761: aload_3        
        //  1762: invokeinterface java/util/Iterator.hasNext:()Z
        //  1767: ifeq            1808
        //  1770: aload_3        
        //  1771: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1776: astore          item$iv
        //  1778: aload_1         /* destination$iv */
        //  1779: aload           item$iv
        //  1781: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1784: astore          5
        //  1786: astore          15
        //  1788: iconst_0       
        //  1789: istore          $i$a$-mapTo-SpecialGenericSignatures$Companion$ORIGINAL_SHORT_NAMES$1
        //  1791: aload           it
        //  1793: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1796: aload           15
        //  1798: swap           
        //  1799: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1804: pop            
        //  1805: goto            1761
        //  1808: aload_1         /* destination$iv */
        //  1809: checkcast       Ljava/util/Set;
        //  1812: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.ORIGINAL_SHORT_NAMES:Ljava/util/Set;
        //  1815: getstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP:Ljava/util/Map;
        //  1818: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //  1823: checkcast       Ljava/lang/Iterable;
        //  1826: astore_0       
        //  1827: nop            
        //  1828: iconst_0       
        //  1829: istore_1        /* $i$f$map */
        //  1830: aload_0         /* $this$map$iv */
        //  1831: astore_2       
        //  1832: new             Ljava/util/ArrayList;
        //  1835: dup            
        //  1836: aload_0         /* $this$map$iv */
        //  1837: bipush          10
        //  1839: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1842: invokespecial   java/util/ArrayList.<init>:(I)V
        //  1845: checkcast       Ljava/util/Collection;
        //  1848: astore_3        /* destination$iv$iv */
        //  1849: iconst_0       
        //  1850: istore          $i$f$mapTo
        //  1852: aload_2         /* $this$mapTo$iv$iv */
        //  1853: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1858: astore          5
        //  1860: aload           5
        //  1862: invokeinterface java/util/Iterator.hasNext:()Z
        //  1867: ifeq            1931
        //  1870: aload           5
        //  1872: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1877: astore          item$iv$iv
        //  1879: aload_3         /* destination$iv$iv */
        //  1880: aload           item$iv$iv
        //  1882: checkcast       Ljava/util/Map$Entry;
        //  1885: astore          7
        //  1887: astore          15
        //  1889: iconst_0       
        //  1890: istore          $i$a$-map-SpecialGenericSignatures$Companion$JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP$1
        //  1892: new             Lkotlin/Pair;
        //  1895: dup            
        //  1896: aload           it
        //  1898: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //  1903: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature;
        //  1906: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion$NameAndSignature.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1909: aload           it
        //  1911: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //  1916: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //  1919: aload           15
        //  1921: swap           
        //  1922: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1927: pop            
        //  1928: goto            1860
        //  1931: aload_3         /* destination$iv$iv */
        //  1932: checkcast       Ljava/util/List;
        //  1935: nop            
        //  1936: checkcast       Ljava/lang/Iterable;
        //  1939: astore_0       
        //  1940: nop            
        //  1941: iconst_0       
        //  1942: istore_1        /* $i$f$associateBy */
        //  1943: aload_0         /* $this$associateBy$iv */
        //  1944: bipush          10
        //  1946: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1949: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //  1952: bipush          16
        //  1954: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //  1957: istore_2        /* capacity$iv */
        //  1958: aload_0         /* $this$associateBy$iv */
        //  1959: astore_3       
        //  1960: new             Ljava/util/LinkedHashMap;
        //  1963: dup            
        //  1964: iload_2         /* capacity$iv */
        //  1965: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //  1968: checkcast       Ljava/util/Map;
        //  1971: astore          destination$iv$iv
        //  1973: iconst_0       
        //  1974: istore          $i$f$associateByTo
        //  1976: aload_3         /* $this$associateByTo$iv$iv */
        //  1977: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1982: astore          6
        //  1984: aload           6
        //  1986: invokeinterface java/util/Iterator.hasNext:()Z
        //  1991: ifeq            2067
        //  1994: aload           6
        //  1996: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  2001: astore          element$iv$iv
        //  2003: aload           destination$iv$iv
        //  2005: aload           element$iv$iv
        //  2007: checkcast       Lkotlin/Pair;
        //  2010: astore          8
        //  2012: astore          15
        //  2014: iconst_0       
        //  2015: istore          $i$a$-associateBy-SpecialGenericSignatures$Companion$JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP$2
        //  2017: aload           it
        //  2019: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //  2022: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  2025: aload           15
        //  2027: swap           
        //  2028: aload           element$iv$iv
        //  2030: checkcast       Lkotlin/Pair;
        //  2033: astore          8
        //  2035: astore          16
        //  2037: astore          15
        //  2039: iconst_0       
        //  2040: istore          $i$a$-associateBy-SpecialGenericSignatures$Companion$JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP$3
        //  2042: aload           it
        //  2044: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //  2047: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  2050: astore          17
        //  2052: aload           15
        //  2054: aload           16
        //  2056: aload           17
        //  2058: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  2063: pop            
        //  2064: goto            1984
        //  2067: aload           destination$iv$iv
        //  2069: nop            
        //  2070: putstatic       kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP:Ljava/util/Map;
        //  2073: return         
        //    StackMapTable: 00 16 FF 00 48 00 06 00 00 00 07 00 7A 00 07 00 80 00 00 F9 00 43 FD 00 2E 00 07 00 80 F9 00 30 FD 00 2E 00 07 00 80 F9 00 33 FF 01 AD 00 08 00 00 00 07 00 0C 00 00 00 07 00 80 00 00 FF 00 55 00 04 00 00 00 07 00 0C 00 00 FF 00 3E 00 07 07 01 1C 00 00 00 07 00 7A 00 07 00 80 00 00 F9 00 31 FF 00 34 00 07 00 00 00 00 07 00 7A 00 07 00 80 00 00 F9 00 31 FF 01 BF 00 08 00 00 00 07 00 0C 00 00 00 07 00 80 00 00 FF 00 55 00 04 00 00 00 07 00 0C 00 00 FF 00 26 00 04 00 07 00 7A 00 07 00 80 00 00 F9 00 51 FD 00 26 00 07 00 80 F9 00 2E FF 00 33 00 06 00 00 00 07 00 7A 00 07 00 80 00 00 F9 00 46 FF 00 34 00 07 00 00 00 00 07 00 0C 00 07 00 80 00 00 F9 00 52
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public enum TypeSafeBarrierDescription
    {
        @Nullable
        private final Object defaultValue;
        
        NULL((Object)null), 
        INDEX((Object)(-1)), 
        FALSE((Object)false), 
        MAP_GET_OR_DEFAULT;
        
        private static final /* synthetic */ TypeSafeBarrierDescription[] $VALUES;
        
        private TypeSafeBarrierDescription(final Object defaultValue) {
            this.defaultValue = defaultValue;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])TypeSafeBarrierDescription.$VALUES);
        }
        
        static final class MAP_GET_OR_DEFAULT extends TypeSafeBarrierDescription
        {
            MAP_GET_OR_DEFAULT(final String $enum$name, final int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null, null);
            }
        }
    }
    
    public enum SpecialSignatureInfo
    {
        @Nullable
        private final String valueParametersSignature;
        private final boolean isObjectReplacedWithTypeParameter;
        
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false), 
        OBJECT_PARAMETER_NON_GENERIC((String)null, true), 
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);
        
        private static final /* synthetic */ SpecialSignatureInfo[] $VALUES;
        
        private SpecialSignatureInfo(final String valueParametersSignature, final boolean isObjectReplacedWithTypeParameter) {
            this.valueParametersSignature = valueParametersSignature;
            this.isObjectReplacedWithTypeParameter = isObjectReplacedWithTypeParameter;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])SpecialSignatureInfo.$VALUES);
        }
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final SpecialSignatureInfo getSpecialSignatureInfo(@NotNull final String builtinSignature) {
            Intrinsics.checkNotNullParameter(builtinSignature, "builtinSignature");
            if (this.getERASED_COLLECTION_PARAMETER_SIGNATURES().contains(builtinSignature)) {
                return SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
            }
            final TypeSafeBarrierDescription defaultValue = MapsKt__MapsKt.getValue((Map<String, ? extends TypeSafeBarrierDescription>)this.getSIGNATURE_TO_DEFAULT_VALUES_MAP(), builtinSignature);
            return (defaultValue == TypeSafeBarrierDescription.NULL) ? SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC : SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
        }
        
        private final NameAndSignature method(final String $this$method, final String name, final String parameters, final String returnType) {
            final Name identifier = Name.identifier(name);
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            return new NameAndSignature($this$method, identifier, parameters, returnType);
        }
        
        @NotNull
        public final List<String> getERASED_COLLECTION_PARAMETER_SIGNATURES() {
            return SpecialGenericSignatures.access$getERASED_COLLECTION_PARAMETER_SIGNATURES$cp();
        }
        
        @NotNull
        public final Map<String, TypeSafeBarrierDescription> getSIGNATURE_TO_DEFAULT_VALUES_MAP() {
            return SpecialGenericSignatures.access$getSIGNATURE_TO_DEFAULT_VALUES_MAP$cp();
        }
        
        @NotNull
        public final Set<Name> getERASED_VALUE_PARAMETERS_SHORT_NAMES() {
            return SpecialGenericSignatures.access$getERASED_VALUE_PARAMETERS_SHORT_NAMES$cp();
        }
        
        @NotNull
        public final Set<String> getERASED_VALUE_PARAMETERS_SIGNATURES() {
            return SpecialGenericSignatures.access$getERASED_VALUE_PARAMETERS_SIGNATURES$cp();
        }
        
        @NotNull
        public final NameAndSignature getREMOVE_AT_NAME_AND_SIGNATURE() {
            return SpecialGenericSignatures.access$getREMOVE_AT_NAME_AND_SIGNATURE$cp();
        }
        
        @NotNull
        public final Map<String, Name> getSIGNATURE_TO_JVM_REPRESENTATION_NAME() {
            return SpecialGenericSignatures.access$getSIGNATURE_TO_JVM_REPRESENTATION_NAME$cp();
        }
        
        @NotNull
        public final Set<Name> getORIGINAL_SHORT_NAMES() {
            return SpecialGenericSignatures.access$getORIGINAL_SHORT_NAMES$cp();
        }
        
        @NotNull
        public final Map<Name, Name> getJVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP() {
            return SpecialGenericSignatures.access$getJVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP$cp();
        }
        
        @Nullable
        public final Name getBuiltinFunctionNamesByJvmName(@NotNull final Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.getJVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP().get(name);
        }
        
        public final boolean getSameAsRenamedInJvmBuiltin(@NotNull final Name $this$sameAsRenamedInJvmBuiltin) {
            Intrinsics.checkNotNullParameter($this$sameAsRenamedInJvmBuiltin, "<this>");
            return this.getORIGINAL_SHORT_NAMES().contains($this$sameAsRenamedInJvmBuiltin);
        }
        
        public static final class NameAndSignature
        {
            @NotNull
            private final String classInternalName;
            @NotNull
            private final Name name;
            @NotNull
            private final String parameters;
            @NotNull
            private final String returnType;
            @NotNull
            private final String signature;
            
            public NameAndSignature(@NotNull final String classInternalName, @NotNull final Name name, @NotNull final String parameters, @NotNull final String returnType) {
                Intrinsics.checkNotNullParameter(classInternalName, "classInternalName");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                Intrinsics.checkNotNullParameter(returnType, "returnType");
                this.classInternalName = classInternalName;
                this.name = name;
                this.parameters = parameters;
                this.returnType = returnType;
                this.signature = SignatureBuildingComponents.INSTANCE.signature(this.classInternalName, new StringBuilder().append(this.name).append('(').append(this.parameters).append(')').append(this.returnType).toString());
            }
            
            @NotNull
            public final Name getName() {
                return this.name;
            }
            
            @NotNull
            public final String getSignature() {
                return this.signature;
            }
            
            @NotNull
            public final NameAndSignature copy(@NotNull final String classInternalName, @NotNull final Name name, @NotNull final String parameters, @NotNull final String returnType) {
                Intrinsics.checkNotNullParameter(classInternalName, "classInternalName");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                Intrinsics.checkNotNullParameter(returnType, "returnType");
                return new NameAndSignature(classInternalName, name, parameters, returnType);
            }
            
            @NotNull
            @Override
            public String toString() {
                return "NameAndSignature(classInternalName=" + this.classInternalName + ", name=" + this.name + ", parameters=" + this.parameters + ", returnType=" + this.returnType + ')';
            }
            
            @Override
            public int hashCode() {
                int result = this.classInternalName.hashCode();
                result = result * 31 + this.name.hashCode();
                result = result * 31 + this.parameters.hashCode();
                result = result * 31 + this.returnType.hashCode();
                return result;
            }
            
            @Override
            public boolean equals(@Nullable final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NameAndSignature)) {
                    return false;
                }
                final NameAndSignature nameAndSignature = (NameAndSignature)other;
                return Intrinsics.areEqual(this.classInternalName, nameAndSignature.classInternalName) && Intrinsics.areEqual(this.name, nameAndSignature.name) && Intrinsics.areEqual(this.parameters, nameAndSignature.parameters) && Intrinsics.areEqual(this.returnType, nameAndSignature.returnType);
            }
        }
    }
}
