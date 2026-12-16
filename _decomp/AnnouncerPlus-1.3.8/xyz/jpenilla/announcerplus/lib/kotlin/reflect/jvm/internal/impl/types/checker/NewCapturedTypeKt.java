// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1#2:291\n1#2:310\n1663#3,8:292\n1611#3,9:300\n1863#3:309\n1864#3:311\n1620#3:312\n1734#3,3:313\n1557#3:316\n1628#3,3:317\n1628#3,3:320\n1557#3:323\n1628#3,3:324\n*S KotlinDebug\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeKt\n*L\n122#1:310\n117#1:292,8\n122#1:300,9\n122#1:309\n122#1:311\n122#1:312\n154#1:313,3\n156#1:316\n156#1:317,3\n176#1:320,3\n81#1:323\n81#1:324,3\n*E\n" })
public final class NewCapturedTypeKt
{
    @Nullable
    public static final SimpleType captureFromArguments(@NotNull final SimpleType type, @NotNull final CaptureStatus status) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        final List<TypeProjection> captureArguments = captureArguments(type, status);
        SimpleType replaceArguments;
        if (captureArguments != null) {
            final List it = captureArguments;
            final int n = 0;
            replaceArguments = replaceArguments(type, it);
        }
        else {
            replaceArguments = null;
        }
        return replaceArguments;
    }
    
    private static final SimpleType replaceArguments(final UnwrappedType $this$replaceArguments, final List<? extends TypeProjection> arguments) {
        return KotlinTypeFactory.simpleType$default($this$replaceArguments.getAttributes(), $this$replaceArguments.getConstructor(), arguments, $this$replaceArguments.isMarkedNullable(), null, 16, null);
    }
    
    private static final List<TypeProjection> captureArguments(final UnwrappedType type, final CaptureStatus status) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType.getArguments:()Ljava/util/List;
        //     4: invokeinterface java/util/List.size:()I
        //     9: aload_0         /* type */
        //    10: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    18: invokeinterface java/util/List.size:()I
        //    23: if_icmpeq       28
        //    26: aconst_null    
        //    27: areturn        
        //    28: aload_0         /* type */
        //    29: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType.getArguments:()Ljava/util/List;
        //    32: astore_2        /* arguments */
        //    33: aload_2         /* arguments */
        //    34: checkcast       Ljava/lang/Iterable;
        //    37: astore_3        /* $this$all$iv */
        //    38: iconst_0       
        //    39: istore          $i$f$all
        //    41: aload_3         /* $this$all$iv */
        //    42: instanceof      Ljava/util/Collection;
        //    45: ifeq            64
        //    48: aload_3         /* $this$all$iv */
        //    49: checkcast       Ljava/util/Collection;
        //    52: invokeinterface java/util/Collection.isEmpty:()Z
        //    57: ifeq            64
        //    60: iconst_1       
        //    61: goto            127
        //    64: aload_3         /* $this$all$iv */
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore          5
        //    72: aload           5
        //    74: invokeinterface java/util/Iterator.hasNext:()Z
        //    79: ifeq            126
        //    82: aload           5
        //    84: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    89: astore          element$iv
        //    91: aload           element$iv
        //    93: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    96: astore          it
        //    98: iconst_0       
        //    99: istore          $i$a$-all-NewCapturedTypeKt$captureArguments$1
        //   101: aload           it
        //   103: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   108: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   111: if_acmpne       118
        //   114: iconst_1       
        //   115: goto            119
        //   118: iconst_0       
        //   119: ifne            72
        //   122: iconst_0       
        //   123: goto            127
        //   126: iconst_1       
        //   127: ifeq            132
        //   130: aconst_null    
        //   131: areturn        
        //   132: aload_2         /* arguments */
        //   133: checkcast       Ljava/lang/Iterable;
        //   136: aload_0         /* type */
        //   137: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   140: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   145: dup            
        //   146: ldc             "getParameters(...)"
        //   148: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   151: checkcast       Ljava/lang/Iterable;
        //   154: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   157: checkcast       Ljava/lang/Iterable;
        //   160: astore          $this$map$iv
        //   162: iconst_0       
        //   163: istore          $i$f$map
        //   165: aload           $this$map$iv
        //   167: astore          6
        //   169: new             Ljava/util/ArrayList;
        //   172: dup            
        //   173: aload           $this$map$iv
        //   175: bipush          10
        //   177: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   180: invokespecial   java/util/ArrayList.<init>:(I)V
        //   183: checkcast       Ljava/util/Collection;
        //   186: astore          destination$iv$iv
        //   188: iconst_0       
        //   189: istore          $i$f$mapTo
        //   191: aload           $this$mapTo$iv$iv
        //   193: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   198: astore          9
        //   200: aload           9
        //   202: invokeinterface java/util/Iterator.hasNext:()Z
        //   207: ifeq            347
        //   210: aload           9
        //   212: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   217: astore          item$iv$iv
        //   219: aload           destination$iv$iv
        //   221: aload           item$iv$iv
        //   223: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   226: astore          11
        //   228: astore          17
        //   230: iconst_0       
        //   231: istore          $i$a$-map-NewCapturedTypeKt$captureArguments$capturedArguments$1
        //   233: aload           11
        //   235: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //   238: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   241: astore          projection
        //   243: aload           11
        //   245: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //   248: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   251: astore          parameter
        //   253: aload           projection
        //   255: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   260: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   263: if_acmpne       271
        //   266: aload           projection
        //   268: goto            335
        //   271: aload           projection
        //   273: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   278: ifne            307
        //   281: aload           projection
        //   283: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   288: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   291: if_acmpne       307
        //   294: aload           projection
        //   296: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   304: goto            308
        //   307: aconst_null    
        //   308: astore          lowerType
        //   310: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   313: dup            
        //   314: aload_1         /* status */
        //   315: aload           lowerType
        //   317: aload           projection
        //   319: aload           parameter
        //   321: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   324: aload           parameter
        //   326: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   329: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   332: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   335: aload           17
        //   337: swap           
        //   338: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   343: pop            
        //   344: goto            200
        //   347: aload           destination$iv$iv
        //   349: checkcast       Ljava/util/List;
        //   352: nop            
        //   353: astore_3        /* capturedArguments */
        //   354: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;
        //   357: aload_0         /* type */
        //   358: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   361: aload_3         /* capturedArguments */
        //   362: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion.create:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   365: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution.buildSubstitutor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   368: astore          substitutor
        //   370: iconst_0       
        //   371: istore          index
        //   373: aload_2         /* arguments */
        //   374: checkcast       Ljava/util/Collection;
        //   377: invokeinterface java/util/Collection.size:()I
        //   382: istore          6
        //   384: iload           index
        //   386: iload           6
        //   388: if_icmpge       654
        //   391: aload_2         /* arguments */
        //   392: iload           index
        //   394: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   399: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   402: astore          oldProjection
        //   404: aload_3         /* capturedArguments */
        //   405: iload           index
        //   407: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   412: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   415: astore          newProjection
        //   417: aload           oldProjection
        //   419: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   424: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   427: if_acmpeq       648
        //   430: aload_0         /* type */
        //   431: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   434: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   439: iload           index
        //   441: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   446: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   449: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   454: dup            
        //   455: ldc             "getUpperBounds(...)"
        //   457: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   460: checkcast       Ljava/lang/Iterable;
        //   463: astore          10
        //   465: new             Ljava/util/ArrayList;
        //   468: dup            
        //   469: invokespecial   java/util/ArrayList.<init>:()V
        //   472: checkcast       Ljava/util/List;
        //   475: checkcast       Ljava/util/Collection;
        //   478: astore          11
        //   480: nop            
        //   481: iconst_0       
        //   482: istore          $i$f$mapTo
        //   484: aload           $this$mapTo$iv
        //   486: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   491: astore          13
        //   493: aload           13
        //   495: invokeinterface java/util/Iterator.hasNext:()Z
        //   500: ifeq            560
        //   503: aload           13
        //   505: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   510: astore          item$iv
        //   512: aload           destination$iv
        //   514: aload           item$iv
        //   516: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   519: astore          15
        //   521: astore          17
        //   523: iconst_0       
        //   524: istore          $i$a$-mapTo-NewCapturedTypeKt$captureArguments$capturedTypeSupertypes$1
        //   526: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypePreparator$Default.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypePreparator$Default;
        //   529: aload           substitutor
        //   531: aload           it
        //   533: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   536: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.safeSubstitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   539: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   542: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   545: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypePreparator$Default.prepareType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   548: aload           17
        //   550: swap           
        //   551: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   556: pop            
        //   557: goto            493
        //   560: aload           destination$iv
        //   562: checkcast       Ljava/util/List;
        //   565: astore          capturedTypeSupertypes
        //   567: aload           oldProjection
        //   569: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   574: ifne            620
        //   577: aload           oldProjection
        //   579: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   584: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   587: if_acmpne       620
        //   590: aload           capturedTypeSupertypes
        //   592: checkcast       Ljava/util/Collection;
        //   595: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypePreparator$Default.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypePreparator$Default;
        //   598: aload           oldProjection
        //   600: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   605: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   608: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   611: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypePreparator$Default.prepareType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   614: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   619: pop            
        //   620: aload           newProjection
        //   622: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   627: dup            
        //   628: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType"
        //   630: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   633: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   636: astore          capturedType
        //   638: aload           capturedType
        //   640: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //   643: aload           capturedTypeSupertypes
        //   645: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor.initializeSupertypes:(Ljava/util/List;)V
        //   648: iinc            index, 1
        //   651: goto            384
        //   654: aload_3         /* capturedArguments */
        //   655: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;>;
        //    StackMapTable: 00 14 1C FD 00 23 07 00 31 07 00 5F FF 00 07 00 06 07 00 27 07 00 6A 07 00 31 00 00 07 00 6C 00 00 2D 40 01 F8 00 06 40 01 04 FF 00 43 00 0A 07 00 27 07 00 6A 07 00 31 00 00 00 00 07 00 61 00 07 00 6C 00 00 FF 00 46 00 12 07 00 27 07 00 6A 07 00 31 00 00 00 00 07 00 61 00 07 00 6C 00 00 00 07 00 75 07 00 9E 00 00 07 00 61 00 00 23 40 07 00 27 FF 00 1A 00 12 07 00 27 07 00 6A 07 00 31 00 00 00 00 07 00 61 00 07 00 6C 00 00 00 00 00 00 00 07 00 61 00 01 07 00 75 FF 00 0B 00 08 07 00 27 00 07 00 31 00 00 00 00 07 00 61 00 00 FF 00 24 00 07 07 00 27 00 07 00 31 07 00 31 07 00 D1 01 01 00 00 FF 00 6C 00 0E 07 00 27 00 07 00 31 07 00 31 07 00 D1 01 01 07 00 75 07 00 75 00 00 07 00 61 00 07 00 6C 00 00 F9 00 42 FF 00 3B 00 0A 07 00 27 00 07 00 31 07 00 31 07 00 D1 01 01 00 07 00 75 07 00 31 00 00 F8 00 1B FF 00 05 00 04 00 00 00 07 00 31 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
