// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import java.util.Collection;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nIntersectionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/TypeIntersector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1557#2:184\n1628#2,2:185\n1630#2:188\n1797#2,3:189\n1628#2,3:192\n1557#2:195\n1628#2,3:196\n2669#2,7:199\n1755#2,3:206\n1#3:187\n*S KotlinDebug\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/TypeIntersector\n*L\n80#1:184\n80#1:185,2\n80#1:188\n87#1:189,3\n98#1:192,3\n104#1:195\n104#1:196,3\n104#1:199,7\n137#1:206,3\n*E\n" })
public final class TypeIntersector
{
    @NotNull
    public static final TypeIntersector INSTANCE;
    
    private TypeIntersector() {
    }
    
    @NotNull
    public final SimpleType intersectTypes$descriptors(@NotNull final List<? extends SimpleType> types) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "types"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* types */
        //     7: invokeinterface java/util/List.size:()I
        //    12: iconst_1       
        //    13: if_icmple       20
        //    16: iconst_1       
        //    17: goto            21
        //    20: iconst_0       
        //    21: istore_2       
        //    22: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    25: ifeq            68
        //    28: iload_2        
        //    29: ifne            68
        //    32: iconst_0       
        //    33: istore_3        /* $i$a$-assert-TypeIntersector$intersectTypes$1 */
        //    34: new             Ljava/lang/StringBuilder;
        //    37: dup            
        //    38: invokespecial   java/lang/StringBuilder.<init>:()V
        //    41: ldc             "Size should be at least 2, but it is "
        //    43: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    46: aload_1         /* types */
        //    47: invokeinterface java/util/List.size:()I
        //    52: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    55: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    58: astore_3        /* $i$a$-assert-TypeIntersector$intersectTypes$1 */
        //    59: new             Ljava/lang/AssertionError;
        //    62: dup            
        //    63: aload_3        
        //    64: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    67: athrow         
        //    68: new             Ljava/util/ArrayList;
        //    71: dup            
        //    72: invokespecial   java/util/ArrayList.<init>:()V
        //    75: astore_2        /* inputTypes */
        //    76: aload_1         /* types */
        //    77: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    82: astore_3       
        //    83: aload_3        
        //    84: invokeinterface java/util/Iterator.hasNext:()Z
        //    89: ifeq            285
        //    92: aload_3        
        //    93: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    98: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   101: astore          type
        //   103: aload           type
        //   105: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   108: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   111: ifeq            275
        //   114: aload_2         /* inputTypes */
        //   115: aload           type
        //   117: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   120: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //   125: dup            
        //   126: ldc             "getSupertypes(...)"
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   131: checkcast       Ljava/lang/Iterable;
        //   134: astore          5
        //   136: astore          16
        //   138: iconst_0       
        //   139: istore          $i$f$map
        //   141: aload           $this$map$iv
        //   143: astore          7
        //   145: new             Ljava/util/ArrayList;
        //   148: dup            
        //   149: aload           $this$map$iv
        //   151: bipush          10
        //   153: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   156: invokespecial   java/util/ArrayList.<init>:(I)V
        //   159: checkcast       Ljava/util/Collection;
        //   162: astore          destination$iv$iv
        //   164: iconst_0       
        //   165: istore          $i$f$mapTo
        //   167: aload           $this$mapTo$iv$iv
        //   169: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   174: astore          10
        //   176: aload           10
        //   178: invokeinterface java/util/Iterator.hasNext:()Z
        //   183: ifeq            257
        //   186: aload           10
        //   188: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   193: astore          item$iv$iv
        //   195: aload           destination$iv$iv
        //   197: aload           item$iv$iv
        //   199: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   202: astore          12
        //   204: astore          17
        //   206: iconst_0       
        //   207: istore          $i$a$-map-TypeIntersector$intersectTypes$2
        //   209: aload           it
        //   211: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   214: aload           it
        //   216: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   219: astore          it
        //   221: iconst_0       
        //   222: istore          $i$a$-let-TypeIntersector$intersectTypes$2$1
        //   224: aload           type
        //   226: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   229: ifeq            241
        //   232: aload           it
        //   234: iconst_1       
        //   235: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   238: goto            243
        //   241: aload           it
        //   243: nop            
        //   244: nop            
        //   245: aload           17
        //   247: swap           
        //   248: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   253: pop            
        //   254: goto            176
        //   257: aload           destination$iv$iv
        //   259: checkcast       Ljava/util/List;
        //   262: nop            
        //   263: aload           16
        //   265: swap           
        //   266: checkcast       Ljava/util/Collection;
        //   269: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
        //   272: goto            281
        //   275: aload_2         /* inputTypes */
        //   276: aload           type
        //   278: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   281: pop            
        //   282: goto            83
        //   285: aload_2         /* inputTypes */
        //   286: checkcast       Ljava/lang/Iterable;
        //   289: astore          4
        //   291: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability.START:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability;
        //   294: astore          initial$iv
        //   296: iconst_0       
        //   297: istore          $i$f$fold
        //   299: aload           initial$iv
        //   301: astore          accumulator$iv
        //   303: aload           $this$fold$iv
        //   305: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   310: astore          8
        //   312: aload           8
        //   314: invokeinterface java/util/Iterator.hasNext:()Z
        //   319: ifeq            357
        //   322: aload           8
        //   324: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   329: astore          element$iv
        //   331: aload           accumulator$iv
        //   333: aload           element$iv
        //   335: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   338: astore          10
        //   340: astore          p0
        //   342: iconst_0       
        //   343: istore          $i$a$-fold-TypeIntersector$intersectTypes$resultNullability$1
        //   345: aload           p0
        //   347: aload           p1
        //   349: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability.combine:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability;
        //   352: astore          accumulator$iv
        //   354: goto            312
        //   357: aload           accumulator$iv
        //   359: astore_3        /* resultNullability */
        //   360: aload_2         /* inputTypes */
        //   361: checkcast       Ljava/lang/Iterable;
        //   364: astore          5
        //   366: new             Ljava/util/LinkedHashSet;
        //   369: dup            
        //   370: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   373: checkcast       Ljava/util/Collection;
        //   376: astore          destination$iv
        //   378: iconst_0       
        //   379: istore          $i$f$mapTo
        //   381: aload           $this$mapTo$iv
        //   383: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   388: astore          8
        //   390: aload           8
        //   392: invokeinterface java/util/Iterator.hasNext:()Z
        //   397: ifeq            477
        //   400: aload           8
        //   402: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   407: astore          item$iv
        //   409: aload           destination$iv
        //   411: aload           item$iv
        //   413: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   416: astore          10
        //   418: astore          16
        //   420: iconst_0       
        //   421: istore          $i$a$-mapTo-TypeIntersector$intersectTypes$correctNullability$1
        //   423: aload_3         /* resultNullability */
        //   424: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability.NOT_NULL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability;
        //   427: if_acmpne       463
        //   430: aload           it
        //   432: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   435: ifeq            452
        //   438: aload           it
        //   440: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   443: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.withNotNullProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   446: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   449: goto            454
        //   452: aload           it
        //   454: iconst_0       
        //   455: iconst_1       
        //   456: aconst_null    
        //   457: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   460: goto            465
        //   463: aload           it
        //   465: aload           16
        //   467: swap           
        //   468: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   473: pop            
        //   474: goto            390
        //   477: aload           destination$iv
        //   479: checkcast       Ljava/util/LinkedHashSet;
        //   482: astore          correctNullability
        //   484: aload_1         /* types */
        //   485: checkcast       Ljava/lang/Iterable;
        //   488: astore          $this$map$iv
        //   490: iconst_0       
        //   491: istore          $i$f$map
        //   493: aload           $this$map$iv
        //   495: astore          8
        //   497: new             Ljava/util/ArrayList;
        //   500: dup            
        //   501: aload           $this$map$iv
        //   503: bipush          10
        //   505: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   508: invokespecial   java/util/ArrayList.<init>:(I)V
        //   511: checkcast       Ljava/util/Collection;
        //   514: astore          destination$iv$iv
        //   516: iconst_0       
        //   517: istore          $i$f$mapTo
        //   519: aload           $this$mapTo$iv$iv
        //   521: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   526: astore          11
        //   528: aload           11
        //   530: invokeinterface java/util/Iterator.hasNext:()Z
        //   535: ifeq            578
        //   538: aload           11
        //   540: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   545: astore          item$iv$iv
        //   547: aload           destination$iv$iv
        //   549: aload           item$iv$iv
        //   551: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   554: astore          13
        //   556: astore          16
        //   558: iconst_0       
        //   559: istore          $i$a$-map-TypeIntersector$intersectTypes$resultAttributes$1
        //   561: aload           it
        //   563: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getAttributes:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   566: aload           16
        //   568: swap           
        //   569: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   574: pop            
        //   575: goto            528
        //   578: aload           destination$iv$iv
        //   580: checkcast       Ljava/util/List;
        //   583: nop            
        //   584: checkcast       Ljava/lang/Iterable;
        //   587: astore          6
        //   589: nop            
        //   590: iconst_0       
        //   591: istore          $i$f$reduce
        //   593: aload           $this$reduce$iv
        //   595: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   600: astore          iterator$iv
        //   602: aload           iterator$iv
        //   604: invokeinterface java/util/Iterator.hasNext:()Z
        //   609: ifne            622
        //   612: new             Ljava/lang/UnsupportedOperationException;
        //   615: dup            
        //   616: ldc             "Empty collection can't be reduced."
        //   618: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
        //   621: athrow         
        //   622: aload           iterator$iv
        //   624: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   629: astore          accumulator$iv
        //   631: aload           iterator$iv
        //   633: invokeinterface java/util/Iterator.hasNext:()Z
        //   638: ifeq            675
        //   641: aload           accumulator$iv
        //   643: aload           iterator$iv
        //   645: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   650: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   653: astore          10
        //   655: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   658: astore          x
        //   660: iconst_0       
        //   661: istore          $i$a$-reduce-TypeIntersector$intersectTypes$resultAttributes$2
        //   663: aload           x
        //   665: aload           y
        //   667: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.intersect:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   670: astore          accumulator$iv
        //   672: goto            631
        //   675: aload           accumulator$iv
        //   677: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   680: astore          resultAttributes
        //   682: aload_0         /* this */
        //   683: aload           correctNullability
        //   685: checkcast       Ljava/util/Set;
        //   688: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypesWithoutIntersectionType:(Ljava/util/Set;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   691: aload           resultAttributes
        //   693: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.replaceAttributes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   696: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    StackMapTable: 00 18 14 40 01 2E FD 00 0E 07 00 4E 07 00 55 FF 00 5C 00 11 07 00 02 07 00 2D 07 00 4E 07 00 55 07 00 5F 00 00 00 07 00 7D 00 07 00 55 00 00 00 00 00 07 00 4E 00 00 FF 00 40 00 12 07 00 02 07 00 2D 07 00 4E 07 00 55 07 00 5F 00 00 00 07 00 7D 00 07 00 55 00 00 00 07 00 5F 00 07 00 4E 07 00 7D 00 00 FF 00 01 00 12 07 00 02 07 00 2D 07 00 4E 07 00 55 07 00 5F 00 00 00 07 00 7D 00 07 00 55 00 00 00 00 00 07 00 4E 07 00 7D 00 01 07 00 5F FF 00 0D 00 11 07 00 02 07 00 2D 07 00 4E 07 00 55 00 00 00 00 07 00 7D 00 00 00 00 00 00 00 07 00 4E 00 00 FF 00 11 00 05 07 00 02 07 00 2D 07 00 4E 07 00 55 07 00 5F 00 00 FF 00 05 00 04 07 00 02 07 00 2D 07 00 4E 07 00 55 00 01 01 FA 00 03 FF 00 1A 00 09 07 00 02 07 00 2D 07 00 4E 00 00 00 00 07 00 13 07 00 55 00 00 FA 00 2C FF 00 20 00 09 07 00 02 07 00 2D 00 07 00 13 00 00 07 00 7D 00 07 00 55 00 00 FF 00 3D 00 11 07 00 02 07 00 2D 00 07 00 13 00 00 07 00 7D 00 07 00 55 00 07 00 5F 00 00 00 00 00 07 00 7D 00 00 FF 00 01 00 11 07 00 02 07 00 2D 00 07 00 13 00 00 07 00 7D 00 07 00 55 00 00 00 00 00 00 00 07 00 7D 00 01 07 00 5F FF 00 08 00 11 07 00 02 07 00 2D 00 07 00 13 00 00 07 00 7D 00 07 00 55 00 07 00 5F 00 00 00 00 00 07 00 7D 00 00 FF 00 01 00 11 07 00 02 07 00 2D 00 07 00 13 00 00 07 00 7D 00 07 00 55 00 00 00 00 00 00 00 07 00 7D 00 01 07 00 5F FF 00 0B 00 07 07 00 02 07 00 2D 00 00 00 00 07 00 7D 00 00 FF 00 32 00 0C 07 00 02 00 00 00 07 00 A5 00 00 00 00 07 00 7D 00 07 00 55 00 00 F9 00 31 FF 00 2B 00 09 07 00 02 00 00 00 07 00 A5 00 00 00 07 00 55 00 00 FC 00 08 07 00 04 FF 00 2B 00 0A 07 00 02 00 00 00 07 00 A5 00 00 00 00 07 00 04 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final SimpleType intersectTypesWithoutIntersectionType(final Set<? extends SimpleType> inputTypes) {
        if (inputTypes.size() != 0) {
            return CollectionsKt___CollectionsKt.single((Iterable<? extends SimpleType>)inputTypes);
        }
        final Function0 errorMessage = new TypeIntersector$$Lambda$0(inputTypes);
        final Collection filteredEqualTypes = this.filterTypes(inputTypes, (Function2<? super SimpleType, ? super SimpleType, Boolean>)new TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes.TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes$1((Object)this));
        final boolean b = !filteredEqualTypes.isEmpty();
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError(errorMessage.invoke());
        }
        final SimpleType intersectionType = IntegerLiteralTypeConstructor.Companion.findIntersectionType(filteredEqualTypes);
        if (intersectionType != null) {
            final SimpleType it = intersectionType;
            final int n = 0;
            return it;
        }
        final Collection filteredSuperAndEqualTypes = this.filterTypes(filteredEqualTypes, (Function2<? super SimpleType, ? super SimpleType, Boolean>)new TypeIntersector$intersectTypesWithoutIntersectionType$filteredSuperAndEqualTypes.TypeIntersector$intersectTypesWithoutIntersectionType$filteredSuperAndEqualTypes$1((Object)NewKotlinTypeChecker.Companion.getDefault()));
        final boolean b2 = !filteredSuperAndEqualTypes.isEmpty();
        if (_Assertions.ENABLED && !b2) {
            throw new AssertionError(errorMessage.invoke());
        }
        if (filteredSuperAndEqualTypes.size() < 2) {
            return CollectionsKt___CollectionsKt.single((Iterable<? extends SimpleType>)filteredSuperAndEqualTypes);
        }
        return new IntersectionTypeConstructor(inputTypes).createType();
    }
    
    private final Collection<SimpleType> filterTypes(final Collection<? extends SimpleType> inputTypes, final Function2<? super SimpleType, ? super SimpleType, Boolean> predicate) {
        final ArrayList filteredTypes = new ArrayList((Collection<? extends E>)inputTypes);
        final Iterator iterator2 = filteredTypes.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        final Iterator iterator = iterator2;
        while (iterator.hasNext()) {
            final SimpleType upper = iterator.next();
            final Iterable $this$any$iv = filteredTypes;
            final int $i$f$any = 0;
            boolean b = false;
            Label_0165: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final SimpleType lower = (SimpleType)element$iv;
                        final int n = 0;
                        boolean b2 = false;
                        Label_0157: {
                            if (lower != upper) {
                                Intrinsics.checkNotNull(lower);
                                final SimpleType simpleType = lower;
                                Intrinsics.checkNotNull(upper);
                                if (predicate.invoke(simpleType, upper)) {
                                    b2 = true;
                                    break Label_0157;
                                }
                            }
                            b2 = false;
                        }
                        if (b2) {
                            b = true;
                            break Label_0165;
                        }
                    }
                    b = false;
                }
            }
            final boolean shouldFilter = b;
            if (shouldFilter) {
                iterator.remove();
            }
        }
        return filteredTypes;
    }
    
    private final boolean isStrictSupertype(final KotlinType subtype, final KotlinType supertype) {
        final NewKotlinTypeCheckerImpl $this$isStrictSupertype_u24lambda_u249 = NewKotlinTypeChecker.Companion.getDefault();
        final int n = 0;
        return $this$isStrictSupertype_u24lambda_u249.isSubtypeOf(subtype, supertype) && !$this$isStrictSupertype_u24lambda_u249.isSubtypeOf(supertype, subtype);
    }
    
    private static final String intersectTypesWithoutIntersectionType$lambda$6(final Set $inputTypes) {
        Intrinsics.checkNotNullParameter($inputTypes, "$inputTypes");
        return "This collections cannot be empty! input types: " + CollectionsKt___CollectionsKt.joinToString$default($inputTypes, null, null, null, 0, null, null, 63, null);
    }
    
    static {
        INSTANCE = new TypeIntersector();
    }
    
    private enum ResultNullability
    {
        START, 
        ACCEPT_NULL, 
        UNKNOWN, 
        NOT_NULL;
        
        private static final /* synthetic */ ResultNullability[] $VALUES;
        
        @NotNull
        public abstract ResultNullability combine(@NotNull final UnwrappedType p0);
        
        @NotNull
        protected final ResultNullability getResultNullability(@NotNull final UnwrappedType $this$resultNullability) {
            Intrinsics.checkNotNullParameter($this$resultNullability, "<this>");
            return $this$resultNullability.isMarkedNullable() ? ResultNullability.ACCEPT_NULL : (($this$resultNullability instanceof DefinitelyNotNullType && ((DefinitelyNotNullType)$this$resultNullability).getOriginal() instanceof StubTypeForBuilderInference) ? ResultNullability.NOT_NULL : (($this$resultNullability instanceof StubTypeForBuilderInference) ? ResultNullability.UNKNOWN : (NullabilityChecker.INSTANCE.isSubtypeOfAny($this$resultNullability) ? ResultNullability.NOT_NULL : ResultNullability.UNKNOWN)));
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ResultNullability.$VALUES);
        }
        
        static final class START extends ResultNullability
        {
            START(final String $enum$name, final int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }
            
            @NotNull
            @Override
            public ResultNullability combine(@NotNull final UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return this.getResultNullability(nextType);
            }
        }
        
        static final class ACCEPT_NULL extends ResultNullability
        {
            ACCEPT_NULL(final String $enum$name, final int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }
            
            @NotNull
            @Override
            public ResultNullability combine(@NotNull final UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return this.getResultNullability(nextType);
            }
        }
        
        static final class UNKNOWN extends ResultNullability
        {
            UNKNOWN(final String $enum$name, final int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }
            
            @NotNull
            @Override
            public ResultNullability combine(@NotNull final UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                final ResultNullability it = this.getResultNullability(nextType);
                final int n = 0;
                return (it == ResultNullability.ACCEPT_NULL) ? this : it;
            }
        }
        
        static final class NOT_NULL extends ResultNullability
        {
            NOT_NULL(final String $enum$name, final int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }
            
            @NotNull
            @Override
            public NOT_NULL combine(@NotNull final UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return this;
            }
        }
    }
}
