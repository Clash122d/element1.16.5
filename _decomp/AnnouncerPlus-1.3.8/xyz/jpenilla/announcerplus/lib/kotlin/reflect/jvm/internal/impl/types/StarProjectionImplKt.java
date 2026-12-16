// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nStarProjectionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarProjectionImpl.kt\norg/jetbrains/kotlin/types/StarProjectionImplKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1557#2:102\n1628#2,3:103\n1557#2:106\n1628#2,3:107\n*S KotlinDebug\n*F\n+ 1 StarProjectionImpl.kt\norg/jetbrains/kotlin/types/StarProjectionImplKt\n*L\n66#1:102\n66#1:103,3\n73#1:106\n73#1:107,3\n*E\n" })
public final class StarProjectionImplKt
{
    private static final KotlinType buildStarProjectionTypeByTypeParameters(final List<? extends TypeConstructor> typeParameters, final List<? extends KotlinType> upperBounds, final KotlinBuiltIns builtIns) {
        KotlinType substitute;
        if ((substitute = TypeSubstitutor.create((TypeSubstitution)new StarProjectionImplKt$buildStarProjectionTypeByTypeParameters.StarProjectionImplKt$buildStarProjectionTypeByTypeParameters$1((List)typeParameters)).substitute(CollectionsKt___CollectionsKt.first(upperBounds), Variance.OUT_VARIANCE)) == null) {
            final SimpleType defaultBound = builtIns.getDefaultBound();
            Intrinsics.checkNotNullExpressionValue(defaultBound, "getDefaultBound(...)");
            substitute = defaultBound;
        }
        return substitute;
    }
    
    @NotNull
    public static final KotlinType starProjectionType(@NotNull final TypeParameterDescriptor $this$starProjectionType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$starProjectionType */
        //     7: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    12: dup            
        //    13: ldc             "getContainingDeclaration(...)"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: astore_1        /* descriptor */
        //    19: aload_1         /* descriptor */
        //    20: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //    23: ifeq            168
        //    26: aload_1         /* descriptor */
        //    27: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //    30: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    35: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    40: dup            
        //    41: ldc             "getParameters(...)"
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    46: checkcast       Ljava/lang/Iterable;
        //    49: astore_2        /* $this$map$iv */
        //    50: iconst_0       
        //    51: istore_3        /* $i$f$map */
        //    52: aload_2         /* $this$map$iv */
        //    53: astore          4
        //    55: new             Ljava/util/ArrayList;
        //    58: dup            
        //    59: aload_2         /* $this$map$iv */
        //    60: bipush          10
        //    62: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    65: invokespecial   java/util/ArrayList.<init>:(I)V
        //    68: checkcast       Ljava/util/Collection;
        //    71: astore          destination$iv$iv
        //    73: iconst_0       
        //    74: istore          $i$f$mapTo
        //    76: aload           $this$mapTo$iv$iv
        //    78: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    83: astore          7
        //    85: aload           7
        //    87: invokeinterface java/util/Iterator.hasNext:()Z
        //    92: ifeq            137
        //    95: aload           7
        //    97: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   102: astore          item$iv$iv
        //   104: aload           destination$iv$iv
        //   106: aload           item$iv$iv
        //   108: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   111: astore          9
        //   113: astore          11
        //   115: iconst_0       
        //   116: istore          $i$a$-map-StarProjectionImplKt$starProjectionType$1
        //   118: aload           it
        //   120: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   125: aload           11
        //   127: swap           
        //   128: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   133: pop            
        //   134: goto            85
        //   137: aload           destination$iv$iv
        //   139: checkcast       Ljava/util/List;
        //   142: nop            
        //   143: aload_0         /* $this$starProjectionType */
        //   144: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   149: dup            
        //   150: ldc             "getUpperBounds(...)"
        //   152: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   155: aload_0         /* $this$starProjectionType */
        //   156: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   159: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImplKt.buildStarProjectionTypeByTypeParameters:(Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   165: goto            322
        //   168: aload_1         /* descriptor */
        //   169: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   172: ifeq            312
        //   175: aload_1         /* descriptor */
        //   176: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   179: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getTypeParameters:()Ljava/util/List;
        //   184: dup            
        //   185: ldc             "getTypeParameters(...)"
        //   187: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   190: checkcast       Ljava/lang/Iterable;
        //   193: astore_2        /* $this$map$iv */
        //   194: iconst_0       
        //   195: istore_3        /* $i$f$map */
        //   196: aload_2         /* $this$map$iv */
        //   197: astore          4
        //   199: new             Ljava/util/ArrayList;
        //   202: dup            
        //   203: aload_2         /* $this$map$iv */
        //   204: bipush          10
        //   206: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   209: invokespecial   java/util/ArrayList.<init>:(I)V
        //   212: checkcast       Ljava/util/Collection;
        //   215: astore          destination$iv$iv
        //   217: iconst_0       
        //   218: istore          $i$f$mapTo
        //   220: aload           $this$mapTo$iv$iv
        //   222: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   227: astore          7
        //   229: aload           7
        //   231: invokeinterface java/util/Iterator.hasNext:()Z
        //   236: ifeq            281
        //   239: aload           7
        //   241: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   246: astore          item$iv$iv
        //   248: aload           destination$iv$iv
        //   250: aload           item$iv$iv
        //   252: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   255: astore          9
        //   257: astore          11
        //   259: iconst_0       
        //   260: istore          $i$a$-map-StarProjectionImplKt$starProjectionType$2
        //   262: aload           it
        //   264: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   269: aload           11
        //   271: swap           
        //   272: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   277: pop            
        //   278: goto            229
        //   281: aload           destination$iv$iv
        //   283: checkcast       Ljava/util/List;
        //   286: nop            
        //   287: aload_0         /* $this$starProjectionType */
        //   288: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   293: dup            
        //   294: ldc             "getUpperBounds(...)"
        //   296: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   299: aload_0         /* $this$starProjectionType */
        //   300: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   303: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   306: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImplKt.buildStarProjectionTypeByTypeParameters:(Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   309: goto            322
        //   312: new             Ljava/lang/IllegalArgumentException;
        //   315: dup            
        //   316: ldc             "Unsupported descriptor type to build star projection type based on type parameters of it"
        //   318: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   321: athrow         
        //   322: areturn        
        //    StackMapTable: 00 07 FF 00 55 00 08 07 00 48 00 00 00 00 07 00 69 00 07 00 6F 00 00 F9 00 33 FF 00 1E 00 02 07 00 48 07 00 85 00 00 FF 00 3C 00 08 07 00 48 00 00 00 00 07 00 69 00 07 00 6F 00 00 F9 00 33 FF 00 1E 00 00 00 00 49 07 00 21
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
