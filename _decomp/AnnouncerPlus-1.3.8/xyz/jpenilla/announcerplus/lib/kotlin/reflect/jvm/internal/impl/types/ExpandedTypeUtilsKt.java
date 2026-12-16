// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import java.util.HashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import org.jetbrains.annotations.NotNull;

public final class ExpandedTypeUtilsKt
{
    @Nullable
    public static final KotlinTypeMarker computeExpandedTypeForInlineClass(@NotNull final TypeSystemCommonBackendContext $this$computeExpandedTypeForInlineClass, @NotNull final KotlinTypeMarker inlineClassType) {
        Intrinsics.checkNotNullParameter($this$computeExpandedTypeForInlineClass, "<this>");
        Intrinsics.checkNotNullParameter(inlineClassType, "inlineClassType");
        return computeExpandedTypeInner($this$computeExpandedTypeForInlineClass, inlineClassType, new HashSet<TypeConstructorMarker>());
    }
    
    private static final KotlinTypeMarker computeExpandedTypeInner(final TypeSystemCommonBackendContext $this$computeExpandedTypeInner, final KotlinTypeMarker kotlinType, final HashSet<TypeConstructorMarker> visitedClassifiers) {
        final TypeConstructorMarker classifier = $this$computeExpandedTypeInner.typeConstructor(kotlinType);
        if (!visitedClassifiers.add(classifier)) {
            return null;
        }
        final TypeParameterMarker typeParameter = $this$computeExpandedTypeInner.getTypeParameterClassifier(classifier);
        KotlinTypeMarker kotlinTypeMarker;
        if (typeParameter != null) {
            final KotlinTypeMarker upperBound = $this$computeExpandedTypeInner.getRepresentativeUpperBound(typeParameter);
            final KotlinTypeMarker computeExpandedTypeInner = computeExpandedTypeInner($this$computeExpandedTypeInner, upperBound, visitedClassifiers);
            if (computeExpandedTypeInner != null) {
                final KotlinTypeMarker expandedUpperBound = computeExpandedTypeInner;
                final int n = 0;
                final boolean upperBoundIsPrimitiveOrInlineClass = $this$computeExpandedTypeInner.isInlineClass($this$computeExpandedTypeInner.typeConstructor(upperBound)) || (upperBound instanceof SimpleTypeMarker && $this$computeExpandedTypeInner.isPrimitiveType((SimpleTypeMarker)upperBound));
                kotlinTypeMarker = ((expandedUpperBound instanceof SimpleTypeMarker && $this$computeExpandedTypeInner.isPrimitiveType((SimpleTypeMarker)expandedUpperBound) && $this$computeExpandedTypeInner.isNullableType(kotlinType) && upperBoundIsPrimitiveOrInlineClass) ? $this$computeExpandedTypeInner.makeNullable(upperBound) : (($this$computeExpandedTypeInner.isNullableType(expandedUpperBound) || !$this$computeExpandedTypeInner.isMarkedNullable(kotlinType)) ? expandedUpperBound : $this$computeExpandedTypeInner.makeNullable(expandedUpperBound)));
            }
            else {
                kotlinTypeMarker = null;
            }
        }
        else if ($this$computeExpandedTypeInner.isInlineClass(classifier)) {
            final KotlinTypeMarker unsubstitutedUnderlyingType = $this$computeExpandedTypeInner.getUnsubstitutedUnderlyingType(kotlinType);
            if (unsubstitutedUnderlyingType == null) {
                return null;
            }
            final KotlinTypeMarker underlyingType = unsubstitutedUnderlyingType;
            final KotlinTypeMarker computeExpandedTypeInner2 = computeExpandedTypeInner($this$computeExpandedTypeInner, underlyingType, visitedClassifiers);
            if (computeExpandedTypeInner2 == null) {
                return null;
            }
            final KotlinTypeMarker expandedUnderlyingType = computeExpandedTypeInner2;
            kotlinTypeMarker = ($this$computeExpandedTypeInner.isNullableType(kotlinType) ? ($this$computeExpandedTypeInner.isNullableType(expandedUnderlyingType) ? kotlinType : ((expandedUnderlyingType instanceof SimpleTypeMarker && $this$computeExpandedTypeInner.isPrimitiveType((SimpleTypeMarker)expandedUnderlyingType)) ? kotlinType : $this$computeExpandedTypeInner.makeNullable(expandedUnderlyingType))) : expandedUnderlyingType);
        }
        else {
            kotlinTypeMarker = kotlinType;
        }
        return kotlinTypeMarker;
    }
}
