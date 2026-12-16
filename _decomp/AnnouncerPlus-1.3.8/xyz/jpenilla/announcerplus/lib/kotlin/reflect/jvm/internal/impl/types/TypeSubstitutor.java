// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class TypeSubstitutor
{
    public static final TypeSubstitutor EMPTY;
    @NotNull
    private final TypeSubstitution substitution;
    
    @NotNull
    public static TypeSubstitutor create(@NotNull final TypeSubstitution substitution) {
        if (substitution == null) {
            $$$reportNull$$$0(0);
        }
        return new TypeSubstitutor(substitution);
    }
    
    @NotNull
    public TypeSubstitutor replaceWithNonApproximatingSubstitution() {
        if (!(this.substitution instanceof IndexedParametersSubstitution) || !this.substitution.approximateContravariantCapturedTypes()) {
            if (this == null) {
                $$$reportNull$$$0(1);
            }
            return this;
        }
        return new TypeSubstitutor(new IndexedParametersSubstitution(((IndexedParametersSubstitution)this.substitution).getParameters(), ((IndexedParametersSubstitution)this.substitution).getArguments(), false));
    }
    
    @NotNull
    public static TypeSubstitutor createChainedSubstitutor(@NotNull final TypeSubstitution first, @NotNull final TypeSubstitution second) {
        if (first == null) {
            $$$reportNull$$$0(3);
        }
        if (second == null) {
            $$$reportNull$$$0(4);
        }
        return create(DisjointKeysUnionTypeSubstitution.create(first, second));
    }
    
    @NotNull
    public static TypeSubstitutor create(@NotNull final KotlinType context) {
        if (context == null) {
            $$$reportNull$$$0(6);
        }
        return create(TypeConstructorSubstitution.create(context.getConstructor(), context.getArguments()));
    }
    
    protected TypeSubstitutor(@NotNull final TypeSubstitution substitution) {
        if (substitution == null) {
            $$$reportNull$$$0(7);
        }
        this.substitution = substitution;
    }
    
    public boolean isEmpty() {
        return this.substitution.isEmpty();
    }
    
    @NotNull
    public TypeSubstitution getSubstitution() {
        final TypeSubstitution substitution = this.substitution;
        if (substitution == null) {
            $$$reportNull$$$0(8);
        }
        return substitution;
    }
    
    @NotNull
    public KotlinType safeSubstitute(@NotNull final KotlinType type, @NotNull final Variance howThisTypeIsUsed) {
        if (type == null) {
            $$$reportNull$$$0(9);
        }
        if (howThisTypeIsUsed == null) {
            $$$reportNull$$$0(10);
        }
        if (this.isEmpty()) {
            if (type == null) {
                $$$reportNull$$$0(11);
            }
            return type;
        }
        try {
            final KotlinType type2 = this.unsafeSubstitute(new TypeProjectionImpl(howThisTypeIsUsed, type), null, 0).getType();
            if (type2 == null) {
                $$$reportNull$$$0(12);
            }
            return type2;
        }
        catch (final SubstitutionException e) {
            final ErrorType errorType = ErrorUtils.createErrorType(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e.getMessage());
            if (errorType == null) {
                $$$reportNull$$$0(13);
            }
            return errorType;
        }
    }
    
    @Nullable
    public KotlinType substitute(@NotNull final KotlinType type, @NotNull final Variance howThisTypeIsUsed) {
        if (type == null) {
            $$$reportNull$$$0(14);
        }
        if (howThisTypeIsUsed == null) {
            $$$reportNull$$$0(15);
        }
        final TypeProjection projection = this.substitute(new TypeProjectionImpl(howThisTypeIsUsed, this.getSubstitution().prepareTopLevelType(type, howThisTypeIsUsed)));
        return (projection == null) ? null : projection.getType();
    }
    
    @Nullable
    public TypeProjection substitute(@NotNull final TypeProjection typeProjection) {
        if (typeProjection == null) {
            $$$reportNull$$$0(16);
        }
        final TypeProjection substitutedTypeProjection = this.substituteWithoutApproximation(typeProjection);
        if (!this.substitution.approximateCapturedTypes() && !this.substitution.approximateContravariantCapturedTypes()) {
            return substitutedTypeProjection;
        }
        return CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary(substitutedTypeProjection, this.substitution.approximateContravariantCapturedTypes());
    }
    
    @Nullable
    public TypeProjection substituteWithoutApproximation(@NotNull final TypeProjection typeProjection) {
        if (typeProjection == null) {
            $$$reportNull$$$0(17);
        }
        if (this.isEmpty()) {
            return typeProjection;
        }
        try {
            return this.unsafeSubstitute(typeProjection, null, 0);
        }
        catch (final SubstitutionException e) {
            return null;
        }
    }
    
    @NotNull
    private TypeProjection unsafeSubstitute(@NotNull final TypeProjection originalProjection, @Nullable final TypeParameterDescriptor typeParameter, final int recursionDepth) throws SubstitutionException {
        if (originalProjection == null) {
            $$$reportNull$$$0(18);
        }
        assertRecursionDepth(recursionDepth, originalProjection, this.substitution);
        if (originalProjection.isStarProjection()) {
            if (originalProjection == null) {
                $$$reportNull$$$0(19);
            }
            return originalProjection;
        }
        final KotlinType type = originalProjection.getType();
        if (type instanceof TypeWithEnhancement) {
            final KotlinType origin = ((TypeWithEnhancement)type).getOrigin();
            final KotlinType enhancement = ((TypeWithEnhancement)type).getEnhancement();
            final TypeProjection substitution = this.unsafeSubstitute(new TypeProjectionImpl(originalProjection.getProjectionKind(), origin), typeParameter, recursionDepth + 1);
            if (substitution.isStarProjection()) {
                final TypeProjection typeProjection = substitution;
                if (typeProjection == null) {
                    $$$reportNull$$$0(20);
                }
                return typeProjection;
            }
            final KotlinType substitutedEnhancement = this.substitute(enhancement, originalProjection.getProjectionKind());
            final KotlinType resultingType = TypeWithEnhancementKt.wrapEnhancement(substitution.getType().unwrap(), substitutedEnhancement);
            return new TypeProjectionImpl(substitution.getProjectionKind(), resultingType);
        }
        else {
            if (DynamicTypesKt.isDynamic(type) || type.unwrap() instanceof RawType) {
                if (originalProjection == null) {
                    $$$reportNull$$$0(21);
                }
                return originalProjection;
            }
            final TypeProjection substituted = this.substitution.get(type);
            final TypeProjection replacement = (substituted != null) ? projectedTypeForConflictedTypeWithUnsafeVariance(type, substituted, typeParameter, originalProjection) : null;
            final Variance originalProjectionKind = originalProjection.getProjectionKind();
            if (replacement == null && FlexibleTypesKt.isFlexible(type) && !TypeCapabilitiesKt.isCustomTypeParameter(type)) {
                final FlexibleType flexibleType = FlexibleTypesKt.asFlexibleType(type);
                final TypeProjection substitutedLower = this.unsafeSubstitute(new TypeProjectionImpl(originalProjectionKind, flexibleType.getLowerBound()), typeParameter, recursionDepth + 1);
                final TypeProjection substitutedUpper = this.unsafeSubstitute(new TypeProjectionImpl(originalProjectionKind, flexibleType.getUpperBound()), typeParameter, recursionDepth + 1);
                final Variance substitutedProjectionKind = substitutedLower.getProjectionKind();
                assert originalProjectionKind == substitutedProjectionKind : "Unexpected substituted projection kind: " + substitutedProjectionKind + "; original: " + originalProjectionKind;
                if (substitutedLower.getType() == flexibleType.getLowerBound() && substitutedUpper.getType() == flexibleType.getUpperBound()) {
                    if (originalProjection == null) {
                        $$$reportNull$$$0(22);
                    }
                    return originalProjection;
                }
                final KotlinType substitutedFlexibleType = KotlinTypeFactory.flexibleType(TypeSubstitutionKt.asSimpleType(substitutedLower.getType()), TypeSubstitutionKt.asSimpleType(substitutedUpper.getType()));
                return new TypeProjectionImpl(substitutedProjectionKind, substitutedFlexibleType);
            }
            else {
                if (KotlinBuiltIns.isNothing(type) || KotlinTypeKt.isError(type)) {
                    if (originalProjection == null) {
                        $$$reportNull$$$0(23);
                    }
                    return originalProjection;
                }
                if (replacement == null) {
                    final TypeProjection substituteCompoundType = this.substituteCompoundType(originalProjection, recursionDepth);
                    if (substituteCompoundType == null) {
                        $$$reportNull$$$0(25);
                    }
                    return substituteCompoundType;
                }
                final VarianceConflictType varianceConflict = conflictType(originalProjectionKind, replacement.getProjectionKind());
                final boolean allowVarianceConflict = CapturedTypeConstructorKt.isCaptured(type);
                if (!allowVarianceConflict) {
                    switch (varianceConflict) {
                        case OUT_IN_IN_POSITION: {
                            throw new SubstitutionException("Out-projection in in-position");
                        }
                        case IN_IN_OUT_POSITION: {
                            return new TypeProjectionImpl(Variance.OUT_VARIANCE, type.getConstructor().getBuiltIns().getNullableAnyType());
                        }
                    }
                }
                final CustomTypeParameter customTypeParameter = TypeCapabilitiesKt.getCustomTypeParameter(type);
                if (replacement.isStarProjection()) {
                    final TypeProjection typeProjection2 = replacement;
                    if (typeProjection2 == null) {
                        $$$reportNull$$$0(24);
                    }
                    return typeProjection2;
                }
                KotlinType substitutedType;
                if (customTypeParameter != null) {
                    substitutedType = customTypeParameter.substitutionResult(replacement.getType());
                }
                else {
                    substitutedType = TypeUtils.makeNullableIfNeeded(replacement.getType(), type.isMarkedNullable());
                }
                if (!type.getAnnotations().isEmpty()) {
                    final Annotations typeAnnotations = filterOutUnsafeVariance(this.substitution.filterAnnotations(type.getAnnotations()));
                    substitutedType = TypeUtilsKt.replaceAnnotations(substitutedType, new CompositeAnnotations(new Annotations[] { substitutedType.getAnnotations(), typeAnnotations }));
                }
                final Variance resultingProjectionKind = (varianceConflict == VarianceConflictType.NO_CONFLICT) ? combine(originalProjectionKind, replacement.getProjectionKind()) : originalProjectionKind;
                return new TypeProjectionImpl(resultingProjectionKind, substitutedType);
            }
        }
    }
    
    @NotNull
    private static TypeProjection projectedTypeForConflictedTypeWithUnsafeVariance(@NotNull final KotlinType originalType, @NotNull final TypeProjection substituted, @Nullable final TypeParameterDescriptor typeParameter, @NotNull final TypeProjection originalProjection) {
        if (originalType == null) {
            $$$reportNull$$$0(26);
        }
        if (substituted == null) {
            $$$reportNull$$$0(27);
        }
        if (originalProjection == null) {
            $$$reportNull$$$0(28);
        }
        if (!originalType.getAnnotations().hasAnnotation(StandardNames.FqNames.unsafeVariance)) {
            if (substituted == null) {
                $$$reportNull$$$0(29);
            }
            return substituted;
        }
        final TypeConstructor constructor = substituted.getType().getConstructor();
        if (!(constructor instanceof NewCapturedTypeConstructor)) {
            if (substituted == null) {
                $$$reportNull$$$0(30);
            }
            return substituted;
        }
        final NewCapturedTypeConstructor capturedType = (NewCapturedTypeConstructor)constructor;
        final TypeProjection capturedTypeProjection = capturedType.getProjection();
        final Variance varianceOfCapturedType = capturedTypeProjection.getProjectionKind();
        final VarianceConflictType conflictWithTopLevelType = conflictType(originalProjection.getProjectionKind(), varianceOfCapturedType);
        if (conflictWithTopLevelType == VarianceConflictType.OUT_IN_IN_POSITION) {
            return new TypeProjectionImpl(capturedTypeProjection.getType());
        }
        if (typeParameter == null) {
            if (substituted == null) {
                $$$reportNull$$$0(31);
            }
            return substituted;
        }
        final VarianceConflictType conflictTypeWithTypeParameter = conflictType(typeParameter.getVariance(), varianceOfCapturedType);
        if (conflictTypeWithTypeParameter == VarianceConflictType.OUT_IN_IN_POSITION) {
            return new TypeProjectionImpl(capturedTypeProjection.getType());
        }
        if (substituted == null) {
            $$$reportNull$$$0(32);
        }
        return substituted;
    }
    
    @NotNull
    private static Annotations filterOutUnsafeVariance(@NotNull final Annotations annotations) {
        if (annotations == null) {
            $$$reportNull$$$0(33);
        }
        if (!annotations.hasAnnotation(StandardNames.FqNames.unsafeVariance)) {
            if (annotations == null) {
                $$$reportNull$$$0(34);
            }
            return annotations;
        }
        return new FilteredAnnotations(annotations, new Function1<FqName, Boolean>() {
            @Override
            public Boolean invoke(@NotNull final FqName name) {
                if (name == null) {
                    $$$reportNull$$$0(0);
                }
                return !name.equals(StandardNames.FqNames.unsafeVariance);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
            }
        });
    }
    
    private TypeProjection substituteCompoundType(final TypeProjection originalProjection, final int recursionDepth) throws SubstitutionException {
        final KotlinType type = originalProjection.getType();
        final Variance projectionKind = originalProjection.getProjectionKind();
        if (type.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) {
            return originalProjection;
        }
        KotlinType substitutedAbbreviation = null;
        final SimpleType abbreviation = SpecialTypesKt.getAbbreviation(type);
        if (abbreviation != null) {
            final TypeSubstitutor substitutorForAbbreviation = this.replaceWithNonApproximatingSubstitution();
            substitutedAbbreviation = substitutorForAbbreviation.substitute(abbreviation, Variance.INVARIANT);
        }
        final List<TypeProjection> substitutedArguments = this.substituteTypeArguments(type.getConstructor().getParameters(), type.getArguments(), recursionDepth);
        KotlinType substitutedType = TypeSubstitutionKt.replace(type, substitutedArguments, this.substitution.filterAnnotations(type.getAnnotations()));
        if (substitutedType instanceof SimpleType && substitutedAbbreviation instanceof SimpleType) {
            substitutedType = SpecialTypesKt.withAbbreviation((SimpleType)substitutedType, (SimpleType)substitutedAbbreviation);
        }
        return new TypeProjectionImpl(projectionKind, substitutedType);
    }
    
    private List<TypeProjection> substituteTypeArguments(final List<TypeParameterDescriptor> typeParameters, final List<TypeProjection> typeArguments, final int recursionDepth) throws SubstitutionException {
        final List<TypeProjection> substitutedArguments = new ArrayList<TypeProjection>(typeParameters.size());
        boolean wereChanges = false;
        for (int i = 0; i < typeParameters.size(); ++i) {
            final TypeParameterDescriptor typeParameter = typeParameters.get(i);
            final TypeProjection typeArgument = typeArguments.get(i);
            TypeProjection substitutedTypeArgument = this.unsafeSubstitute(typeArgument, typeParameter, recursionDepth + 1);
            switch (conflictType(typeParameter.getVariance(), substitutedTypeArgument.getProjectionKind())) {
                case NO_CONFLICT: {
                    if (typeParameter.getVariance() != Variance.INVARIANT && !substitutedTypeArgument.isStarProjection()) {
                        substitutedTypeArgument = new TypeProjectionImpl(Variance.INVARIANT, substitutedTypeArgument.getType());
                        break;
                    }
                    break;
                }
                case OUT_IN_IN_POSITION:
                case IN_IN_OUT_POSITION: {
                    substitutedTypeArgument = TypeUtils.makeStarProjection(typeParameter);
                    break;
                }
            }
            if (substitutedTypeArgument != typeArgument) {
                wereChanges = true;
            }
            substitutedArguments.add(substitutedTypeArgument);
        }
        if (!wereChanges) {
            return typeArguments;
        }
        return substitutedArguments;
    }
    
    @NotNull
    public static Variance combine(@NotNull final Variance typeParameterVariance, @NotNull final TypeProjection typeProjection) {
        if (typeParameterVariance == null) {
            $$$reportNull$$$0(35);
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(36);
        }
        if (typeProjection.isStarProjection()) {
            final Variance out_VARIANCE = Variance.OUT_VARIANCE;
            if (out_VARIANCE == null) {
                $$$reportNull$$$0(37);
            }
            return out_VARIANCE;
        }
        return combine(typeParameterVariance, typeProjection.getProjectionKind());
    }
    
    @NotNull
    public static Variance combine(@NotNull final Variance typeParameterVariance, @NotNull final Variance projectionKind) {
        if (typeParameterVariance == null) {
            $$$reportNull$$$0(38);
        }
        if (projectionKind == null) {
            $$$reportNull$$$0(39);
        }
        if (typeParameterVariance == Variance.INVARIANT) {
            if (projectionKind == null) {
                $$$reportNull$$$0(40);
            }
            return projectionKind;
        }
        if (projectionKind == Variance.INVARIANT) {
            if (typeParameterVariance == null) {
                $$$reportNull$$$0(41);
            }
            return typeParameterVariance;
        }
        if (typeParameterVariance == projectionKind) {
            if (projectionKind == null) {
                $$$reportNull$$$0(42);
            }
            return projectionKind;
        }
        throw new AssertionError((Object)("Variance conflict: type parameter variance '" + typeParameterVariance + "' and projection kind '" + projectionKind + "' cannot be combined"));
    }
    
    private static VarianceConflictType conflictType(final Variance position, final Variance argument) {
        if (position == Variance.IN_VARIANCE && argument == Variance.OUT_VARIANCE) {
            return VarianceConflictType.OUT_IN_IN_POSITION;
        }
        if (position == Variance.OUT_VARIANCE && argument == Variance.IN_VARIANCE) {
            return VarianceConflictType.IN_IN_OUT_POSITION;
        }
        return VarianceConflictType.NO_CONFLICT;
    }
    
    private static void assertRecursionDepth(final int recursionDepth, final TypeProjection projection, final TypeSubstitution substitution) {
        if (recursionDepth > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + safeToString(projection) + "; substitution: " + safeToString(substitution));
        }
    }
    
    private static String safeToString(final Object o) {
        try {
            return o.toString();
        }
        catch (final Throwable e) {
            if (ExceptionUtilsKt.isProcessCanceledException(e)) {
                throw (RuntimeException)e;
            }
            return "[Exception while computing toString(): " + e + "]";
        }
    }
    
    static {
        EMPTY = create(TypeSubstitution.EMPTY);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 1,  2,  8,  11,  12,  13,  19,  20,  21,  
                 22,  23,  24,  25,  29,  30,  31,  32,  
                 34,  37,  40,  41,  42 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "substitution";
                break;
            }
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            }
            case 3: {
                args[0] = "first";
                break;
            }
            case 4: {
                args[0] = "second";
                break;
            }
            case 5: {
                args[0] = "substitutionContext";
                break;
            }
            case 6: {
                args[0] = "context";
                break;
            }
            case 9:
            case 14: {
                args[0] = "type";
                break;
            }
            case 10:
            case 15: {
                args[0] = "howThisTypeIsUsed";
                break;
            }
            case 16:
            case 17:
            case 36: {
                args[0] = "typeProjection";
                break;
            }
            case 18:
            case 28: {
                args[0] = "originalProjection";
                break;
            }
            case 26: {
                args[0] = "originalType";
                break;
            }
            case 27: {
                args[0] = "substituted";
                break;
            }
            case 33: {
                args[0] = "annotations";
                break;
            }
            case 35:
            case 38: {
                args[0] = "typeParameterVariance";
                break;
            }
            case 39: {
                args[0] = "projectionKind";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            }
            case 1: {
                args[1] = "replaceWithNonApproximatingSubstitution";
                break;
            }
            case 2: {
                args[1] = "replaceWithContravariantApproximatingSubstitution";
                break;
            }
            case 8: {
                args[1] = "getSubstitution";
                break;
            }
            case 11:
            case 12:
            case 13: {
                args[1] = "safeSubstitute";
                break;
            }
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25: {
                args[1] = "unsafeSubstitute";
                break;
            }
            case 29:
            case 30:
            case 31:
            case 32: {
                args[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            }
            case 34: {
                args[1] = "filterOutUnsafeVariance";
                break;
            }
            case 37:
            case 40:
            case 41:
            case 42: {
                args[1] = "combine";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "create";
                break;
            }
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42: {
                break;
            }
            case 3:
            case 4: {
                args[2] = "createChainedSubstitutor";
                break;
            }
            case 7: {
                args[2] = "<init>";
                break;
            }
            case 9:
            case 10: {
                args[2] = "safeSubstitute";
                break;
            }
            case 14:
            case 15:
            case 16: {
                args[2] = "substitute";
                break;
            }
            case 17: {
                args[2] = "substituteWithoutApproximation";
                break;
            }
            case 18: {
                args[2] = "unsafeSubstitute";
                break;
            }
            case 26:
            case 27:
            case 28: {
                args[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            }
            case 33: {
                args[2] = "filterOutUnsafeVariance";
                break;
            }
            case 35:
            case 36:
            case 38:
            case 39: {
                args[2] = "combine";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  2,  8,  11,  12,  13,  19,  20,  21,  
                 22,  23,  24,  25,  29,  30,  31,  32,  
                 34,  37,  40,  41,  42 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 1,  2,  8,  11,  12,  13,  19,  20,  21,  
                 22,  23,  24,  25,  29,  30,  31,  32,  
                 34,  37,  40,  41,  42 -> new IllegalStateException(format2);
        };
    }
    
    private static final class SubstitutionException extends Exception
    {
        public SubstitutionException(final String message) {
            super(message);
        }
    }
    
    private enum VarianceConflictType
    {
        NO_CONFLICT, 
        IN_IN_OUT_POSITION, 
        OUT_IN_IN_POSITION;
    }
}
