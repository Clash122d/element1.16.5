// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.List;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nCapturedTypeApproximation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapturedTypeApproximation.kt\norg/jetbrains/kotlin/types/typesApproximation/CapturedTypeApproximationKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1755#2,3:179\n1557#2:183\n1628#2,3:184\n1#3:182\n*S KotlinDebug\n*F\n+ 1 CapturedTypeApproximation.kt\norg/jetbrains/kotlin/types/typesApproximation/CapturedTypeApproximationKt\n*L\n158#1:179,3\n167#1:183\n167#1:184,3\n*E\n" })
public final class CapturedTypeApproximationKt
{
    private static final TypeProjection toTypeProjection(final TypeArgument $this$toTypeProjection) {
        final boolean consistent = $this$toTypeProjection.isConsistent();
        if (_Assertions.ENABLED && !consistent) {
            final int n = 0;
            final DescriptorRenderer descriptorRenderer = DescriptorRenderer.Companion.withOptions(CapturedTypeApproximationKt$$Lambda$0.INSTANCE);
            throw new AssertionError((Object)("Only consistent enhanced type projection can be converted to type projection, but [" + descriptorRenderer.render($this$toTypeProjection.getTypeParameter()) + ": <" + descriptorRenderer.renderType($this$toTypeProjection.getInProjection()) + ", " + descriptorRenderer.renderType($this$toTypeProjection.getOutProjection()) + ">] was found"));
        }
        return (Intrinsics.areEqual($this$toTypeProjection.getInProjection(), $this$toTypeProjection.getOutProjection()) || $this$toTypeProjection.getTypeParameter().getVariance() == Variance.IN_VARIANCE) ? new TypeProjectionImpl($this$toTypeProjection.getInProjection()) : ((KotlinBuiltIns.isNothing($this$toTypeProjection.getInProjection()) && $this$toTypeProjection.getTypeParameter().getVariance() != Variance.IN_VARIANCE) ? new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant($this$toTypeProjection, Variance.OUT_VARIANCE), $this$toTypeProjection.getOutProjection()) : (KotlinBuiltIns.isNullableAny($this$toTypeProjection.getOutProjection()) ? new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant($this$toTypeProjection, Variance.IN_VARIANCE), $this$toTypeProjection.getInProjection()) : ((TypeProjection)new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant($this$toTypeProjection, Variance.OUT_VARIANCE), $this$toTypeProjection.getOutProjection()))));
    }
    
    private static final TypeArgument toTypeArgument(final TypeProjection $this$toTypeArgument, final TypeParameterDescriptor typeParameter) {
        TypeArgument typeArgument = null;
        switch (WhenMappings.$EnumSwitchMapping$0[TypeSubstitutor.combine(typeParameter.getVariance(), $this$toTypeArgument).ordinal()]) {
            case 1: {
                final KotlinType type;
                final KotlinType type2;
                typeArgument = new TypeArgument(typeParameter, type, type2);
                type = $this$toTypeArgument.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                type2 = $this$toTypeArgument.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                break;
            }
            case 2: {
                final KotlinType type3;
                final SimpleType nullableAnyType;
                typeArgument = new TypeArgument(typeParameter, type3, nullableAnyType);
                type3 = $this$toTypeArgument.getType();
                Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                nullableAnyType = DescriptorUtilsKt.getBuiltIns(typeParameter).getNullableAnyType();
                Intrinsics.checkNotNullExpressionValue(nullableAnyType, "getNullableAnyType(...)");
                break;
            }
            case 3: {
                final KotlinType inProjection;
                final KotlinType type4;
                typeArgument = new TypeArgument(typeParameter, inProjection, type4);
                final SimpleType nothingType = DescriptorUtilsKt.getBuiltIns(typeParameter).getNothingType();
                Intrinsics.checkNotNullExpressionValue(nothingType, "getNothingType(...)");
                inProjection = nothingType;
                type4 = $this$toTypeArgument.getType();
                Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return typeArgument;
    }
    
    @Nullable
    public static final TypeProjection approximateCapturedTypesIfNecessary(@Nullable final TypeProjection typeProjection, final boolean approximateContravariant) {
        if (typeProjection == null) {
            return null;
        }
        if (typeProjection.isStarProjection()) {
            return typeProjection;
        }
        final KotlinType type2 = typeProjection.getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        final KotlinType type = type2;
        if (!TypeUtils.contains(type, CapturedTypeApproximationKt$$Lambda$1.INSTANCE)) {
            return typeProjection;
        }
        final Variance projectionKind = typeProjection.getProjectionKind();
        Intrinsics.checkNotNullExpressionValue(projectionKind, "getProjectionKind(...)");
        final Variance howThisTypeIsUsed = projectionKind;
        if (howThisTypeIsUsed == Variance.OUT_VARIANCE) {
            final ApproximationBounds approximation = approximateCapturedTypes(type);
            return new TypeProjectionImpl(howThisTypeIsUsed, approximation.getUpper());
        }
        if (approximateContravariant) {
            final KotlinType approximation2 = approximateCapturedTypes(type).getLower();
            return new TypeProjectionImpl(howThisTypeIsUsed, approximation2);
        }
        return substituteCapturedTypesWithProjections(typeProjection);
    }
    
    private static final TypeProjection substituteCapturedTypesWithProjections(final TypeProjection typeProjection) {
        final TypeSubstitutor create = TypeSubstitutor.create((TypeSubstitution)new CapturedTypeApproximationKt$substituteCapturedTypesWithProjections$typeSubstitutor.CapturedTypeApproximationKt$substituteCapturedTypesWithProjections$typeSubstitutor$1());
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        final TypeSubstitutor typeSubstitutor = create;
        return typeSubstitutor.substituteWithoutApproximation(typeProjection);
    }
    
    @NotNull
    public static final ApproximationBounds<KotlinType> approximateCapturedTypes(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (FlexibleTypesKt.isFlexible(type)) {
            final ApproximationBounds boundsForFlexibleLower = approximateCapturedTypes(FlexibleTypesKt.lowerIfFlexible(type));
            final ApproximationBounds boundsForFlexibleUpper = approximateCapturedTypes(FlexibleTypesKt.upperIfFlexible(type));
            return new ApproximationBounds<KotlinType>(TypeWithEnhancementKt.inheritEnhancement(KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible(boundsForFlexibleLower.getLower()), FlexibleTypesKt.upperIfFlexible(boundsForFlexibleUpper.getLower())), type), TypeWithEnhancementKt.inheritEnhancement(KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible(boundsForFlexibleLower.getUpper()), FlexibleTypesKt.upperIfFlexible(boundsForFlexibleUpper.getUpper())), type));
        }
        final TypeConstructor typeConstructor = type.getConstructor();
        if (CapturedTypeConstructorKt.isCaptured(type)) {
            Intrinsics.checkNotNull(typeConstructor, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            final TypeProjection typeProjection = ((CapturedTypeConstructor)typeConstructor).getProjection();
            final KotlinType type2 = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            final KotlinType bound = approximateCapturedTypes$makeNullableIfNeeded(type2, type);
            ApproximationBounds<KotlinType> approximationBounds = null;
            switch (WhenMappings.$EnumSwitchMapping$0[typeProjection.getProjectionKind().ordinal()]) {
                case 2: {
                    approximationBounds = new ApproximationBounds<KotlinType>(bound, TypeUtilsKt.getBuiltIns(type).getNullableAnyType());
                    break;
                }
                case 3: {
                    final SimpleType nothingType;
                    approximationBounds = new ApproximationBounds<KotlinType>(approximateCapturedTypes$makeNullableIfNeeded(nothingType, type), bound);
                    nothingType = TypeUtilsKt.getBuiltIns(type).getNothingType();
                    Intrinsics.checkNotNullExpressionValue(nothingType, "getNothingType(...)");
                    break;
                }
                default: {
                    throw new AssertionError((Object)("Only nontrivial projections should have been captured, not: " + typeProjection));
                }
            }
            return approximationBounds;
        }
        if (type.getArguments().isEmpty() || type.getArguments().size() != typeConstructor.getParameters().size()) {
            return new ApproximationBounds<KotlinType>(type, type);
        }
        final ArrayList lowerBoundArguments = new ArrayList();
        final ArrayList upperBoundArguments = new ArrayList();
        final Iterable $this$zip = type.getArguments();
        final List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        for (final Pair pair : CollectionsKt___CollectionsKt.zip((Iterable<?>)$this$zip, (Iterable<?>)parameters)) {
            final TypeProjection typeProjection2 = (TypeProjection)pair.component1();
            final TypeParameterDescriptor typeParameter = (TypeParameterDescriptor)pair.component2();
            final TypeProjection $this$toTypeArgument = typeProjection2;
            Intrinsics.checkNotNull(typeParameter);
            final TypeArgument typeArgument = toTypeArgument($this$toTypeArgument, typeParameter);
            if (typeProjection2.isStarProjection()) {
                lowerBoundArguments.add(typeArgument);
                upperBoundArguments.add(typeArgument);
            }
            else {
                final ApproximationBounds<TypeArgument> approximateProjection = approximateProjection(typeArgument);
                final TypeArgument lower = approximateProjection.component1();
                final TypeArgument upper = approximateProjection.component2();
                lowerBoundArguments.add(lower);
                upperBoundArguments.add(upper);
            }
        }
        final Iterable $this$any$iv = lowerBoundArguments;
        final int $i$f$any = 0;
        boolean b = false;
        Label_0571: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final TypeArgument it = (TypeArgument)element$iv;
                    final int n = 0;
                    if (!it.isConsistent()) {
                        b = true;
                        break Label_0571;
                    }
                }
                b = false;
            }
        }
        final boolean lowerBoundIsTrivial = b;
        KotlinType replaceTypeArguments;
        if (lowerBoundIsTrivial) {
            final SimpleType nothingType2 = TypeUtilsKt.getBuiltIns(type).getNothingType();
            Intrinsics.checkNotNullExpressionValue(nothingType2, "getNothingType(...)");
            replaceTypeArguments = nothingType2;
        }
        else {
            replaceTypeArguments = replaceTypeArguments(type, lowerBoundArguments);
        }
        return new ApproximationBounds<KotlinType>(replaceTypeArguments, replaceTypeArguments(type, upperBoundArguments));
    }
    
    private static final KotlinType replaceTypeArguments(final KotlinType $this$replaceTypeArguments, final List<TypeArgument> newTypeArguments) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //     4: invokeinterface java/util/List.size:()I
        //     9: aload_1         /* newTypeArguments */
        //    10: invokeinterface java/util/List.size:()I
        //    15: if_icmpne       22
        //    18: iconst_1       
        //    19: goto            23
        //    22: iconst_0       
        //    23: istore_2       
        //    24: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    27: ifeq            66
        //    30: iload_2        
        //    31: ifne            66
        //    34: iconst_0       
        //    35: istore_3        /* $i$a$-assert-CapturedTypeApproximationKt$replaceTypeArguments$1 */
        //    36: new             Ljava/lang/StringBuilder;
        //    39: dup            
        //    40: invokespecial   java/lang/StringBuilder.<init>:()V
        //    43: ldc_w           "Incorrect type arguments "
        //    46: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    49: aload_1         /* newTypeArguments */
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    53: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    56: astore_3        /* $i$a$-assert-CapturedTypeApproximationKt$replaceTypeArguments$1 */
        //    57: new             Ljava/lang/AssertionError;
        //    60: dup            
        //    61: aload_3        
        //    62: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    65: athrow         
        //    66: aload_0         /* $this$replaceTypeArguments */
        //    67: aload_1         /* newTypeArguments */
        //    68: checkcast       Ljava/lang/Iterable;
        //    71: astore_2       
        //    72: astore          11
        //    74: iconst_0       
        //    75: istore_3        /* $i$f$map */
        //    76: aload_2         /* $this$map$iv */
        //    77: astore          4
        //    79: new             Ljava/util/ArrayList;
        //    82: dup            
        //    83: aload_2         /* $this$map$iv */
        //    84: bipush          10
        //    86: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    89: invokespecial   java/util/ArrayList.<init>:(I)V
        //    92: checkcast       Ljava/util/Collection;
        //    95: astore          destination$iv$iv
        //    97: iconst_0       
        //    98: istore          $i$f$mapTo
        //   100: aload           $this$mapTo$iv$iv
        //   102: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   107: astore          7
        //   109: aload           7
        //   111: invokeinterface java/util/Iterator.hasNext:()Z
        //   116: ifeq            159
        //   119: aload           7
        //   121: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   126: astore          item$iv$iv
        //   128: aload           destination$iv$iv
        //   130: aload           item$iv$iv
        //   132: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;
        //   135: astore          9
        //   137: astore          12
        //   139: iconst_0       
        //   140: istore          $i$a$-map-CapturedTypeApproximationKt$replaceTypeArguments$2
        //   142: aload           it
        //   144: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.toTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   147: aload           12
        //   149: swap           
        //   150: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   155: pop            
        //   156: goto            109
        //   159: aload           destination$iv$iv
        //   161: checkcast       Ljava/util/List;
        //   164: nop            
        //   165: aload           11
        //   167: swap           
        //   168: aconst_null    
        //   169: aconst_null    
        //   170: bipush          6
        //   172: aconst_null    
        //   173: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Ljava/util/List;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   176: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    StackMapTable: 00 05 16 40 01 2A FF 00 2A 00 0C 00 00 00 00 00 07 01 8B 00 07 01 6D 00 00 00 07 00 BE 00 00 FF 00 31 00 0C 00 00 00 00 00 07 01 8B 00 00 00 00 00 07 00 BE 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final ApproximationBounds<TypeArgument> approximateProjection(final TypeArgument typeArgument) {
        final ApproximationBounds<KotlinType> approximateCapturedTypes = approximateCapturedTypes(typeArgument.getInProjection());
        final KotlinType inLower = approximateCapturedTypes.component1();
        final KotlinType inUpper = approximateCapturedTypes.component2();
        final ApproximationBounds<KotlinType> approximateCapturedTypes2 = approximateCapturedTypes(typeArgument.getOutProjection());
        final KotlinType outLower = approximateCapturedTypes2.component1();
        final KotlinType outUpper = approximateCapturedTypes2.component2();
        return new ApproximationBounds<TypeArgument>(new TypeArgument(typeArgument.getTypeParameter(), inUpper, outLower), new TypeArgument(typeArgument.getTypeParameter(), inLower, outUpper));
    }
    
    private static final Unit toTypeProjection$lambda$1$lambda$0(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setClassifierNamePolicy(ClassifierNamePolicy.FULLY_QUALIFIED.INSTANCE);
        return Unit.INSTANCE;
    }
    
    private static final Variance toTypeProjection$removeProjectionIfRedundant(final TypeArgument $this_toTypeProjection, final Variance variance) {
        return (variance == $this_toTypeProjection.getTypeParameter().getVariance()) ? Variance.INVARIANT : variance;
    }
    
    private static final Boolean approximateCapturedTypesIfNecessary$lambda$2(final UnwrappedType it) {
        Intrinsics.checkNotNull(it);
        return CapturedTypeConstructorKt.isCaptured(it);
    }
    
    private static final KotlinType approximateCapturedTypes$makeNullableIfNeeded(final KotlinType $this$approximateCapturedTypes_u24makeNullableIfNeeded, final KotlinType $type) {
        final KotlinType nullableIfNeeded = TypeUtils.makeNullableIfNeeded($this$approximateCapturedTypes_u24makeNullableIfNeeded, $type.isMarkedNullable());
        Intrinsics.checkNotNullExpressionValue(nullableIfNeeded, "makeNullableIfNeeded(...)");
        return nullableIfNeeded;
    }
}
