// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ntypeEnhancementUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeEnhancementUtils.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/TypeEnhancementUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1#2:62\n1#2:73\n1#2:86\n1#2:99\n1611#3,9:63\n1863#3:72\n1864#3:74\n1620#3:75\n1611#3,9:76\n1863#3:85\n1864#3:87\n1620#3:88\n1611#3,9:89\n1863#3:98\n1864#3:100\n1620#3:101\n1755#3,3:102\n*S KotlinDebug\n*F\n+ 1 typeEnhancementUtils.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/TypeEnhancementUtilsKt\n*L\n41#1:73\n43#1:86\n45#1:99\n41#1:63,9\n41#1:72\n41#1:74\n41#1:75\n43#1:76,9\n43#1:85\n43#1:87\n43#1:88\n45#1:89,9\n45#1:98\n45#1:100\n45#1:101\n54#1:102,3\n*E\n" })
public final class TypeEnhancementUtilsKt
{
    private static final <T> T select(final Set<? extends T> $this$select, final T low, final T high, final T own, final boolean isCovariant) {
        if (isCovariant) {
            final Object supertypeQualifier = $this$select.contains(low) ? low : ($this$select.contains(high) ? high : null);
            Object o;
            if (Intrinsics.areEqual(supertypeQualifier, low) && Intrinsics.areEqual(own, high)) {
                o = null;
            }
            else if ((o = own) == null) {
                o = supertypeQualifier;
            }
            return (T)o;
        }
        Set<Object> set = null;
        Label_0094: {
            if (own != null) {
                final Object it = own;
                final int n = 0;
                if ((set = CollectionsKt___CollectionsKt.toSet((Iterable<?>)SetsKt___SetsKt.plus($this$select, own))) != null) {
                    break Label_0094;
                }
            }
            set = (Set<Object>)$this$select;
        }
        final Set effectiveSet = set;
        return CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends T>)effectiveSet);
    }
    
    private static final NullabilityQualifier select(final Set<? extends NullabilityQualifier> $this$select, final NullabilityQualifier own, final boolean isCovariant) {
        return (own == NullabilityQualifier.FORCE_FLEXIBILITY) ? NullabilityQualifier.FORCE_FLEXIBILITY : select($this$select, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, own, isCovariant);
    }
    
    private static final NullabilityQualifier getNullabilityForErrors(final JavaTypeQualifiers $this$nullabilityForErrors) {
        return $this$nullabilityForErrors.isNullabilityQualifierForWarning() ? null : $this$nullabilityForErrors.getNullability();
    }
    
    @NotNull
    public static final JavaTypeQualifiers computeQualifiersForOverride(@NotNull final JavaTypeQualifiers $this$computeQualifiersForOverride, @NotNull final Collection<JavaTypeQualifiers> superQualifiers, final boolean isCovariant, final boolean isForVarargParameter, final boolean ignoreDeclarationNullabilityAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* superQualifiers */
        //     7: ldc             "superQualifiers"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* superQualifiers */
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore          $this$mapNotNull$iv
        //    18: iconst_0       
        //    19: istore          $i$f$mapNotNull
        //    21: aload           $this$mapNotNull$iv
        //    23: astore          8
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: invokespecial   java/util/ArrayList.<init>:()V
        //    32: checkcast       Ljava/util/Collection;
        //    35: astore          destination$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$mapNotNullTo
        //    40: aload           $this$mapNotNullTo$iv$iv
        //    42: astore          $this$forEach$iv$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$forEach
        //    47: aload           $this$forEach$iv$iv$iv
        //    49: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    54: astore          13
        //    56: aload           13
        //    58: invokeinterface java/util/Iterator.hasNext:()Z
        //    63: ifeq            124
        //    66: aload           13
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: astore          element$iv$iv$iv
        //    75: aload           element$iv$iv$iv
        //    77: astore          element$iv$iv
        //    79: iconst_0       
        //    80: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    82: aload           element$iv$iv
        //    84: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    87: astore          it
        //    89: iconst_0       
        //    90: istore          $i$a$-mapNotNull-TypeEnhancementUtilsKt$computeQualifiersForOverride$newNullabilityForErrors$1
        //    92: aload           it
        //    94: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementUtilsKt.getNullabilityForErrors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //    97: dup            
        //    98: ifnull          119
        //   101: astore          it$iv$iv
        //   103: iconst_0       
        //   104: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   106: aload           destination$iv$iv
        //   108: aload           it$iv$iv
        //   110: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   115: pop            
        //   116: goto            120
        //   119: pop            
        //   120: nop            
        //   121: goto            56
        //   124: nop            
        //   125: aload           destination$iv$iv
        //   127: checkcast       Ljava/util/List;
        //   130: nop            
        //   131: checkcast       Ljava/lang/Iterable;
        //   134: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   137: aload_0         /* $this$computeQualifiersForOverride */
        //   138: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementUtilsKt.getNullabilityForErrors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   141: iload_2         /* isCovariant */
        //   142: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementUtilsKt.select:(Ljava/util/Set;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   145: astore          newNullabilityForErrors
        //   147: aload           newNullabilityForErrors
        //   149: dup            
        //   150: ifnonnull       287
        //   153: pop            
        //   154: aload_1         /* superQualifiers */
        //   155: checkcast       Ljava/lang/Iterable;
        //   158: astore          $this$mapNotNull$iv
        //   160: iconst_0       
        //   161: istore          $i$f$mapNotNull
        //   163: aload           $this$mapNotNull$iv
        //   165: astore          9
        //   167: new             Ljava/util/ArrayList;
        //   170: dup            
        //   171: invokespecial   java/util/ArrayList.<init>:()V
        //   174: checkcast       Ljava/util/Collection;
        //   177: astore          destination$iv$iv
        //   179: iconst_0       
        //   180: istore          $i$f$mapNotNullTo
        //   182: aload           $this$mapNotNullTo$iv$iv
        //   184: astore          $this$forEach$iv$iv$iv
        //   186: iconst_0       
        //   187: istore          $i$f$forEach
        //   189: aload           $this$forEach$iv$iv$iv
        //   191: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   196: astore          14
        //   198: aload           14
        //   200: invokeinterface java/util/Iterator.hasNext:()Z
        //   205: ifeq            266
        //   208: aload           14
        //   210: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   215: astore          element$iv$iv$iv
        //   217: aload           element$iv$iv$iv
        //   219: astore          element$iv$iv
        //   221: iconst_0       
        //   222: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   224: aload           element$iv$iv
        //   226: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   229: astore          it
        //   231: iconst_0       
        //   232: istore          $i$a$-mapNotNull-TypeEnhancementUtilsKt$computeQualifiersForOverride$newNullability$1
        //   234: aload           it
        //   236: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getNullability:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   239: dup            
        //   240: ifnull          261
        //   243: astore          it$iv$iv
        //   245: iconst_0       
        //   246: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   248: aload           destination$iv$iv
        //   250: aload           it$iv$iv
        //   252: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   257: pop            
        //   258: goto            262
        //   261: pop            
        //   262: nop            
        //   263: goto            198
        //   266: nop            
        //   267: aload           destination$iv$iv
        //   269: checkcast       Ljava/util/List;
        //   272: nop            
        //   273: checkcast       Ljava/lang/Iterable;
        //   276: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   279: aload_0         /* $this$computeQualifiersForOverride */
        //   280: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getNullability:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   283: iload_2         /* isCovariant */
        //   284: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementUtilsKt.select:(Ljava/util/Set;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   287: astore          newNullability
        //   289: aload_1         /* superQualifiers */
        //   290: checkcast       Ljava/lang/Iterable;
        //   293: astore          $this$mapNotNull$iv
        //   295: iconst_0       
        //   296: istore          $i$f$mapNotNull
        //   298: aload           $this$mapNotNull$iv
        //   300: astore          10
        //   302: new             Ljava/util/ArrayList;
        //   305: dup            
        //   306: invokespecial   java/util/ArrayList.<init>:()V
        //   309: checkcast       Ljava/util/Collection;
        //   312: astore          destination$iv$iv
        //   314: iconst_0       
        //   315: istore          $i$f$mapNotNullTo
        //   317: aload           $this$mapNotNullTo$iv$iv
        //   319: astore          $this$forEach$iv$iv$iv
        //   321: iconst_0       
        //   322: istore          $i$f$forEach
        //   324: aload           $this$forEach$iv$iv$iv
        //   326: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   331: astore          15
        //   333: aload           15
        //   335: invokeinterface java/util/Iterator.hasNext:()Z
        //   340: ifeq            401
        //   343: aload           15
        //   345: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   350: astore          element$iv$iv$iv
        //   352: aload           element$iv$iv$iv
        //   354: astore          element$iv$iv
        //   356: iconst_0       
        //   357: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   359: aload           element$iv$iv
        //   361: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   364: astore          it
        //   366: iconst_0       
        //   367: istore          $i$a$-mapNotNull-TypeEnhancementUtilsKt$computeQualifiersForOverride$newMutability$1
        //   369: aload           it
        //   371: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getMutability:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //   374: dup            
        //   375: ifnull          396
        //   378: astore          it$iv$iv
        //   380: iconst_0       
        //   381: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   383: aload           destination$iv$iv
        //   385: aload           it$iv$iv
        //   387: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   392: pop            
        //   393: goto            397
        //   396: pop            
        //   397: nop            
        //   398: goto            333
        //   401: nop            
        //   402: aload           destination$iv$iv
        //   404: checkcast       Ljava/util/List;
        //   407: nop            
        //   408: checkcast       Ljava/lang/Iterable;
        //   411: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   414: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier.MUTABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //   417: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier.READ_ONLY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //   420: aload_0         /* $this$computeQualifiersForOverride */
        //   421: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getMutability:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //   424: iload_2         /* isCovariant */
        //   425: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementUtilsKt.select:(Ljava/util/Set;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
        //   428: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //   431: astore          newMutability
        //   433: aload           newNullability
        //   435: dup            
        //   436: ifnull          482
        //   439: astore          9
        //   441: aload           9
        //   443: astore          it
        //   445: iconst_0       
        //   446: istore          $i$a$-takeUnless-TypeEnhancementUtilsKt$computeQualifiersForOverride$realNullability$1
        //   448: iload           ignoreDeclarationNullabilityAnnotations
        //   450: ifne            465
        //   453: iload_3         /* isForVarargParameter */
        //   454: ifeq            469
        //   457: aload           it
        //   459: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NULLABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   462: if_acmpne       469
        //   465: iconst_1       
        //   466: goto            470
        //   469: iconst_0       
        //   470: ifne            478
        //   473: aload           9
        //   475: goto            484
        //   478: aconst_null    
        //   479: goto            484
        //   482: pop            
        //   483: aconst_null    
        //   484: astore          realNullability
        //   486: aload           realNullability
        //   488: aload           newMutability
        //   490: aload           realNullability
        //   492: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   495: if_acmpne       601
        //   498: aload_0         /* $this$computeQualifiersForOverride */
        //   499: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getDefinitelyNotNull:()Z
        //   502: ifne            597
        //   505: aload_1         /* superQualifiers */
        //   506: checkcast       Ljava/lang/Iterable;
        //   509: astore          9
        //   511: astore          24
        //   513: astore          23
        //   515: iconst_0       
        //   516: istore          $i$f$any
        //   518: aload           $this$any$iv
        //   520: checkcast       Ljava/util/Collection;
        //   523: invokeinterface java/util/Collection.isEmpty:()Z
        //   528: ifeq            535
        //   531: iconst_0       
        //   532: goto            586
        //   535: aload           $this$any$iv
        //   537: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   542: astore          11
        //   544: aload           11
        //   546: invokeinterface java/util/Iterator.hasNext:()Z
        //   551: ifeq            585
        //   554: aload           11
        //   556: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   561: astore          element$iv
        //   563: aload           element$iv
        //   565: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   568: astore          it
        //   570: iconst_0       
        //   571: istore          $i$a$-any-TypeEnhancementUtilsKt$computeQualifiersForOverride$1
        //   573: aload           it
        //   575: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getDefinitelyNotNull:()Z
        //   578: ifeq            544
        //   581: iconst_1       
        //   582: goto            586
        //   585: iconst_0       
        //   586: istore          25
        //   588: aload           23
        //   590: aload           24
        //   592: iload           25
        //   594: ifeq            601
        //   597: iconst_1       
        //   598: goto            602
        //   601: iconst_0       
        //   602: aload           realNullability
        //   604: ifnull          618
        //   607: aload           newNullabilityForErrors
        //   609: aload           newNullability
        //   611: if_acmpeq       618
        //   614: iconst_1       
        //   615: goto            619
        //   618: iconst_0       
        //   619: istore          26
        //   621: istore          27
        //   623: astore          28
        //   625: astore          29
        //   627: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   630: dup            
        //   631: aload           29
        //   633: aload           28
        //   635: iload           27
        //   637: iload           26
        //   639: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZ)V
        //   642: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;>;ZZZ)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    StackMapTable: 00 1C FF 00 38 00 0E 07 00 4A 07 00 68 01 01 01 00 00 00 00 07 00 68 00 00 00 07 00 6E 00 00 7E 07 00 3A 00 FF 00 03 00 0A 07 00 4A 07 00 68 01 01 01 00 00 00 00 07 00 68 00 00 FF 00 49 00 0F 07 00 4A 07 00 68 01 01 01 07 00 3A 00 00 00 00 07 00 68 00 00 00 07 00 6E 00 00 7E 07 00 3A 00 FF 00 03 00 0B 07 00 4A 07 00 68 01 01 01 07 00 3A 00 00 00 00 07 00 68 00 00 FF 00 14 00 06 07 00 4A 07 00 68 01 01 01 07 00 3A 00 01 07 00 3A FF 00 2D 00 10 07 00 4A 07 00 68 01 01 01 07 00 3A 07 00 3A 00 00 00 00 07 00 68 00 00 00 07 00 6E 00 00 7E 07 00 84 00 FF 00 03 00 0C 07 00 4A 07 00 68 01 01 01 07 00 3A 07 00 3A 00 00 00 00 07 00 68 00 00 FF 00 3F 00 0A 07 00 4A 07 00 68 00 00 00 07 00 3A 07 00 3A 07 00 84 00 07 00 3A 00 00 03 40 01 F9 00 07 43 07 00 3A 41 07 00 3A FF 00 32 00 19 00 00 00 00 00 07 00 3A 07 00 3A 00 07 00 3A 07 00 1F 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 3A 07 00 84 00 00 FF 00 08 00 19 00 00 00 00 00 07 00 3A 07 00 3A 00 07 00 3A 00 00 07 00 6E 00 00 00 00 00 00 00 00 00 00 00 07 00 3A 07 00 84 00 00 FF 00 28 00 19 00 00 00 00 00 07 00 3A 07 00 3A 00 07 00 3A 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 3A 07 00 84 00 00 40 01 FF 00 0A 00 09 00 00 00 00 00 07 00 3A 07 00 3A 00 07 00 3A 00 02 07 00 3A 07 00 84 FF 00 03 00 09 00 00 00 00 00 07 00 3A 07 00 3A 00 07 00 3A 00 02 07 00 3A 07 00 84 FF 00 00 00 09 00 00 00 00 00 07 00 3A 07 00 3A 00 07 00 3A 00 03 07 00 3A 07 00 84 01 FF 00 0F 00 00 00 03 07 00 3A 07 00 84 01 FF 00 00 00 00 00 04 07 00 3A 07 00 84 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final boolean hasEnhancedNullability(@NotNull final TypeSystemCommonBackendContext $this$hasEnhancedNullability, @NotNull final KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter($this$hasEnhancedNullability, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        final FqName enhanced_NULLABILITY_ANNOTATION = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(enhanced_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return $this$hasEnhancedNullability.hasAnnotation(type, enhanced_NULLABILITY_ANNOTATION);
    }
}
