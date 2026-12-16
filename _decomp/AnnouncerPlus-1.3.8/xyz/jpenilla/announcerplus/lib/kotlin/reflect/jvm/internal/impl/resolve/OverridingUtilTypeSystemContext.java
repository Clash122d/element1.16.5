// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeCheckerStateKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext;

public final class OverridingUtilTypeSystemContext implements ClassicTypeSystemContext
{
    @Nullable
    private final Map<TypeConstructor, TypeConstructor> matchingTypeConstructors;
    @NotNull
    private final KotlinTypeChecker.TypeConstructorEquality equalityAxioms;
    @NotNull
    private final KotlinTypeRefiner kotlinTypeRefiner;
    @NotNull
    private final KotlinTypePreparator kotlinTypePreparator;
    @Nullable
    private final Function2<KotlinType, KotlinType, Boolean> customSubtype;
    
    public OverridingUtilTypeSystemContext(@Nullable final Map<TypeConstructor, ? extends TypeConstructor> matchingTypeConstructors, @NotNull final KotlinTypeChecker.TypeConstructorEquality equalityAxioms, @NotNull final KotlinTypeRefiner kotlinTypeRefiner, @NotNull final KotlinTypePreparator kotlinTypePreparator, @Nullable final Function2<? super KotlinType, ? super KotlinType, Boolean> customSubtype) {
        Intrinsics.checkNotNullParameter(equalityAxioms, "equalityAxioms");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "xyz.jpenilla.announcerplus.lib.kotlinTypePreparator");
        this.matchingTypeConstructors = (Map<TypeConstructor, TypeConstructor>)matchingTypeConstructors;
        this.equalityAxioms = equalityAxioms;
        this.kotlinTypeRefiner = kotlinTypeRefiner;
        this.kotlinTypePreparator = kotlinTypePreparator;
        this.customSubtype = (Function2<KotlinType, KotlinType, Boolean>)customSubtype;
    }
    
    @Override
    public boolean areEqualTypeConstructors(@NotNull final TypeConstructorMarker c1, @NotNull final TypeConstructorMarker c2) {
        Intrinsics.checkNotNullParameter(c1, "c1");
        Intrinsics.checkNotNullParameter(c2, "c2");
        if (!(c1 instanceof TypeConstructor)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(c2 instanceof TypeConstructor)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return DefaultImpls.areEqualTypeConstructors(this, c1, c2) || this.areEqualTypeConstructorsByAxioms((TypeConstructor)c1, (TypeConstructor)c2);
    }
    
    @NotNull
    public TypeCheckerState newTypeCheckerState(final boolean errorTypesEqualToAnything, final boolean stubTypesEqualToAnything) {
        if (this.customSubtype == null) {
            return ClassicTypeCheckerStateKt.createClassicTypeCheckerState(errorTypesEqualToAnything, stubTypesEqualToAnything, this, this.kotlinTypePreparator, this.kotlinTypeRefiner);
        }
        return (TypeCheckerState)new OverridingUtilTypeSystemContext$newTypeCheckerState.OverridingUtilTypeSystemContext$newTypeCheckerState$1(errorTypesEqualToAnything, stubTypesEqualToAnything, this, this.kotlinTypePreparator, this.kotlinTypeRefiner);
    }
    
    private final boolean areEqualTypeConstructorsByAxioms(final TypeConstructor a, final TypeConstructor b) {
        if (this.equalityAxioms.equals(a, b)) {
            return true;
        }
        if (this.matchingTypeConstructors == null) {
            return false;
        }
        final TypeConstructor img1 = this.matchingTypeConstructors.get(a);
        final TypeConstructor img2 = this.matchingTypeConstructors.get(b);
        return (img1 != null && Intrinsics.areEqual(img1, b)) || (img2 != null && Intrinsics.areEqual(img2, a));
    }
    
    @Override
    public boolean isDenotable(@NotNull final TypeConstructorMarker $this$isDenotable) {
        return DefaultImpls.isDenotable(this, $this$isDenotable);
    }
    
    @Override
    public boolean isIntegerLiteralTypeConstructor(@NotNull final TypeConstructorMarker $this$isIntegerLiteralTypeConstructor) {
        return DefaultImpls.isIntegerLiteralTypeConstructor(this, $this$isIntegerLiteralTypeConstructor);
    }
    
    @Nullable
    @Override
    public TypeParameterMarker getTypeParameter(@NotNull final TypeVariableTypeConstructorMarker $this$typeParameter) {
        return DefaultImpls.getTypeParameter(this, $this$typeParameter);
    }
    
    @NotNull
    @Override
    public Collection<KotlinTypeMarker> possibleIntegerTypes(@NotNull final SimpleTypeMarker $this$possibleIntegerTypes) {
        return DefaultImpls.possibleIntegerTypes(this, $this$possibleIntegerTypes);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker withNullability(@NotNull final SimpleTypeMarker $this$withNullability, final boolean nullable) {
        return DefaultImpls.withNullability(this, $this$withNullability, nullable);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker withNullability(@NotNull final KotlinTypeMarker $this$withNullability, final boolean nullable) {
        return DefaultImpls.withNullability(this, $this$withNullability, nullable);
    }
    
    @Override
    public boolean isError(@NotNull final KotlinTypeMarker $this$isError) {
        return DefaultImpls.isError(this, $this$isError);
    }
    
    @Override
    public boolean isStubType(@NotNull final SimpleTypeMarker $this$isStubType) {
        return DefaultImpls.isStubType(this, $this$isStubType);
    }
    
    @Override
    public boolean isStubTypeForBuilderInference(@NotNull final SimpleTypeMarker $this$isStubTypeForBuilderInference) {
        return DefaultImpls.isStubTypeForBuilderInference(this, $this$isStubTypeForBuilderInference);
    }
    
    @Nullable
    @Override
    public KotlinTypeMarker lowerType(@NotNull final CapturedTypeMarker $this$lowerType) {
        return DefaultImpls.lowerType(this, $this$lowerType);
    }
    
    @Override
    public boolean isIntersection(@NotNull final TypeConstructorMarker $this$isIntersection) {
        return DefaultImpls.isIntersection(this, $this$isIntersection);
    }
    
    @Override
    public boolean identicalArguments(@NotNull final SimpleTypeMarker a, @NotNull final SimpleTypeMarker b) {
        return DefaultImpls.identicalArguments(this, a, b);
    }
    
    @Nullable
    @Override
    public SimpleTypeMarker asSimpleType(@NotNull final KotlinTypeMarker $this$asSimpleType) {
        return DefaultImpls.asSimpleType(this, $this$asSimpleType);
    }
    
    @Nullable
    @Override
    public FlexibleTypeMarker asFlexibleType(@NotNull final KotlinTypeMarker $this$asFlexibleType) {
        return DefaultImpls.asFlexibleType(this, $this$asFlexibleType);
    }
    
    @Nullable
    @Override
    public DynamicTypeMarker asDynamicType(@NotNull final FlexibleTypeMarker $this$asDynamicType) {
        return DefaultImpls.asDynamicType(this, $this$asDynamicType);
    }
    
    @Override
    public boolean isRawType(@NotNull final KotlinTypeMarker $this$isRawType) {
        return DefaultImpls.isRawType(this, $this$isRawType);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker upperBound(@NotNull final FlexibleTypeMarker $this$upperBound) {
        return DefaultImpls.upperBound(this, $this$upperBound);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker lowerBound(@NotNull final FlexibleTypeMarker $this$lowerBound) {
        return DefaultImpls.lowerBound(this, $this$lowerBound);
    }
    
    @Nullable
    @Override
    public CapturedTypeMarker asCapturedType(@NotNull final SimpleTypeMarker $this$asCapturedType) {
        return DefaultImpls.asCapturedType(this, $this$asCapturedType);
    }
    
    @Nullable
    @Override
    public DefinitelyNotNullTypeMarker asDefinitelyNotNullType(@NotNull final SimpleTypeMarker $this$asDefinitelyNotNullType) {
        return DefaultImpls.asDefinitelyNotNullType(this, $this$asDefinitelyNotNullType);
    }
    
    @Override
    public boolean isNotNullTypeParameter(@NotNull final KotlinTypeMarker $this$isNotNullTypeParameter) {
        return DefaultImpls.isNotNullTypeParameter(this, $this$isNotNullTypeParameter);
    }
    
    @Override
    public boolean isMarkedNullable(@NotNull final SimpleTypeMarker $this$isMarkedNullable) {
        return DefaultImpls.isMarkedNullable(this, $this$isMarkedNullable);
    }
    
    @NotNull
    @Override
    public TypeConstructorMarker typeConstructor(@NotNull final SimpleTypeMarker $this$typeConstructor) {
        return DefaultImpls.typeConstructor(this, $this$typeConstructor);
    }
    
    @NotNull
    @Override
    public CapturedTypeConstructorMarker typeConstructor(@NotNull final CapturedTypeMarker $this$typeConstructor) {
        return DefaultImpls.typeConstructor(this, $this$typeConstructor);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker projection(@NotNull final CapturedTypeConstructorMarker $this$projection) {
        return DefaultImpls.projection(this, $this$projection);
    }
    
    @Override
    public int argumentsCount(@NotNull final KotlinTypeMarker $this$argumentsCount) {
        return DefaultImpls.argumentsCount(this, $this$argumentsCount);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker getArgument(@NotNull final KotlinTypeMarker $this$getArgument, final int index) {
        return DefaultImpls.getArgument(this, $this$getArgument, index);
    }
    
    @NotNull
    @Override
    public List<TypeArgumentMarker> getArguments(@NotNull final KotlinTypeMarker $this$getArguments) {
        return DefaultImpls.getArguments(this, $this$getArguments);
    }
    
    @Override
    public boolean isStarProjection(@NotNull final TypeArgumentMarker $this$isStarProjection) {
        return DefaultImpls.isStarProjection(this, $this$isStarProjection);
    }
    
    @NotNull
    @Override
    public TypeVariance getVariance(@NotNull final TypeArgumentMarker $this$getVariance) {
        return DefaultImpls.getVariance(this, $this$getVariance);
    }
    
    @NotNull
    @Override
    public TypeVariance getVariance(@NotNull final TypeParameterMarker $this$getVariance) {
        return DefaultImpls.getVariance(this, $this$getVariance);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker getType(@NotNull final TypeArgumentMarker $this$getType) {
        return DefaultImpls.getType(this, $this$getType);
    }
    
    @Override
    public int parametersCount(@NotNull final TypeConstructorMarker $this$parametersCount) {
        return DefaultImpls.parametersCount(this, $this$parametersCount);
    }
    
    @NotNull
    @Override
    public TypeParameterMarker getParameter(@NotNull final TypeConstructorMarker $this$getParameter, final int index) {
        return DefaultImpls.getParameter(this, $this$getParameter, index);
    }
    
    @NotNull
    @Override
    public List<TypeParameterMarker> getParameters(@NotNull final TypeConstructorMarker $this$getParameters) {
        return DefaultImpls.getParameters(this, $this$getParameters);
    }
    
    @NotNull
    @Override
    public Collection<KotlinTypeMarker> supertypes(@NotNull final TypeConstructorMarker $this$supertypes) {
        return DefaultImpls.supertypes(this, $this$supertypes);
    }
    
    @NotNull
    @Override
    public List<KotlinTypeMarker> getUpperBounds(@NotNull final TypeParameterMarker $this$getUpperBounds) {
        return DefaultImpls.getUpperBounds(this, $this$getUpperBounds);
    }
    
    @Override
    public boolean hasRecursiveBounds(@NotNull final TypeParameterMarker $this$hasRecursiveBounds, @Nullable final TypeConstructorMarker selfConstructor) {
        return DefaultImpls.hasRecursiveBounds(this, $this$hasRecursiveBounds, selfConstructor);
    }
    
    @Override
    public boolean isClassTypeConstructor(@NotNull final TypeConstructorMarker $this$isClassTypeConstructor) {
        return DefaultImpls.isClassTypeConstructor(this, $this$isClassTypeConstructor);
    }
    
    @Override
    public boolean isCommonFinalClassConstructor(@NotNull final TypeConstructorMarker $this$isCommonFinalClassConstructor) {
        return DefaultImpls.isCommonFinalClassConstructor(this, $this$isCommonFinalClassConstructor);
    }
    
    @NotNull
    @Override
    public TypeArgumentListMarker asArgumentList(@NotNull final SimpleTypeMarker $this$asArgumentList) {
        return DefaultImpls.asArgumentList(this, $this$asArgumentList);
    }
    
    @Nullable
    @Override
    public SimpleTypeMarker captureFromArguments(@NotNull final SimpleTypeMarker type, @NotNull final CaptureStatus status) {
        return DefaultImpls.captureFromArguments(this, type, status);
    }
    
    @Override
    public boolean isAnyConstructor(@NotNull final TypeConstructorMarker $this$isAnyConstructor) {
        return DefaultImpls.isAnyConstructor(this, $this$isAnyConstructor);
    }
    
    @Override
    public boolean isNothingConstructor(@NotNull final TypeConstructorMarker $this$isNothingConstructor) {
        return DefaultImpls.isNothingConstructor(this, $this$isNothingConstructor);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker asTypeArgument(@NotNull final KotlinTypeMarker $this$asTypeArgument) {
        return DefaultImpls.asTypeArgument(this, $this$asTypeArgument);
    }
    
    @Override
    public boolean isSingleClassifierType(@NotNull final SimpleTypeMarker $this$isSingleClassifierType) {
        return DefaultImpls.isSingleClassifierType(this, $this$isSingleClassifierType);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker intersectTypes(@NotNull final List<? extends KotlinTypeMarker> types) {
        return DefaultImpls.intersectTypes(this, types);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker createFlexibleType(@NotNull final SimpleTypeMarker lowerBound, @NotNull final SimpleTypeMarker upperBound) {
        return DefaultImpls.createFlexibleType(this, lowerBound, upperBound);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker makeDefinitelyNotNullOrNotNull(@NotNull final KotlinTypeMarker $this$makeDefinitelyNotNullOrNotNull) {
        return DefaultImpls.makeDefinitelyNotNullOrNotNull(this, $this$makeDefinitelyNotNullOrNotNull);
    }
    
    @Override
    public boolean isProjectionNotNull(@NotNull final CapturedTypeMarker $this$isProjectionNotNull) {
        return DefaultImpls.isProjectionNotNull(this, $this$isProjectionNotNull);
    }
    
    @NotNull
    @Override
    public CaptureStatus captureStatus(@NotNull final CapturedTypeMarker $this$captureStatus) {
        return DefaultImpls.captureStatus(this, $this$captureStatus);
    }
    
    @Override
    public boolean isOldCapturedType(@NotNull final CapturedTypeMarker $this$isOldCapturedType) {
        return DefaultImpls.isOldCapturedType(this, $this$isOldCapturedType);
    }
    
    @Override
    public boolean isNullableType(@NotNull final KotlinTypeMarker $this$isNullableType) {
        return DefaultImpls.isNullableType(this, $this$isNullableType);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker original(@NotNull final DefinitelyNotNullTypeMarker $this$original) {
        return DefaultImpls.original(this, $this$original);
    }
    
    @Override
    public boolean isPrimitiveType(@NotNull final SimpleTypeMarker $this$isPrimitiveType) {
        return DefaultImpls.isPrimitiveType(this, $this$isPrimitiveType);
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final KotlinTypeMarker $this$hasAnnotation, @NotNull final FqName fqName) {
        return DefaultImpls.hasAnnotation(this, $this$hasAnnotation, fqName);
    }
    
    @Nullable
    @Override
    public TypeParameterMarker getTypeParameterClassifier(@NotNull final TypeConstructorMarker $this$getTypeParameterClassifier) {
        return DefaultImpls.getTypeParameterClassifier(this, $this$getTypeParameterClassifier);
    }
    
    @Override
    public boolean isInlineClass(@NotNull final TypeConstructorMarker $this$isInlineClass) {
        return DefaultImpls.isInlineClass(this, $this$isInlineClass);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker getRepresentativeUpperBound(@NotNull final TypeParameterMarker $this$getRepresentativeUpperBound) {
        return DefaultImpls.getRepresentativeUpperBound(this, $this$getRepresentativeUpperBound);
    }
    
    @Nullable
    @Override
    public KotlinTypeMarker getUnsubstitutedUnderlyingType(@NotNull final KotlinTypeMarker $this$getUnsubstitutedUnderlyingType) {
        return DefaultImpls.getUnsubstitutedUnderlyingType(this, $this$getUnsubstitutedUnderlyingType);
    }
    
    @Nullable
    @Override
    public PrimitiveType getPrimitiveType(@NotNull final TypeConstructorMarker $this$getPrimitiveType) {
        return DefaultImpls.getPrimitiveType(this, $this$getPrimitiveType);
    }
    
    @Nullable
    @Override
    public PrimitiveType getPrimitiveArrayType(@NotNull final TypeConstructorMarker $this$getPrimitiveArrayType) {
        return DefaultImpls.getPrimitiveArrayType(this, $this$getPrimitiveArrayType);
    }
    
    @Override
    public boolean isUnderKotlinPackage(@NotNull final TypeConstructorMarker $this$isUnderKotlinPackage) {
        return DefaultImpls.isUnderKotlinPackage(this, $this$isUnderKotlinPackage);
    }
    
    @NotNull
    @Override
    public FqNameUnsafe getClassFqNameUnsafe(@NotNull final TypeConstructorMarker $this$getClassFqNameUnsafe) {
        return DefaultImpls.getClassFqNameUnsafe(this, $this$getClassFqNameUnsafe);
    }
    
    @NotNull
    @Override
    public TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy(@NotNull final SimpleTypeMarker type) {
        return DefaultImpls.substitutionSupertypePolicy(this, type);
    }
    
    @Override
    public boolean isTypeVariableType(@NotNull final KotlinTypeMarker $this$isTypeVariableType) {
        return DefaultImpls.isTypeVariableType(this, $this$isTypeVariableType);
    }
    
    @Override
    public boolean isK2() {
        return DefaultImpls.isK2(this);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker makeNullable(final KotlinTypeMarker $this$makeNullable) {
        Intrinsics.checkNotNullParameter($this$makeNullable, "<this>");
        final SimpleTypeMarker simpleType = this.asSimpleType($this$makeNullable);
        if (simpleType != null) {
            final SimpleTypeMarker withNullability = this.withNullability(simpleType, true);
            if (withNullability != null) {
                return withNullability;
            }
        }
        return $this$makeNullable;
    }
    
    @Override
    public boolean isCapturedType(final KotlinTypeMarker $this$isCapturedType) {
        Intrinsics.checkNotNullParameter($this$isCapturedType, "<this>");
        final SimpleTypeMarker simpleType = this.asSimpleType($this$isCapturedType);
        return ((simpleType != null) ? this.asCapturedType(simpleType) : null) != null;
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker originalIfDefinitelyNotNullable(final SimpleTypeMarker $this$originalIfDefinitelyNotNullable) {
        Intrinsics.checkNotNullParameter($this$originalIfDefinitelyNotNullable, "<this>");
        final DefinitelyNotNullTypeMarker definitelyNotNullType = this.asDefinitelyNotNullType($this$originalIfDefinitelyNotNullable);
        SimpleTypeMarker original;
        if (definitelyNotNullType == null || (original = this.original(definitelyNotNullType)) == null) {
            original = $this$originalIfDefinitelyNotNullable;
        }
        return original;
    }
    
    @Override
    public boolean isMarkedNullable(final KotlinTypeMarker $this$isMarkedNullable) {
        Intrinsics.checkNotNullParameter($this$isMarkedNullable, "<this>");
        return $this$isMarkedNullable instanceof SimpleTypeMarker && this.isMarkedNullable((SimpleTypeMarker)$this$isMarkedNullable);
    }
    
    @Nullable
    @Override
    public TypeArgumentMarker getArgumentOrNull(final SimpleTypeMarker $this$getArgumentOrNull, final int index) {
        Intrinsics.checkNotNullParameter($this$getArgumentOrNull, "<this>");
        if (0 <= index && index < this.argumentsCount($this$getArgumentOrNull)) {
            return this.getArgument($this$getArgumentOrNull, index);
        }
        return null;
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker lowerBoundIfFlexible(final KotlinTypeMarker $this$lowerBoundIfFlexible) {
        Intrinsics.checkNotNullParameter($this$lowerBoundIfFlexible, "<this>");
        final FlexibleTypeMarker flexibleType = this.asFlexibleType($this$lowerBoundIfFlexible);
        SimpleTypeMarker simpleTypeMarker;
        if (flexibleType == null || (simpleTypeMarker = this.lowerBound(flexibleType)) == null) {
            Intrinsics.checkNotNull(simpleTypeMarker = this.asSimpleType($this$lowerBoundIfFlexible));
        }
        return simpleTypeMarker;
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker upperBoundIfFlexible(final KotlinTypeMarker $this$upperBoundIfFlexible) {
        Intrinsics.checkNotNullParameter($this$upperBoundIfFlexible, "<this>");
        final FlexibleTypeMarker flexibleType = this.asFlexibleType($this$upperBoundIfFlexible);
        SimpleTypeMarker simpleTypeMarker;
        if (flexibleType == null || (simpleTypeMarker = this.upperBound(flexibleType)) == null) {
            Intrinsics.checkNotNull(simpleTypeMarker = this.asSimpleType($this$upperBoundIfFlexible));
        }
        return simpleTypeMarker;
    }
    
    @Override
    public boolean isFlexibleWithDifferentTypeConstructors(final KotlinTypeMarker $this$isFlexibleWithDifferentTypeConstructors) {
        Intrinsics.checkNotNullParameter($this$isFlexibleWithDifferentTypeConstructors, "<this>");
        return !Intrinsics.areEqual(this.typeConstructor(this.lowerBoundIfFlexible($this$isFlexibleWithDifferentTypeConstructors)), this.typeConstructor(this.upperBoundIfFlexible($this$isFlexibleWithDifferentTypeConstructors)));
    }
    
    @Override
    public boolean isDynamic(final KotlinTypeMarker $this$isDynamic) {
        Intrinsics.checkNotNullParameter($this$isDynamic, "<this>");
        final FlexibleTypeMarker flexibleType = this.asFlexibleType($this$isDynamic);
        return ((flexibleType != null) ? this.asDynamicType(flexibleType) : null) != null;
    }
    
    @Override
    public boolean isDefinitelyNotNullType(final KotlinTypeMarker $this$isDefinitelyNotNullType) {
        Intrinsics.checkNotNullParameter($this$isDefinitelyNotNullType, "<this>");
        final SimpleTypeMarker simpleType = this.asSimpleType($this$isDefinitelyNotNullType);
        return ((simpleType != null) ? this.asDefinitelyNotNullType(simpleType) : null) != null;
    }
    
    @Override
    public boolean hasFlexibleNullability(final KotlinTypeMarker $this$hasFlexibleNullability) {
        Intrinsics.checkNotNullParameter($this$hasFlexibleNullability, "<this>");
        return this.isMarkedNullable(this.lowerBoundIfFlexible($this$hasFlexibleNullability)) != this.isMarkedNullable(this.upperBoundIfFlexible($this$hasFlexibleNullability));
    }
    
    @NotNull
    @Override
    public TypeConstructorMarker typeConstructor(final KotlinTypeMarker $this$typeConstructor) {
        Intrinsics.checkNotNullParameter($this$typeConstructor, "<this>");
        SimpleTypeMarker simpleTypeMarker;
        if ((simpleTypeMarker = this.asSimpleType($this$typeConstructor)) == null) {
            simpleTypeMarker = this.lowerBoundIfFlexible($this$typeConstructor);
        }
        return this.typeConstructor(simpleTypeMarker);
    }
    
    @Override
    public boolean isNothing(final KotlinTypeMarker $this$isNothing) {
        Intrinsics.checkNotNullParameter($this$isNothing, "<this>");
        return this.isNothingConstructor(this.typeConstructor($this$isNothing)) && !this.isNullableType($this$isNothing);
    }
    
    @Override
    public boolean isClassType(final SimpleTypeMarker $this$isClassType) {
        Intrinsics.checkNotNullParameter($this$isClassType, "<this>");
        return this.isClassTypeConstructor(this.typeConstructor($this$isClassType));
    }
    
    @Nullable
    @Override
    public List<SimpleTypeMarker> fastCorrespondingSupertypes(final SimpleTypeMarker $this$fastCorrespondingSupertypes, final TypeConstructorMarker constructor) {
        Intrinsics.checkNotNullParameter($this$fastCorrespondingSupertypes, "<this>");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        return null;
    }
    
    @Override
    public boolean isIntegerLiteralType(final SimpleTypeMarker $this$isIntegerLiteralType) {
        Intrinsics.checkNotNullParameter($this$isIntegerLiteralType, "<this>");
        return this.isIntegerLiteralTypeConstructor(this.typeConstructor($this$isIntegerLiteralType));
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker get(final TypeArgumentListMarker $this$get, final int index) {
        Intrinsics.checkNotNullParameter($this$get, "<this>");
        TypeArgumentMarker argument;
        if ($this$get instanceof SimpleTypeMarker) {
            argument = this.getArgument((KotlinTypeMarker)$this$get, index);
        }
        else {
            if (!($this$get instanceof ArgumentList)) {
                throw new IllegalStateException(("unknown type argument list type: " + $this$get + ", " + Reflection.getOrCreateKotlinClass($this$get.getClass())).toString());
            }
            final TypeArgumentMarker value = ((ArgumentList)$this$get).get(index);
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            argument = value;
        }
        return argument;
    }
    
    @Override
    public int size(final TypeArgumentListMarker $this$size) {
        Intrinsics.checkNotNullParameter($this$size, "<this>");
        int n;
        if ($this$size instanceof SimpleTypeMarker) {
            n = this.argumentsCount((KotlinTypeMarker)$this$size);
        }
        else {
            if (!($this$size instanceof ArgumentList)) {
                throw new IllegalStateException(("unknown type argument list type: " + $this$size + ", " + Reflection.getOrCreateKotlinClass($this$size.getClass())).toString());
            }
            n = ((ArgumentList)$this$size).size();
        }
        return n;
    }
}
