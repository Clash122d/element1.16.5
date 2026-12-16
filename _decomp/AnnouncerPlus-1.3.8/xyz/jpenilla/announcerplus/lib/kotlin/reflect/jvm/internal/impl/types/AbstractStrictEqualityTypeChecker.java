// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import org.jetbrains.annotations.NotNull;

public final class AbstractStrictEqualityTypeChecker
{
    @NotNull
    public static final AbstractStrictEqualityTypeChecker INSTANCE;
    
    private AbstractStrictEqualityTypeChecker() {
    }
    
    public final boolean strictEqualTypes(@NotNull final TypeSystemContext context, @NotNull final KotlinTypeMarker a, @NotNull final KotlinTypeMarker b) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return this.strictEqualTypesInternal(context, a, b);
    }
    
    private final boolean strictEqualTypesInternal(final TypeSystemContext $this$strictEqualTypesInternal, final KotlinTypeMarker a, final KotlinTypeMarker b) {
        if (a == b) {
            return true;
        }
        final SimpleTypeMarker simpleA = $this$strictEqualTypesInternal.asSimpleType(a);
        final SimpleTypeMarker simpleB = $this$strictEqualTypesInternal.asSimpleType(b);
        if (simpleA != null && simpleB != null) {
            return this.strictEqualSimpleTypes($this$strictEqualTypesInternal, simpleA, simpleB);
        }
        final FlexibleTypeMarker flexibleA = $this$strictEqualTypesInternal.asFlexibleType(a);
        final FlexibleTypeMarker flexibleB = $this$strictEqualTypesInternal.asFlexibleType(b);
        return flexibleA != null && flexibleB != null && this.strictEqualSimpleTypes($this$strictEqualTypesInternal, $this$strictEqualTypesInternal.lowerBound(flexibleA), $this$strictEqualTypesInternal.lowerBound(flexibleB)) && this.strictEqualSimpleTypes($this$strictEqualTypesInternal, $this$strictEqualTypesInternal.upperBound(flexibleA), $this$strictEqualTypesInternal.upperBound(flexibleB));
    }
    
    private final boolean strictEqualSimpleTypes(final TypeSystemContext $this$strictEqualSimpleTypes, final SimpleTypeMarker a, final SimpleTypeMarker b) {
        if ($this$strictEqualSimpleTypes.argumentsCount(a) != $this$strictEqualSimpleTypes.argumentsCount(b) || $this$strictEqualSimpleTypes.isMarkedNullable(a) != $this$strictEqualSimpleTypes.isMarkedNullable(b) || $this$strictEqualSimpleTypes.asDefinitelyNotNullType(a) == null != ($this$strictEqualSimpleTypes.asDefinitelyNotNullType(b) == null) || !$this$strictEqualSimpleTypes.areEqualTypeConstructors($this$strictEqualSimpleTypes.typeConstructor(a), $this$strictEqualSimpleTypes.typeConstructor(b))) {
            return false;
        }
        if ($this$strictEqualSimpleTypes.identicalArguments(a, b)) {
            return true;
        }
        for (int i = 0; i < $this$strictEqualSimpleTypes.argumentsCount(a); ++i) {
            final TypeArgumentMarker aArg = $this$strictEqualSimpleTypes.getArgument(a, i);
            final TypeArgumentMarker bArg = $this$strictEqualSimpleTypes.getArgument(b, i);
            if ($this$strictEqualSimpleTypes.isStarProjection(aArg) != $this$strictEqualSimpleTypes.isStarProjection(bArg)) {
                return false;
            }
            if (!$this$strictEqualSimpleTypes.isStarProjection(aArg)) {
                if ($this$strictEqualSimpleTypes.getVariance(aArg) != $this$strictEqualSimpleTypes.getVariance(bArg)) {
                    return false;
                }
                if (!this.strictEqualTypesInternal($this$strictEqualSimpleTypes, $this$strictEqualSimpleTypes.getType(aArg), $this$strictEqualSimpleTypes.getType(bArg))) {
                    return false;
                }
            }
        }
        return true;
    }
    
    static {
        INSTANCE = new AbstractStrictEqualityTypeChecker();
    }
}
