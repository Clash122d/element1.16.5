// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import java.util.Collection;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nIntersectionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/IntersectionTypeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n1557#2:184\n1628#2,3:185\n1557#2:188\n1628#2,3:189\n1557#2:192\n1628#2,3:193\n*S KotlinDebug\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/IntersectionTypeKt\n*L\n26#1:184\n26#1:185,3\n38#1:188\n38#1:189,3\n58#1:192\n58#1:193,3\n*E\n" })
public final class IntersectionTypeKt
{
    @NotNull
    public static final UnwrappedType intersectTypes(@NotNull final Collection<? extends UnwrappedType> types) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "types"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* types */
        //     7: invokeinterface java/util/Collection.size:()I
        //    12: tableswitch {
        //                0: 36
        //                1: 49
        //          default: 60
        //        }
        //    36: new             Ljava/lang/IllegalStateException;
        //    39: dup            
        //    40: ldc             "Expected some types"
        //    42: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    45: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    48: athrow         
        //    49: aload_0         /* types */
        //    50: checkcast       Ljava/lang/Iterable;
        //    53: invokestatic    kotlin/collections/CollectionsKt.single:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //    56: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    59: areturn        
        //    60: iconst_0       
        //    61: istore_1        /* hasFlexibleTypes */
        //    62: iconst_0       
        //    63: istore_2        /* hasErrorType */
        //    64: aload_0         /* types */
        //    65: checkcast       Ljava/lang/Iterable;
        //    68: astore          $this$map$iv
        //    70: iconst_0       
        //    71: istore          $i$f$map
        //    73: aload           $this$map$iv
        //    75: astore          6
        //    77: new             Ljava/util/ArrayList;
        //    80: dup            
        //    81: aload           $this$map$iv
        //    83: bipush          10
        //    85: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    88: invokespecial   java/util/ArrayList.<init>:(I)V
        //    91: checkcast       Ljava/util/Collection;
        //    94: astore          destination$iv$iv
        //    96: iconst_0       
        //    97: istore          $i$f$mapTo
        //    99: aload           $this$mapTo$iv$iv
        //   101: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   106: astore          9
        //   108: aload           9
        //   110: invokeinterface java/util/Iterator.hasNext:()Z
        //   115: ifeq            238
        //   118: aload           9
        //   120: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   125: astore          item$iv$iv
        //   127: aload           destination$iv$iv
        //   129: aload           item$iv$iv
        //   131: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   134: astore          11
        //   136: astore          14
        //   138: iconst_0       
        //   139: istore          $i$a$-map-IntersectionTypeKt$intersectTypes$lowerBounds$1
        //   141: iload_2         /* hasErrorType */
        //   142: ifne            156
        //   145: aload           it
        //   147: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   150: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isError:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   153: ifeq            160
        //   156: iconst_1       
        //   157: goto            161
        //   160: iconst_0       
        //   161: istore_2        /* hasErrorType */
        //   162: aload           it
        //   164: astore          13
        //   166: aload           13
        //   168: instanceof      Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   171: ifeq            182
        //   174: aload           it
        //   176: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   179: goto            225
        //   182: aload           13
        //   184: instanceof      Lkotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //   187: ifeq            217
        //   190: aload           it
        //   192: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   195: invokestatic    kotlin/reflect/jvm/internal/impl/types/DynamicTypesKt.isDynamic:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   198: ifeq            204
        //   201: aload           it
        //   203: areturn        
        //   204: iconst_1       
        //   205: istore_1        /* hasFlexibleTypes */
        //   206: aload           it
        //   208: checkcast       Lkotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //   211: invokevirtual   kotlin/reflect/jvm/internal/impl/types/FlexibleType.getLowerBound:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   214: goto            225
        //   217: new             Lkotlin/NoWhenBranchMatchedException;
        //   220: dup            
        //   221: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   224: athrow         
        //   225: nop            
        //   226: aload           14
        //   228: swap           
        //   229: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   234: pop            
        //   235: goto            108
        //   238: aload           destination$iv$iv
        //   240: checkcast       Ljava/util/List;
        //   243: nop            
        //   244: astore_3        /* lowerBounds */
        //   245: iload_2         /* hasErrorType */
        //   246: ifeq            275
        //   249: getstatic       kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES:Lkotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;
        //   252: iconst_1       
        //   253: anewarray       Ljava/lang/String;
        //   256: astore          4
        //   258: aload           4
        //   260: iconst_0       
        //   261: aload_0         /* types */
        //   262: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   265: aastore        
        //   266: aload           4
        //   268: invokestatic    kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.createErrorType:(Lkotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;[Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/types/error/ErrorType;
        //   271: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   274: areturn        
        //   275: iload_1         /* hasFlexibleTypes */
        //   276: ifne            290
        //   279: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   282: aload_3         /* lowerBounds */
        //   283: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   286: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   289: areturn        
        //   290: aload_0         /* types */
        //   291: checkcast       Ljava/lang/Iterable;
        //   294: astore          $this$map$iv
        //   296: iconst_0       
        //   297: istore          $i$f$map
        //   299: aload           $this$map$iv
        //   301: astore          7
        //   303: new             Ljava/util/ArrayList;
        //   306: dup            
        //   307: aload           $this$map$iv
        //   309: bipush          10
        //   311: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   314: invokespecial   java/util/ArrayList.<init>:(I)V
        //   317: checkcast       Ljava/util/Collection;
        //   320: astore          destination$iv$iv
        //   322: iconst_0       
        //   323: istore          $i$f$mapTo
        //   325: aload           $this$mapTo$iv$iv
        //   327: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   332: astore          10
        //   334: aload           10
        //   336: invokeinterface java/util/Iterator.hasNext:()Z
        //   341: ifeq            387
        //   344: aload           10
        //   346: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   351: astore          item$iv$iv
        //   353: aload           destination$iv$iv
        //   355: aload           item$iv$iv
        //   357: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   360: astore          12
        //   362: astore          14
        //   364: iconst_0       
        //   365: istore          $i$a$-map-IntersectionTypeKt$intersectTypes$upperBounds$1
        //   367: aload           it
        //   369: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   372: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   375: aload           14
        //   377: swap           
        //   378: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   383: pop            
        //   384: goto            334
        //   387: aload           destination$iv$iv
        //   389: checkcast       Ljava/util/List;
        //   392: nop            
        //   393: astore          upperBounds
        //   395: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   398: aload_3         /* lowerBounds */
        //   399: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   402: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   405: aload           upperBounds
        //   407: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   410: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   413: areturn        
        //    Signature:
        //  (Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;>;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    StackMapTable: 00 10 FA 00 24 FC 00 0C 07 00 1B 0A FF 00 2F 00 0A 07 00 1B 01 01 00 00 00 00 07 00 1B 00 07 00 44 00 00 FF 00 2F 00 0F 07 00 1B 01 00 00 00 00 00 07 00 1B 00 07 00 44 00 07 00 35 00 00 07 00 1B 00 00 03 40 01 FF 00 14 00 0F 07 00 1B 00 01 00 00 00 00 07 00 1B 00 07 00 44 00 07 00 35 00 07 00 35 07 00 1B 00 00 FF 00 15 00 0F 07 00 1B 00 01 00 00 00 00 07 00 1B 00 07 00 44 00 07 00 35 00 00 07 00 1B 00 00 FF 00 0C 00 00 00 00 FF 00 07 00 0F 07 00 1B 01 01 00 00 00 00 07 00 1B 00 07 00 44 00 00 00 00 07 00 1B 00 01 07 00 56 FF 00 0C 00 08 07 00 1B 01 01 00 00 00 00 07 00 1B 00 00 FF 00 24 00 04 07 00 1B 01 00 07 00 6C 00 00 FF 00 0E 00 04 07 00 1B 00 00 07 00 6C 00 00 FF 00 2B 00 0B 00 00 00 07 00 6C 00 00 00 00 07 00 1B 00 07 00 44 00 00 F9 00 34
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
