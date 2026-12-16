// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;

@SourceDebugExtension({ "SMAP\nKotlinTypePreparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 5 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt$transformComponents$1\n*L\n1#1,76:1\n1#2:77\n1557#3:78\n1628#3,3:79\n1557#3:82\n1628#3,3:83\n1557#3:92\n1628#3,2:93\n1630#3:102\n98#4,6:86\n104#4:95\n105#4,5:97\n112#4,7:103\n99#5:96\n*S KotlinDebug\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n*L\n27#1:78\n27#1:79,3\n37#1:82\n37#1:83,3\n48#1:92\n48#1:93,2\n48#1:102\n48#1:86,6\n48#1:95\n48#1:97,5\n48#1:103,7\n48#1:96\n*E\n" })
public abstract class KotlinTypePreparator extends AbstractTypePreparator
{
    private final SimpleType transformToNewType(final SimpleType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //     4: astore_2        /* constructor */
        //     5: aload_2         /* constructor */
        //     6: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //     9: ifeq            287
        //    12: aload_2         /* constructor */
        //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getProjection:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    19: astore          5
        //    21: aload           5
        //    23: astore          it
        //    25: iconst_0       
        //    26: istore          $i$a$-takeIf-KotlinTypePreparator$transformToNewType$lowerType$1
        //    28: aload           it
        //    30: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //    35: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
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
        //    59: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    64: dup            
        //    65: ifnull          74
        //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    71: goto            76
        //    74: pop            
        //    75: aconst_null    
        //    76: astore_3        /* lowerType */
        //    77: aload_2         /* constructor */
        //    78: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    81: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getNewTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //    84: ifnonnull       249
        //    87: aload_2         /* constructor */
        //    88: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    91: aload_2         /* constructor */
        //    92: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    95: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getProjection:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    98: aload_2         /* constructor */
        //    99: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //   102: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getSupertypes:()Ljava/util/Collection;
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
        //   129: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //   175: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   178: astore          11
        //   180: astore          25
        //   182: iconst_0       
        //   183: istore          $i$a$-map-KotlinTypePreparator$transformToNewType$1
        //   185: aload           it
        //   187: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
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
        //   229: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //   232: dup            
        //   233: aload           30
        //   235: aload           29
        //   237: aload           28
        //   239: iload           27
        //   241: aload           26
        //   243: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   246: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.setNewTypeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;)V
        //   249: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   252: dup            
        //   253: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus.FOR_SUBTYPING:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;
        //   256: aload_2         /* constructor */
        //   257: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //   260: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getNewTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //   263: dup            
        //   264: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   267: aload_3         /* lowerType */
        //   268: aload_1         /* type */
        //   269: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getAttributes:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   272: aload_1         /* type */
        //   273: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   276: iconst_0       
        //   277: bipush          32
        //   279: aconst_null    
        //   280: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ZZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   283: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   286: areturn        
        //   287: aload_2         /* constructor */
        //   288: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor;
        //   291: ifeq            439
        //   294: aload_2         /* constructor */
        //   295: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor;
        //   298: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor.getSupertypes:()Ljava/util/Collection;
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
        //   321: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //   351: ifeq            398
        //   354: aload           9
        //   356: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   361: astore          item$iv$iv
        //   363: aload           destination$iv$iv
        //   365: aload           item$iv$iv
        //   367: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   370: astore          11
        //   372: astore          23
        //   374: iconst_0       
        //   375: istore          $i$a$-map-KotlinTypePreparator$transformToNewType$newConstructor$1
        //   377: aload           it
        //   379: aload_1         /* type */
        //   380: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   383: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeNullableAsSpecified:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   386: aload           23
        //   388: swap           
        //   389: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   394: pop            
        //   395: goto            344
        //   398: aload           destination$iv$iv
        //   400: checkcast       Ljava/util/List;
        //   403: nop            
        //   404: checkcast       Ljava/util/Collection;
        //   407: astore          31
        //   409: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   412: dup            
        //   413: aload           31
        //   415: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   418: astore_3        /* newConstructor */
        //   419: aload_1         /* type */
        //   420: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getAttributes:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   423: aload_3         /* newConstructor */
        //   424: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   427: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   430: iconst_0       
        //   431: aload_1         /* type */
        //   432: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   435: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   438: areturn        
        //   439: aload_2         /* constructor */
        //   440: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   443: ifeq            696
        //   446: aload_1         /* type */
        //   447: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   450: ifeq            696
        //   453: aload_2         /* constructor */
        //   454: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   457: astore          $this$transformComponents_u24default$iv
        //   459: iconst_0       
        //   460: istore          $i$f$transformComponents
        //   462: iconst_0       
        //   463: istore          changed$iv
        //   465: aload           $this$transformComponents_u24default$iv
        //   467: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getSupertypes:()Ljava/util/Collection;
        //   470: checkcast       Ljava/lang/Iterable;
        //   473: astore          $this$map$iv$iv
        //   475: iconst_0       
        //   476: istore          $i$f$map
        //   478: aload           $this$map$iv$iv
        //   480: astore          11
        //   482: new             Ljava/util/ArrayList;
        //   485: dup            
        //   486: aload           $this$map$iv$iv
        //   488: bipush          10
        //   490: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   493: invokespecial   java/util/ArrayList.<init>:(I)V
        //   496: checkcast       Ljava/util/Collection;
        //   499: astore          destination$iv$iv$iv
        //   501: iconst_0       
        //   502: istore          $i$f$mapTo
        //   504: aload           $this$mapTo$iv$iv$iv
        //   506: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   511: astore          14
        //   513: aload           14
        //   515: invokeinterface java/util/Iterator.hasNext:()Z
        //   520: ifeq            594
        //   523: aload           14
        //   525: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   530: astore          item$iv$iv$iv
        //   532: aload           destination$iv$iv$iv
        //   534: aload           item$iv$iv$iv
        //   536: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   539: astore          16
        //   541: astore          17
        //   543: iconst_0       
        //   544: istore          $i$a$-map-IntersectionTypeConstructorKt$transformComponents$newSupertypes$1$iv
        //   546: aload           it$iv
        //   548: astore          19
        //   550: iconst_0       
        //   551: istore          $i$a$-transformComponents-IntersectionTypeConstructorKt$transformComponents$1
        //   553: aload           19
        //   555: astore          it
        //   557: iconst_1       
        //   558: ifeq            579
        //   561: iconst_1       
        //   562: istore          changed$iv
        //   564: aload           it$iv
        //   566: astore          it
        //   568: iconst_0       
        //   569: istore          $i$a$-transformComponents$default-KotlinTypePreparator$transformToNewType$newConstructor$2
        //   571: aload           it
        //   573: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.makeNullable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   576: goto            581
        //   579: aload           it$iv
        //   581: nop            
        //   582: aload           17
        //   584: swap           
        //   585: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   590: pop            
        //   591: goto            513
        //   594: aload           destination$iv$iv$iv
        //   596: checkcast       Ljava/util/List;
        //   599: nop            
        //   600: astore          newSupertypes$iv
        //   602: iload           changed$iv
        //   604: ifne            611
        //   607: aconst_null    
        //   608: goto            681
        //   611: aload           $this$transformComponents_u24default$iv
        //   613: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getAlternativeType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   616: dup            
        //   617: ifnull          660
        //   620: astore          alternative$iv
        //   622: iconst_0       
        //   623: istore          $i$a$-let-IntersectionTypeConstructorKt$transformComponents$updatedAlternative$1$iv
        //   625: aload           alternative$iv
        //   627: astore          19
        //   629: iconst_0       
        //   630: istore          $i$a$-transformComponents-IntersectionTypeConstructorKt$transformComponents$1
        //   632: aload           19
        //   634: astore          it
        //   636: iconst_1       
        //   637: ifeq            655
        //   640: aload           alternative$iv
        //   642: astore          it
        //   644: iconst_0       
        //   645: istore          $i$a$-transformComponents$default-KotlinTypePreparator$transformToNewType$newConstructor$2
        //   647: aload           it
        //   649: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.makeNullable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   652: goto            657
        //   655: aload           alternative$iv
        //   657: goto            662
        //   660: pop            
        //   661: aconst_null    
        //   662: astore          updatedAlternative$iv
        //   664: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   667: dup            
        //   668: aload           newSupertypes$iv
        //   670: checkcast       Ljava/util/Collection;
        //   673: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   676: aload           updatedAlternative$iv
        //   678: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.setAlternative:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   681: dup            
        //   682: ifnonnull       690
        //   685: pop            
        //   686: aload_2         /* constructor */
        //   687: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   690: astore_3        /* newConstructor */
        //   691: aload_3         /* newConstructor */
        //   692: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.createType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   695: areturn        
        //   696: aload_1         /* type */
        //   697: areturn        
        //    StackMapTable: 00 19 FF 00 2D 00 06 00 07 00 17 07 00 2F 00 00 07 00 23 00 00 40 01 F8 00 07 40 07 00 23 52 07 00 3B 41 07 00 3D FF 00 4B 00 19 00 07 00 17 07 00 2F 07 00 3D 00 00 00 07 00 54 00 07 00 5A 00 00 00 00 00 00 00 00 00 00 00 00 07 00 1D 00 07 00 23 00 00 FF 00 31 00 19 00 07 00 17 07 00 2F 07 00 3D 00 00 00 07 00 54 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 1D 00 07 00 23 00 00 FF 00 2E 00 04 00 07 00 17 07 00 2F 07 00 3D 00 00 FA 00 25 FF 00 38 00 0A 00 07 00 17 00 00 00 00 00 07 00 54 00 07 00 5A 00 00 F9 00 35 FF 00 28 00 03 00 07 00 17 07 00 2F 00 00 FF 00 49 00 0F 00 00 07 00 2F 00 00 07 00 94 00 00 01 00 00 00 07 00 54 00 07 00 5A 00 00 FE 00 41 00 07 00 35 07 00 54 FF 00 01 00 12 00 00 07 00 2F 00 00 07 00 94 00 00 01 00 00 00 07 00 54 00 07 00 5A 00 00 07 00 54 00 01 07 00 35 FF 00 0C 00 0D 00 00 07 00 2F 00 00 07 00 94 00 00 01 00 00 00 07 00 54 00 00 FF 00 10 00 16 00 00 07 00 2F 00 00 07 00 94 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 68 00 00 FF 00 2B 00 16 00 00 07 00 2F 00 00 00 00 00 00 00 00 00 07 00 35 00 00 00 00 00 00 00 00 07 00 68 00 00 FF 00 01 00 16 00 00 07 00 2F 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 68 00 01 07 00 35 42 07 00 35 41 07 00 35 FF 00 12 00 03 00 00 07 00 2F 00 01 07 00 94 FF 00 08 00 00 00 01 07 00 94 FD 00 05 00 07 00 17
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
