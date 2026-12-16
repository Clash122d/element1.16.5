// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nIntersectionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/IntersectionTypeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n1557#2:184\n1628#2,3:185\n1557#2:188\n1628#2,3:189\n1557#2:192\n1628#2,3:193\n*S KotlinDebug\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/IntersectionTypeKt\n*L\n26#1:184\n26#1:185,3\n38#1:188\n38#1:189,3\n58#1:192\n58#1:193,3\n*E\n" })
public final class IntersectionTypeKt
{
    @NotNull
    public static final UnwrappedType intersectTypes(@NotNull final List<? extends UnwrappedType> types) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "types"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* types */
        //     7: invokeinterface java/util/List.size:()I
        //    12: tableswitch {
        //                0: 36
        //                1: 49
        //          default: 57
        //        }
        //    36: new             Ljava/lang/IllegalStateException;
        //    39: dup            
        //    40: ldc             "Expected some types"
        //    42: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    45: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    48: athrow         
        //    49: aload_0         /* types */
        //    50: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //    53: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    56: areturn        
        //    57: iconst_0       
        //    58: istore_1        /* hasFlexibleTypes */
        //    59: iconst_0       
        //    60: istore_2        /* hasErrorType */
        //    61: aload_0         /* types */
        //    62: checkcast       Ljava/lang/Iterable;
        //    65: astore          $this$map$iv
        //    67: iconst_0       
        //    68: istore          $i$f$map
        //    70: aload           $this$map$iv
        //    72: astore          6
        //    74: new             Ljava/util/ArrayList;
        //    77: dup            
        //    78: aload           $this$map$iv
        //    80: bipush          10
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    85: invokespecial   java/util/ArrayList.<init>:(I)V
        //    88: checkcast       Ljava/util/Collection;
        //    91: astore          destination$iv$iv
        //    93: iconst_0       
        //    94: istore          $i$f$mapTo
        //    96: aload           $this$mapTo$iv$iv
        //    98: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   103: astore          9
        //   105: aload           9
        //   107: invokeinterface java/util/Iterator.hasNext:()Z
        //   112: ifeq            235
        //   115: aload           9
        //   117: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   122: astore          item$iv$iv
        //   124: aload           destination$iv$iv
        //   126: aload           item$iv$iv
        //   128: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   131: astore          11
        //   133: astore          14
        //   135: iconst_0       
        //   136: istore          $i$a$-map-IntersectionTypeKt$intersectTypes$lowerBounds$1
        //   138: iload_2         /* hasErrorType */
        //   139: ifne            153
        //   142: aload           it
        //   144: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   147: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isError:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   150: ifeq            157
        //   153: iconst_1       
        //   154: goto            158
        //   157: iconst_0       
        //   158: istore_2        /* hasErrorType */
        //   159: aload           it
        //   161: astore          13
        //   163: aload           13
        //   165: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   168: ifeq            179
        //   171: aload           it
        //   173: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   176: goto            222
        //   179: aload           13
        //   181: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //   184: ifeq            214
        //   187: aload           it
        //   189: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   192: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DynamicTypesKt.isDynamic:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   195: ifeq            201
        //   198: aload           it
        //   200: areturn        
        //   201: iconst_1       
        //   202: istore_1        /* hasFlexibleTypes */
        //   203: aload           it
        //   205: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //   208: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType.getLowerBound:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   211: goto            222
        //   214: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
        //   217: dup            
        //   218: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
        //   221: athrow         
        //   222: nop            
        //   223: aload           14
        //   225: swap           
        //   226: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   231: pop            
        //   232: goto            105
        //   235: aload           destination$iv$iv
        //   237: checkcast       Ljava/util/List;
        //   240: nop            
        //   241: astore_3        /* lowerBounds */
        //   242: iload_2         /* hasErrorType */
        //   243: ifeq            272
        //   246: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;
        //   249: iconst_1       
        //   250: anewarray       Ljava/lang/String;
        //   253: astore          4
        //   255: aload           4
        //   257: iconst_0       
        //   258: aload_0         /* types */
        //   259: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   262: aastore        
        //   263: aload           4
        //   265: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.createErrorType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;[Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorType;
        //   268: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   271: areturn        
        //   272: iload_1         /* hasFlexibleTypes */
        //   273: ifne            287
        //   276: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   279: aload_3         /* lowerBounds */
        //   280: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   283: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   286: areturn        
        //   287: aload_0         /* types */
        //   288: checkcast       Ljava/lang/Iterable;
        //   291: astore          $this$map$iv
        //   293: iconst_0       
        //   294: istore          $i$f$map
        //   296: aload           $this$map$iv
        //   298: astore          7
        //   300: new             Ljava/util/ArrayList;
        //   303: dup            
        //   304: aload           $this$map$iv
        //   306: bipush          10
        //   308: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   311: invokespecial   java/util/ArrayList.<init>:(I)V
        //   314: checkcast       Ljava/util/Collection;
        //   317: astore          destination$iv$iv
        //   319: iconst_0       
        //   320: istore          $i$f$mapTo
        //   322: aload           $this$mapTo$iv$iv
        //   324: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   329: astore          10
        //   331: aload           10
        //   333: invokeinterface java/util/Iterator.hasNext:()Z
        //   338: ifeq            384
        //   341: aload           10
        //   343: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   348: astore          item$iv$iv
        //   350: aload           destination$iv$iv
        //   352: aload           item$iv$iv
        //   354: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   357: astore          12
        //   359: astore          14
        //   361: iconst_0       
        //   362: istore          $i$a$-map-IntersectionTypeKt$intersectTypes$upperBounds$1
        //   364: aload           it
        //   366: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   369: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   372: aload           14
        //   374: swap           
        //   375: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   380: pop            
        //   381: goto            331
        //   384: aload           destination$iv$iv
        //   386: checkcast       Ljava/util/List;
        //   389: nop            
        //   390: astore          upperBounds
        //   392: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   395: aload_3         /* lowerBounds */
        //   396: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   399: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   402: aload           upperBounds
        //   404: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   407: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   410: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    StackMapTable: 00 10 FA 00 24 FC 00 0C 07 00 1B 07 FF 00 2F 00 0A 07 00 1B 01 01 00 00 00 00 07 00 40 00 07 00 46 00 00 FF 00 2F 00 0F 07 00 1B 01 00 00 00 00 00 07 00 40 00 07 00 46 00 07 00 33 00 00 07 00 40 00 00 03 40 01 FF 00 14 00 0F 07 00 1B 00 01 00 00 00 00 07 00 40 00 07 00 46 00 07 00 33 00 07 00 33 07 00 40 00 00 FF 00 15 00 0F 07 00 1B 00 01 00 00 00 00 07 00 40 00 07 00 46 00 07 00 33 00 00 07 00 40 00 00 FF 00 0C 00 00 00 00 FF 00 07 00 0F 07 00 1B 01 01 00 00 00 00 07 00 40 00 07 00 46 00 00 00 00 07 00 40 00 01 07 00 58 FF 00 0C 00 08 07 00 1B 01 01 00 00 00 00 07 00 40 00 00 FF 00 24 00 04 07 00 1B 01 00 07 00 1B 00 00 FF 00 0E 00 04 07 00 1B 00 00 07 00 1B 00 00 FF 00 2B 00 0B 00 00 00 07 00 1B 00 00 00 00 07 00 40 00 07 00 46 00 00 F9 00 34
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
