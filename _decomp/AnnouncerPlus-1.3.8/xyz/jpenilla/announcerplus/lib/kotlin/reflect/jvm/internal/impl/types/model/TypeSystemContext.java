// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeSystemContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeSystemContext.kt\norg/jetbrains/kotlin/types/model/TypeSystemContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,607:1\n1#2:608\n*E\n" })
public interface TypeSystemContext extends TypeSystemOptimizationContext
{
    @Nullable
    SimpleTypeMarker asSimpleType(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    FlexibleTypeMarker asFlexibleType(@NotNull final KotlinTypeMarker p0);
    
    boolean isError(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    DynamicTypeMarker asDynamicType(@NotNull final FlexibleTypeMarker p0);
    
    boolean isRawType(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker upperBound(@NotNull final FlexibleTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker lowerBound(@NotNull final FlexibleTypeMarker p0);
    
    @Nullable
    CapturedTypeMarker asCapturedType(@NotNull final SimpleTypeMarker p0);
    
    boolean isCapturedType(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    DefinitelyNotNullTypeMarker asDefinitelyNotNullType(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker original(@NotNull final DefinitelyNotNullTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker originalIfDefinitelyNotNullable(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    KotlinTypeMarker makeDefinitelyNotNullOrNotNull(@NotNull final KotlinTypeMarker p0);
    
    boolean isMarkedNullable(@NotNull final SimpleTypeMarker p0);
    
    boolean isMarkedNullable(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker withNullability(@NotNull final SimpleTypeMarker p0, final boolean p1);
    
    @NotNull
    TypeConstructorMarker typeConstructor(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    KotlinTypeMarker withNullability(@NotNull final KotlinTypeMarker p0, final boolean p1);
    
    boolean isOldCapturedType(@NotNull final CapturedTypeMarker p0);
    
    @NotNull
    CapturedTypeConstructorMarker typeConstructor(@NotNull final CapturedTypeMarker p0);
    
    @NotNull
    CaptureStatus captureStatus(@NotNull final CapturedTypeMarker p0);
    
    boolean isProjectionNotNull(@NotNull final CapturedTypeMarker p0);
    
    @NotNull
    TypeArgumentMarker projection(@NotNull final CapturedTypeConstructorMarker p0);
    
    int argumentsCount(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    TypeArgumentMarker getArgument(@NotNull final KotlinTypeMarker p0, final int p1);
    
    @NotNull
    List<TypeArgumentMarker> getArguments(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    TypeArgumentMarker getArgumentOrNull(@NotNull final SimpleTypeMarker p0, final int p1);
    
    boolean isStubType(@NotNull final SimpleTypeMarker p0);
    
    boolean isStubTypeForBuilderInference(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    TypeArgumentMarker asTypeArgument(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    KotlinTypeMarker lowerType(@NotNull final CapturedTypeMarker p0);
    
    boolean isStarProjection(@NotNull final TypeArgumentMarker p0);
    
    @NotNull
    TypeVariance getVariance(@NotNull final TypeArgumentMarker p0);
    
    @NotNull
    KotlinTypeMarker getType(@NotNull final TypeArgumentMarker p0);
    
    int parametersCount(@NotNull final TypeConstructorMarker p0);
    
    @NotNull
    TypeParameterMarker getParameter(@NotNull final TypeConstructorMarker p0, final int p1);
    
    @NotNull
    List<TypeParameterMarker> getParameters(@NotNull final TypeConstructorMarker p0);
    
    @NotNull
    Collection<KotlinTypeMarker> supertypes(@NotNull final TypeConstructorMarker p0);
    
    boolean isIntersection(@NotNull final TypeConstructorMarker p0);
    
    boolean isClassTypeConstructor(@NotNull final TypeConstructorMarker p0);
    
    boolean isIntegerLiteralTypeConstructor(@NotNull final TypeConstructorMarker p0);
    
    @Nullable
    TypeParameterMarker getTypeParameterClassifier(@NotNull final TypeConstructorMarker p0);
    
    @Nullable
    TypeParameterMarker getTypeParameter(@NotNull final TypeVariableTypeConstructorMarker p0);
    
    @NotNull
    TypeVariance getVariance(@NotNull final TypeParameterMarker p0);
    
    @NotNull
    List<KotlinTypeMarker> getUpperBounds(@NotNull final TypeParameterMarker p0);
    
    boolean hasRecursiveBounds(@NotNull final TypeParameterMarker p0, @Nullable final TypeConstructorMarker p1);
    
    boolean areEqualTypeConstructors(@NotNull final TypeConstructorMarker p0, @NotNull final TypeConstructorMarker p1);
    
    boolean isDenotable(@NotNull final TypeConstructorMarker p0);
    
    @NotNull
    SimpleTypeMarker lowerBoundIfFlexible(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker upperBoundIfFlexible(@NotNull final KotlinTypeMarker p0);
    
    boolean isFlexibleWithDifferentTypeConstructors(@NotNull final KotlinTypeMarker p0);
    
    boolean isDynamic(@NotNull final KotlinTypeMarker p0);
    
    boolean isDefinitelyNotNullType(@NotNull final KotlinTypeMarker p0);
    
    boolean isNotNullTypeParameter(@NotNull final KotlinTypeMarker p0);
    
    boolean hasFlexibleNullability(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    TypeConstructorMarker typeConstructor(@NotNull final KotlinTypeMarker p0);
    
    boolean isNullableType(@NotNull final KotlinTypeMarker p0);
    
    boolean isNothing(@NotNull final KotlinTypeMarker p0);
    
    boolean isClassType(@NotNull final SimpleTypeMarker p0);
    
    @Nullable
    List<SimpleTypeMarker> fastCorrespondingSupertypes(@NotNull final SimpleTypeMarker p0, @NotNull final TypeConstructorMarker p1);
    
    boolean isIntegerLiteralType(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    Collection<KotlinTypeMarker> possibleIntegerTypes(@NotNull final SimpleTypeMarker p0);
    
    boolean isCommonFinalClassConstructor(@NotNull final TypeConstructorMarker p0);
    
    @Nullable
    SimpleTypeMarker captureFromArguments(@NotNull final SimpleTypeMarker p0, @NotNull final CaptureStatus p1);
    
    @NotNull
    TypeArgumentListMarker asArgumentList(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    TypeArgumentMarker get(@NotNull final TypeArgumentListMarker p0, final int p1);
    
    int size(@NotNull final TypeArgumentListMarker p0);
    
    boolean isAnyConstructor(@NotNull final TypeConstructorMarker p0);
    
    boolean isNothingConstructor(@NotNull final TypeConstructorMarker p0);
    
    boolean isSingleClassifierType(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    KotlinTypeMarker intersectTypes(@NotNull final List<? extends KotlinTypeMarker> p0);
    
    boolean isPrimitiveType(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy(@NotNull final SimpleTypeMarker p0);
    
    boolean isTypeVariableType(@NotNull final KotlinTypeMarker p0);
}
