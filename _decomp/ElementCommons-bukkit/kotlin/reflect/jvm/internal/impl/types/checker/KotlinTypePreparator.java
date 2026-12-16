// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;

@SourceDebugExtension({ "SMAP\nKotlinTypePreparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 5 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt$transformComponents$1\n*L\n1#1,76:1\n1#2:77\n1557#3:78\n1628#3,3:79\n1557#3:82\n1628#3,3:83\n1557#3:92\n1628#3,2:93\n1630#3:102\n98#4,6:86\n104#4:95\n105#4,5:97\n112#4,7:103\n99#5:96\n*S KotlinDebug\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n*L\n27#1:78\n27#1:79,3\n37#1:82\n37#1:83,3\n48#1:92\n48#1:93,2\n48#1:102\n48#1:86,6\n48#1:95\n48#1:97,5\n48#1:103,7\n48#1:96\n*E\n" })
public abstract class KotlinTypePreparator extends AbstractTypePreparator
{
    private final SimpleType transformToNewType(final SimpleType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //     4: astore_2        /* constructor */
        //     5: aload_2         /* constructor */
        //     6: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //     9: ifeq            287
        //    12: aload_2         /* constructor */
        //    13: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getProjection:()Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    19: astore          5
        //    21: aload           5
        //    23: astore          it
        //    25: iconst_0       
        //    26: istore          $i$a$-takeIf-KotlinTypePreparator$transformToNewType$lowerType$1
        //    28: aload           it
        //    30: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //    35: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //    38: if_acmpne       45
        //    41: iconst_1       
        //    42: goto            46
        //    45: iconst_0       
        //    46: ifeq            54
        //    49: aload           5
        //    51: goto            55
        //    54: aconst_null    
        //    55: dup            
        //    56: ifnull          74
        //    59: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    64: dup            
        //    65: ifnull          74
        //    68: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    71: goto            76
        //    74: pop            
        //    75: aconst_null    
        //    76: astore_3        /* lowerType */
        //    77: aload_2         /* constructor */
        //    78: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    81: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getNewTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //    84: ifnonnull       249
        //    87: aload_2         /* constructor */
        //    88: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    91: aload_2         /* constructor */
        //    92: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    95: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getProjection:()Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    98: aload_2         /* constructor */
        //    99: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //   102: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getSupertypes:()Ljava/util/Collection;
        //   105: checkcast       Ljava/lang/Iterable;
        //   108: astore          4
        //   110: astore          24
        //   112: astore          22
        //   114: iconst_0       
        //   115: istore          $i$f$map
        //   117: aload           $this$map$iv
        //   119: astore          6
        //   121: new             Ljava/util/ArrayList;
        //   124: dup            
        //   125: aload           $this$map$iv
        //   127: bipush          10
        //   129: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   132: invokespecial   java/util/ArrayList.<init>:(I)V
        //   135: checkcast       Ljava/util/Collection;
        //   138: astore          destination$iv$iv
        //   140: iconst_0       
        //   141: istore          $i$f$mapTo
        //   143: aload           $this$mapTo$iv$iv
        //   145: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   150: astore          9
        //   152: aload           9
        //   154: invokeinterface java/util/Iterator.hasNext:()Z
        //   159: ifeq            202
        //   162: aload           9
        //   164: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   169: astore          item$iv$iv
        //   171: aload           destination$iv$iv
        //   173: aload           item$iv$iv
        //   175: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   178: astore          11
        //   180: astore          25
        //   182: iconst_0       
        //   183: istore          $i$a$-map-KotlinTypePreparator$transformToNewType$1
        //   185: aload           it
        //   187: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   190: aload           25
        //   192: swap           
        //   193: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   198: pop            
        //   199: goto            152
        //   202: aload           destination$iv$iv
        //   204: checkcast       Ljava/util/List;
        //   207: nop            
        //   208: astore          25
        //   210: aload           22
        //   212: aload           24
        //   214: aload           25
        //   216: aconst_null    
        //   217: iconst_4       
        //   218: aconst_null    
        //   219: astore          26
        //   221: istore          27
        //   223: astore          28
        //   225: astore          29
        //   227: astore          30
        //   229: new             Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //   232: dup            
        //   233: aload           30
        //   235: aload           29
        //   237: aload           28
        //   239: iload           27
        //   241: aload           26
        //   243: invokespecial   kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor.<init>:(Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   246: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.setNewTypeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;)V
        //   249: new             Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   252: dup            
        //   253: getstatic       kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus.FOR_SUBTYPING:Lkotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;
        //   256: aload_2         /* constructor */
        //   257: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //   260: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getNewTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //   263: dup            
        //   264: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   267: aload_3         /* lowerType */
        //   268: aload_1         /* type */
        //   269: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAttributes:()Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   272: aload_1         /* type */
        //   273: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   276: iconst_0       
        //   277: bipush          32
        //   279: aconst_null    
        //   280: invokespecial   kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.<init>:(Lkotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   283: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   286: areturn        
        //   287: aload_2         /* constructor */
        //   288: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor;
        //   291: ifeq            445
        //   294: aload_2         /* constructor */
        //   295: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor;
        //   298: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor.getSupertypes:()Ljava/util/Collection;
        //   301: checkcast       Ljava/lang/Iterable;
        //   304: astore          $this$map$iv
        //   306: iconst_0       
        //   307: istore          $i$f$map
        //   309: aload           $this$map$iv
        //   311: astore          6
        //   313: new             Ljava/util/ArrayList;
        //   316: dup            
        //   317: aload           $this$map$iv
        //   319: bipush          10
        //   321: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   324: invokespecial   java/util/ArrayList.<init>:(I)V
        //   327: checkcast       Ljava/util/Collection;
        //   330: astore          destination$iv$iv
        //   332: iconst_0       
        //   333: istore          $i$f$mapTo
        //   335: aload           $this$mapTo$iv$iv
        //   337: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   342: astore          9
        //   344: aload           9
        //   346: invokeinterface java/util/Iterator.hasNext:()Z
        //   351: ifeq            404
        //   354: aload           9
        //   356: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   361: astore          item$iv$iv
        //   363: aload           destination$iv$iv
        //   365: aload           item$iv$iv
        //   367: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   370: astore          11
        //   372: astore          23
        //   374: iconst_0       
        //   375: istore          $i$a$-map-KotlinTypePreparator$transformToNewType$newConstructor$1
        //   377: aload           it
        //   379: aload_1         /* type */
        //   380: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   383: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeNullableAsSpecified:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Z)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   386: dup            
        //   387: ldc             "makeNullableAsSpecified(...)"
        //   389: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   392: aload           23
        //   394: swap           
        //   395: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   400: pop            
        //   401: goto            344
        //   404: aload           destination$iv$iv
        //   406: checkcast       Ljava/util/List;
        //   409: nop            
        //   410: checkcast       Ljava/util/Collection;
        //   413: astore          31
        //   415: new             Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   418: dup            
        //   419: aload           31
        //   421: invokespecial   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   424: astore_3        /* newConstructor */
        //   425: aload_1         /* type */
        //   426: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAttributes:()Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   429: aload_3         /* newConstructor */
        //   430: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   433: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   436: iconst_0       
        //   437: aload_1         /* type */
        //   438: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   441: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope:(Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   444: areturn        
        //   445: aload_2         /* constructor */
        //   446: instanceof      Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   449: ifeq            702
        //   452: aload_1         /* type */
        //   453: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   456: ifeq            702
        //   459: aload_2         /* constructor */
        //   460: checkcast       Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   463: astore          $this$transformComponents_u24default$iv
        //   465: iconst_0       
        //   466: istore          $i$f$transformComponents
        //   468: iconst_0       
        //   469: istore          changed$iv
        //   471: aload           $this$transformComponents_u24default$iv
        //   473: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getSupertypes:()Ljava/util/Collection;
        //   476: checkcast       Ljava/lang/Iterable;
        //   479: astore          $this$map$iv$iv
        //   481: iconst_0       
        //   482: istore          $i$f$map
        //   484: aload           $this$map$iv$iv
        //   486: astore          11
        //   488: new             Ljava/util/ArrayList;
        //   491: dup            
        //   492: aload           $this$map$iv$iv
        //   494: bipush          10
        //   496: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   499: invokespecial   java/util/ArrayList.<init>:(I)V
        //   502: checkcast       Ljava/util/Collection;
        //   505: astore          destination$iv$iv$iv
        //   507: iconst_0       
        //   508: istore          $i$f$mapTo
        //   510: aload           $this$mapTo$iv$iv$iv
        //   512: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   517: astore          14
        //   519: aload           14
        //   521: invokeinterface java/util/Iterator.hasNext:()Z
        //   526: ifeq            600
        //   529: aload           14
        //   531: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   536: astore          item$iv$iv$iv
        //   538: aload           destination$iv$iv$iv
        //   540: aload           item$iv$iv$iv
        //   542: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   545: astore          16
        //   547: astore          17
        //   549: iconst_0       
        //   550: istore          $i$a$-map-IntersectionTypeConstructorKt$transformComponents$newSupertypes$1$iv
        //   552: aload           it$iv
        //   554: astore          19
        //   556: iconst_0       
        //   557: istore          $i$a$-transformComponents-IntersectionTypeConstructorKt$transformComponents$1
        //   559: aload           19
        //   561: astore          it
        //   563: iconst_1       
        //   564: ifeq            585
        //   567: iconst_1       
        //   568: istore          changed$iv
        //   570: aload           it$iv
        //   572: astore          it
        //   574: iconst_0       
        //   575: istore          $i$a$-transformComponents$default-KotlinTypePreparator$transformToNewType$newConstructor$2
        //   577: aload           it
        //   579: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.makeNullable:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   582: goto            587
        //   585: aload           it$iv
        //   587: nop            
        //   588: aload           17
        //   590: swap           
        //   591: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   596: pop            
        //   597: goto            519
        //   600: aload           destination$iv$iv$iv
        //   602: checkcast       Ljava/util/List;
        //   605: nop            
        //   606: astore          newSupertypes$iv
        //   608: iload           changed$iv
        //   610: ifne            617
        //   613: aconst_null    
        //   614: goto            687
        //   617: aload           $this$transformComponents_u24default$iv
        //   619: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getAlternativeType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   622: dup            
        //   623: ifnull          666
        //   626: astore          alternative$iv
        //   628: iconst_0       
        //   629: istore          $i$a$-let-IntersectionTypeConstructorKt$transformComponents$updatedAlternative$1$iv
        //   631: aload           alternative$iv
        //   633: astore          19
        //   635: iconst_0       
        //   636: istore          $i$a$-transformComponents-IntersectionTypeConstructorKt$transformComponents$1
        //   638: aload           19
        //   640: astore          it
        //   642: iconst_1       
        //   643: ifeq            661
        //   646: aload           alternative$iv
        //   648: astore          it
        //   650: iconst_0       
        //   651: istore          $i$a$-transformComponents$default-KotlinTypePreparator$transformToNewType$newConstructor$2
        //   653: aload           it
        //   655: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.makeNullable:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   658: goto            663
        //   661: aload           alternative$iv
        //   663: goto            668
        //   666: pop            
        //   667: aconst_null    
        //   668: astore          updatedAlternative$iv
        //   670: new             Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   673: dup            
        //   674: aload           newSupertypes$iv
        //   676: checkcast       Ljava/util/Collection;
        //   679: invokespecial   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   682: aload           updatedAlternative$iv
        //   684: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.setAlternative:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   687: dup            
        //   688: ifnonnull       696
        //   691: pop            
        //   692: aload_2         /* constructor */
        //   693: checkcast       Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   696: astore_3        /* newConstructor */
        //   697: aload_3         /* newConstructor */
        //   698: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.createType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   701: areturn        
        //   702: aload_1         /* type */
        //   703: areturn        
        //    StackMapTable: 00 19 FF 00 2D 00 06 00 07 00 17 07 00 2F 00 00 07 00 23 00 00 40 01 F8 00 07 40 07 00 23 52 07 00 3B 41 07 00 3D FF 00 4B 00 19 00 07 00 17 07 00 2F 07 00 3D 00 00 00 07 00 54 00 07 00 5A 00 00 00 00 00 00 00 00 00 00 00 00 07 00 1D 00 07 00 23 00 00 FF 00 31 00 19 00 07 00 17 07 00 2F 07 00 3D 00 00 00 07 00 54 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 1D 00 07 00 23 00 00 FF 00 2E 00 04 00 07 00 17 07 00 2F 07 00 3D 00 00 FA 00 25 FF 00 38 00 0A 00 07 00 17 00 00 00 00 00 07 00 54 00 07 00 5A 00 00 F9 00 3B FF 00 28 00 03 00 07 00 17 07 00 2F 00 00 FF 00 49 00 0F 00 00 07 00 2F 00 00 07 00 9A 00 00 01 00 00 00 07 00 54 00 07 00 5A 00 00 FE 00 41 00 07 00 35 07 00 54 FF 00 01 00 12 00 00 07 00 2F 00 00 07 00 9A 00 00 01 00 00 00 07 00 54 00 07 00 5A 00 00 07 00 54 00 01 07 00 35 FF 00 0C 00 0D 00 00 07 00 2F 00 00 07 00 9A 00 00 01 00 00 00 07 00 54 00 00 FF 00 10 00 16 00 00 07 00 2F 00 00 07 00 9A 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 68 00 00 FF 00 2B 00 16 00 00 07 00 2F 00 00 00 00 00 00 00 00 00 07 00 35 00 00 00 00 00 00 00 00 07 00 68 00 00 FF 00 01 00 16 00 00 07 00 2F 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 68 00 01 07 00 35 42 07 00 35 41 07 00 35 FF 00 12 00 03 00 00 07 00 2F 00 01 07 00 9A FF 00 08 00 00 00 01 07 00 9A FD 00 05 00 07 00 17
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public UnwrappedType prepareType(@NotNull final KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof KotlinType)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final UnwrappedType unwrap;
        final UnwrappedType unwrappedType = unwrap = ((KotlinType)type).unwrap();
        UnwrappedType $this$inheritEnhancement;
        if (unwrap instanceof SimpleType) {
            $this$inheritEnhancement = this.transformToNewType((SimpleType)unwrappedType);
        }
        else {
            if (!(unwrap instanceof FlexibleType)) {
                throw new NoWhenBranchMatchedException();
            }
            final SimpleType newLower = this.transformToNewType(((FlexibleType)unwrappedType).getLowerBound());
            final SimpleType newUpper = this.transformToNewType(((FlexibleType)unwrappedType).getUpperBound());
            $this$inheritEnhancement = ((newLower != ((FlexibleType)unwrappedType).getLowerBound() || newUpper != ((FlexibleType)unwrappedType).getUpperBound()) ? KotlinTypeFactory.flexibleType(newLower, newUpper) : unwrappedType);
        }
        return TypeWithEnhancementKt.inheritEnhancement($this$inheritEnhancement, unwrappedType, (Function1<? super KotlinType, ? extends KotlinType>)new KotlinTypePreparator$prepareType.KotlinTypePreparator$prepareType$1((Object)this));
    }
    
    public static final class Default extends KotlinTypePreparator
    {
        @NotNull
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        static {
            INSTANCE = new Default();
        }
    }
}
