// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nmappingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 mappingUtil.kt\norg/jetbrains/kotlin/builtins/jvm/MappingUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1557#2:25\n1628#2,3:26\n1557#2:29\n1628#2,3:30\n*S KotlinDebug\n*F\n+ 1 mappingUtil.kt\norg/jetbrains/kotlin/builtins/jvm/MappingUtilKt\n*L\n20#1:25\n20#1:26,3\n21#1:29\n21#1:30,3\n*E\n" })
public final class MappingUtilKt
{
    @NotNull
    public static final TypeConstructorSubstitution createMappedTypeParametersSubstitution(@NotNull final ClassDescriptor from, @NotNull final ClassDescriptor to) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "from"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* to */
        //     7: ldc             "to"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* from */
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //    18: invokeinterface java/util/List.size:()I
        //    23: aload_1         /* to */
        //    24: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //    29: invokeinterface java/util/List.size:()I
        //    34: if_icmpne       41
        //    37: iconst_1       
        //    38: goto            42
        //    41: iconst_0       
        //    42: istore_2       
        //    43: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    46: ifeq            132
        //    49: iload_2        
        //    50: ifne            132
        //    53: iconst_0       
        //    54: istore_3        /* $i$a$-assert-MappingUtilKt$createMappedTypeParametersSubstitution$1 */
        //    55: new             Ljava/lang/StringBuilder;
        //    58: dup            
        //    59: invokespecial   java/lang/StringBuilder.<init>:()V
        //    62: aload_0         /* from */
        //    63: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    66: ldc             " and "
        //    68: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    71: aload_1         /* to */
        //    72: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    75: ldc             " should have same number of type parameters, but "
        //    77: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    80: aload_0         /* from */
        //    81: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //    86: invokeinterface java/util/List.size:()I
        //    91: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    94: ldc             " / "
        //    96: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    99: aload_1         /* to */
        //   100: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   105: invokeinterface java/util/List.size:()I
        //   110: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   113: ldc             " found"
        //   115: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   118: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   121: nop            
        //   122: astore_3        /* $i$a$-assert-MappingUtilKt$createMappedTypeParametersSubstitution$1 */
        //   123: new             Ljava/lang/AssertionError;
        //   126: dup            
        //   127: aload_3        
        //   128: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   131: athrow         
        //   132: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;
        //   135: aload_0         /* from */
        //   136: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   141: dup            
        //   142: ldc             "getDeclaredTypeParameters(...)"
        //   144: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   147: checkcast       Ljava/lang/Iterable;
        //   150: astore_2       
        //   151: astore          11
        //   153: iconst_0       
        //   154: istore_3        /* $i$f$map */
        //   155: aload_2         /* $this$map$iv */
        //   156: astore          4
        //   158: new             Ljava/util/ArrayList;
        //   161: dup            
        //   162: aload_2         /* $this$map$iv */
        //   163: bipush          10
        //   165: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   168: invokespecial   java/util/ArrayList.<init>:(I)V
        //   171: checkcast       Ljava/util/Collection;
        //   174: astore          destination$iv$iv
        //   176: iconst_0       
        //   177: istore          $i$f$mapTo
        //   179: aload           $this$mapTo$iv$iv
        //   181: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   186: astore          7
        //   188: aload           7
        //   190: invokeinterface java/util/Iterator.hasNext:()Z
        //   195: ifeq            240
        //   198: aload           7
        //   200: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   205: astore          item$iv$iv
        //   207: aload           destination$iv$iv
        //   209: aload           item$iv$iv
        //   211: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   214: astore          9
        //   216: astore          12
        //   218: iconst_0       
        //   219: istore          $i$a$-map-MappingUtilKt$createMappedTypeParametersSubstitution$2
        //   221: aload           p0
        //   223: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   228: aload           12
        //   230: swap           
        //   231: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   236: pop            
        //   237: goto            188
        //   240: aload           destination$iv$iv
        //   242: checkcast       Ljava/util/List;
        //   245: nop            
        //   246: aload           11
        //   248: swap           
        //   249: checkcast       Ljava/lang/Iterable;
        //   252: aload_1         /* to */
        //   253: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   258: dup            
        //   259: ldc             "getDeclaredTypeParameters(...)"
        //   261: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   264: checkcast       Ljava/lang/Iterable;
        //   267: astore_2       
        //   268: astore          12
        //   270: astore          11
        //   272: iconst_0       
        //   273: istore_3        /* $i$f$map */
        //   274: aload_2         /* $this$map$iv */
        //   275: astore          4
        //   277: new             Ljava/util/ArrayList;
        //   280: dup            
        //   281: aload_2         /* $this$map$iv */
        //   282: bipush          10
        //   284: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   287: invokespecial   java/util/ArrayList.<init>:(I)V
        //   290: checkcast       Ljava/util/Collection;
        //   293: astore          destination$iv$iv
        //   295: iconst_0       
        //   296: istore          $i$f$mapTo
        //   298: aload           $this$mapTo$iv$iv
        //   300: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   305: astore          7
        //   307: aload           7
        //   309: invokeinterface java/util/Iterator.hasNext:()Z
        //   314: ifeq            371
        //   317: aload           7
        //   319: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   324: astore          item$iv$iv
        //   326: aload           destination$iv$iv
        //   328: aload           item$iv$iv
        //   330: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   333: astore          9
        //   335: astore          13
        //   337: iconst_0       
        //   338: istore          $i$a$-map-MappingUtilKt$createMappedTypeParametersSubstitution$3
        //   340: aload           it
        //   342: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   347: dup            
        //   348: ldc             "getDefaultType(...)"
        //   350: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   353: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   356: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   359: aload           13
        //   361: swap           
        //   362: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   367: pop            
        //   368: goto            307
        //   371: aload           destination$iv$iv
        //   373: checkcast       Ljava/util/List;
        //   376: nop            
        //   377: astore          13
        //   379: aload           11
        //   381: aload           12
        //   383: aload           13
        //   385: checkcast       Ljava/lang/Iterable;
        //   388: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   391: checkcast       Ljava/lang/Iterable;
        //   394: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   397: iconst_0       
        //   398: iconst_2       
        //   399: aconst_null    
        //   400: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion.createByConstructorsMap$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;Ljava/util/Map;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
        //   403: areturn        
        //    StackMapTable: 00 07 29 40 01 FB 00 59 FF 00 37 00 0C 00 07 00 1C 00 00 00 07 00 64 00 07 00 6A 00 00 00 07 00 0A 00 00 FF 00 33 00 0C 00 07 00 1C 00 00 00 07 00 64 00 00 00 00 00 07 00 0A 00 00 FF 00 42 00 0D 00 00 00 00 00 07 00 64 00 07 00 6A 00 00 00 07 00 0A 07 00 57 00 00 FF 00 3F 00 0D 00 00 00 00 00 07 00 64 00 00 00 00 00 07 00 0A 07 00 57 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
