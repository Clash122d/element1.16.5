// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;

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
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$starProjectionType */
        //     7: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    12: dup            
        //    13: ldc             "getContainingDeclaration(...)"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: astore_1        /* descriptor */
        //    19: aload_1         /* descriptor */
        //    20: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //    23: ifeq            174
        //    26: aload_1         /* descriptor */
        //    27: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //    30: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    35: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    40: dup            
        //    41: ldc             "getParameters(...)"
        //    43: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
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
        //    62: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //    92: ifeq            143
        //    95: aload           7
        //    97: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   102: astore          item$iv$iv
        //   104: aload           destination$iv$iv
        //   106: aload           item$iv$iv
        //   108: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   111: astore          9
        //   113: astore          11
        //   115: iconst_0       
        //   116: istore          $i$a$-map-StarProjectionImplKt$starProjectionType$1
        //   118: aload           it
        //   120: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   125: dup            
        //   126: ldc             "getTypeConstructor(...)"
        //   128: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   131: aload           11
        //   133: swap           
        //   134: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   139: pop            
        //   140: goto            85
        //   143: aload           destination$iv$iv
        //   145: checkcast       Ljava/util/List;
        //   148: nop            
        //   149: aload_0         /* $this$starProjectionType */
        //   150: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   155: dup            
        //   156: ldc             "getUpperBounds(...)"
        //   158: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   161: aload_0         /* $this$starProjectionType */
        //   162: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   165: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   168: invokestatic    kotlin/reflect/jvm/internal/impl/types/StarProjectionImplKt.buildStarProjectionTypeByTypeParameters:(Ljava/util/List;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   171: goto            334
        //   174: aload_1         /* descriptor */
        //   175: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   178: ifeq            324
        //   181: aload_1         /* descriptor */
        //   182: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   185: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getTypeParameters:()Ljava/util/List;
        //   190: dup            
        //   191: ldc             "getTypeParameters(...)"
        //   193: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   196: checkcast       Ljava/lang/Iterable;
        //   199: astore_2        /* $this$map$iv */
        //   200: iconst_0       
        //   201: istore_3        /* $i$f$map */
        //   202: aload_2         /* $this$map$iv */
        //   203: astore          4
        //   205: new             Ljava/util/ArrayList;
        //   208: dup            
        //   209: aload_2         /* $this$map$iv */
        //   210: bipush          10
        //   212: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   215: invokespecial   java/util/ArrayList.<init>:(I)V
        //   218: checkcast       Ljava/util/Collection;
        //   221: astore          destination$iv$iv
        //   223: iconst_0       
        //   224: istore          $i$f$mapTo
        //   226: aload           $this$mapTo$iv$iv
        //   228: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   233: astore          7
        //   235: aload           7
        //   237: invokeinterface java/util/Iterator.hasNext:()Z
        //   242: ifeq            293
        //   245: aload           7
        //   247: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   252: astore          item$iv$iv
        //   254: aload           destination$iv$iv
        //   256: aload           item$iv$iv
        //   258: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   261: astore          9
        //   263: astore          11
        //   265: iconst_0       
        //   266: istore          $i$a$-map-StarProjectionImplKt$starProjectionType$2
        //   268: aload           it
        //   270: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   275: dup            
        //   276: ldc             "getTypeConstructor(...)"
        //   278: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   281: aload           11
        //   283: swap           
        //   284: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   289: pop            
        //   290: goto            235
        //   293: aload           destination$iv$iv
        //   295: checkcast       Ljava/util/List;
        //   298: nop            
        //   299: aload_0         /* $this$starProjectionType */
        //   300: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   305: dup            
        //   306: ldc             "getUpperBounds(...)"
        //   308: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   311: aload_0         /* $this$starProjectionType */
        //   312: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   315: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   318: invokestatic    kotlin/reflect/jvm/internal/impl/types/StarProjectionImplKt.buildStarProjectionTypeByTypeParameters:(Ljava/util/List;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   321: goto            334
        //   324: new             Ljava/lang/IllegalArgumentException;
        //   327: dup            
        //   328: ldc             "Unsupported descriptor type to build star projection type based on type parameters of it"
        //   330: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   333: athrow         
        //   334: areturn        
        //    StackMapTable: 00 07 FF 00 55 00 08 07 00 48 00 00 00 00 07 00 69 00 07 00 6F 00 00 F9 00 39 FF 00 1E 00 02 07 00 48 07 00 87 00 00 FF 00 3C 00 08 07 00 48 00 00 00 00 07 00 69 00 07 00 6F 00 00 F9 00 39 FF 00 1E 00 00 00 00 49 07 00 21
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
