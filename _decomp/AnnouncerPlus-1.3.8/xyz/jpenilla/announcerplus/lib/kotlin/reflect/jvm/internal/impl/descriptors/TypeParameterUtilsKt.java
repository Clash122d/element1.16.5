// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ntypeParameterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeParameterUtils.kt\norg/jetbrains/kotlin/descriptors/TypeParameterUtilsKt\n+ 2 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n15#2,2:101\n1557#3:103\n1628#3,3:104\n*S KotlinDebug\n*F\n+ 1 typeParameterUtils.kt\norg/jetbrains/kotlin/descriptors/TypeParameterUtilsKt\n*L\n37#1:101,2\n42#1:103\n42#1:104,3\n*E\n" })
public final class TypeParameterUtilsKt
{
    @NotNull
    public static final List<TypeParameterDescriptor> computeConstructorTypeParameters(@NotNull final ClassifierDescriptorWithTypeParameters $this$computeConstructorTypeParameters) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$computeConstructorTypeParameters */
        //     7: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getDeclaredTypeParameters:()Ljava/util/List;
        //    12: dup            
        //    13: ldc             "getDeclaredTypeParameters(...)"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: astore_1        /* declaredParameters */
        //    19: aload_0         /* $this$computeConstructorTypeParameters */
        //    20: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.isInner:()Z
        //    25: ifne            42
        //    28: aload_0         /* $this$computeConstructorTypeParameters */
        //    29: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    34: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //    37: ifne            42
        //    40: aload_1         /* declaredParameters */
        //    41: areturn        
        //    42: aload_0         /* $this$computeConstructorTypeParameters */
        //    43: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    46: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getParents:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    49: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$$Lambda$0.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$$Lambda$0;
        //    52: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.takeWhile:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    55: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$$Lambda$1.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$$Lambda$1;
        //    58: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.filter:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    61: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$$Lambda$2.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$$Lambda$2;
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.flatMap:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    67: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.toList:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;)Ljava/util/List;
        //    70: astore_2        /* parametersFromContainingFunctions */
        //    71: aload_0         /* $this$computeConstructorTypeParameters */
        //    72: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    75: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getParents:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    78: astore          $this$firstIsInstanceOrNull$iv
        //    80: iconst_0       
        //    81: istore          $i$f$firstIsInstanceOrNull
        //    83: aload           $this$firstIsInstanceOrNull$iv
        //    85: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    90: astore          7
        //    92: aload           7
        //    94: invokeinterface java/util/Iterator.hasNext:()Z
        //    99: ifeq            124
        //   102: aload           7
        //   104: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   109: astore          element$iv
        //   111: aload           element$iv
        //   113: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   116: ifeq            92
        //   119: aload           element$iv
        //   121: goto            125
        //   124: aconst_null    
        //   125: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   128: dup            
        //   129: ifnull          149
        //   132: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   137: dup            
        //   138: ifnull          149
        //   141: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   146: goto            151
        //   149: pop            
        //   150: aconst_null    
        //   151: dup            
        //   152: ifnonnull       159
        //   155: pop            
        //   156: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   159: astore_3        /* containingClassTypeConstructorParameters */
        //   160: aload_2         /* parametersFromContainingFunctions */
        //   161: invokeinterface java/util/List.isEmpty:()Z
        //   166: ifeq            191
        //   169: aload_3         /* containingClassTypeConstructorParameters */
        //   170: invokeinterface java/util/List.isEmpty:()Z
        //   175: ifeq            191
        //   178: aload_0         /* $this$computeConstructorTypeParameters */
        //   179: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getDeclaredTypeParameters:()Ljava/util/List;
        //   184: dup            
        //   185: ldc             "getDeclaredTypeParameters(...)"
        //   187: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   190: areturn        
        //   191: aload_2         /* parametersFromContainingFunctions */
        //   192: checkcast       Ljava/util/Collection;
        //   195: aload_3         /* containingClassTypeConstructorParameters */
        //   196: checkcast       Ljava/lang/Iterable;
        //   199: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   202: checkcast       Ljava/lang/Iterable;
        //   205: astore          5
        //   207: nop            
        //   208: iconst_0       
        //   209: istore          $i$f$map
        //   211: aload           $this$map$iv
        //   213: astore          7
        //   215: new             Ljava/util/ArrayList;
        //   218: dup            
        //   219: aload           $this$map$iv
        //   221: bipush          10
        //   223: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   226: invokespecial   java/util/ArrayList.<init>:(I)V
        //   229: checkcast       Ljava/util/Collection;
        //   232: astore          destination$iv$iv
        //   234: iconst_0       
        //   235: istore          $i$f$mapTo
        //   237: aload           $this$mapTo$iv$iv
        //   239: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   244: astore          10
        //   246: aload           10
        //   248: invokeinterface java/util/Iterator.hasNext:()Z
        //   253: ifeq            311
        //   256: aload           10
        //   258: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   263: astore          item$iv$iv
        //   265: aload           destination$iv$iv
        //   267: aload           item$iv$iv
        //   269: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   272: astore          12
        //   274: astore          14
        //   276: iconst_0       
        //   277: istore          $i$a$-map-TypeParameterUtilsKt$computeConstructorTypeParameters$additional$1
        //   279: aload           it
        //   281: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   284: aload           it
        //   286: aload_0         /* $this$computeConstructorTypeParameters */
        //   287: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   290: aload_1         /* declaredParameters */
        //   291: invokeinterface java/util/List.size:()I
        //   296: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt.capturedCopyForInnerDeclaration:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CapturedTypeParameterDescriptor;
        //   299: aload           14
        //   301: swap           
        //   302: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   307: pop            
        //   308: goto            246
        //   311: aload           destination$iv$iv
        //   313: checkcast       Ljava/util/List;
        //   316: nop            
        //   317: astore          additional
        //   319: aload_1         /* declaredParameters */
        //   320: checkcast       Ljava/util/Collection;
        //   323: aload           additional
        //   325: checkcast       Ljava/lang/Iterable;
        //   328: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   331: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;>;
        //    StackMapTable: 00 0A FC 00 2A 07 00 2B FF 00 31 00 08 07 00 16 07 00 2B 07 00 2B 00 00 00 00 07 00 5B 00 00 FF 00 1F 00 03 07 00 16 07 00 2B 07 00 2B 00 00 40 07 00 04 57 07 00 04 41 07 00 2B 47 07 00 2B FC 00 1F 07 00 2B FF 00 36 00 0B 07 00 16 07 00 2B 00 00 00 00 00 00 07 00 77 00 07 00 5B 00 00 FF 00 40 00 09 00 07 00 2B 00 00 00 00 00 00 07 00 77 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final CapturedTypeParameterDescriptor capturedCopyForInnerDeclaration(final TypeParameterDescriptor $this$capturedCopyForInnerDeclaration, final DeclarationDescriptor declarationDescriptor, final int declaredTypeParametersCount) {
        return new CapturedTypeParameterDescriptor($this$capturedCopyForInnerDeclaration, declarationDescriptor, declaredTypeParametersCount);
    }
    
    @Nullable
    public static final PossiblyInnerType buildPossiblyInnerType(@NotNull final KotlinType $this$buildPossiblyInnerType) {
        Intrinsics.checkNotNullParameter($this$buildPossiblyInnerType, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$buildPossiblyInnerType.getConstructor().getDeclarationDescriptor();
        return buildPossiblyInnerType($this$buildPossiblyInnerType, (declarationDescriptor instanceof ClassifierDescriptorWithTypeParameters) ? ((ClassifierDescriptorWithTypeParameters)declarationDescriptor) : null, 0);
    }
    
    private static final PossiblyInnerType buildPossiblyInnerType(final KotlinType $this$buildPossiblyInnerType, final ClassifierDescriptorWithTypeParameters classifierDescriptor, final int index) {
        if (classifierDescriptor == null || ErrorUtils.isError(classifierDescriptor)) {
            return null;
        }
        final int toIndex = classifierDescriptor.getDeclaredTypeParameters().size() + index;
        if (classifierDescriptor.isInner()) {
            final List<TypeProjection> subList;
            final List argumentsSubList = subList = $this$buildPossiblyInnerType.getArguments().subList(index, toIndex);
            final DeclarationDescriptor containingDeclaration = classifierDescriptor.getContainingDeclaration();
            return new PossiblyInnerType(classifierDescriptor, subList, buildPossiblyInnerType($this$buildPossiblyInnerType, (containingDeclaration instanceof ClassifierDescriptorWithTypeParameters) ? ((ClassifierDescriptorWithTypeParameters)containingDeclaration) : null, toIndex));
        }
        final boolean b = toIndex == $this$buildPossiblyInnerType.getArguments().size() || DescriptorUtils.isLocal(classifierDescriptor);
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)($this$buildPossiblyInnerType.getArguments().size() - toIndex + " trailing arguments were found in " + $this$buildPossiblyInnerType + " type"));
        }
        return new PossiblyInnerType(classifierDescriptor, $this$buildPossiblyInnerType.getArguments().subList(index, $this$buildPossiblyInnerType.getArguments().size()), null);
    }
    
    private static final boolean computeConstructorTypeParameters$lambda$0(final DeclarationDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof CallableDescriptor;
    }
    
    private static final boolean computeConstructorTypeParameters$lambda$1(final DeclarationDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !(it instanceof ConstructorDescriptor);
    }
    
    private static final Sequence computeConstructorTypeParameters$lambda$2(final DeclarationDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final List<TypeParameterDescriptor> typeParameters = ((CallableDescriptor)it).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return CollectionsKt___CollectionsKt.asSequence((Iterable<?>)typeParameters);
    }
}
