// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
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
        final RigidTypeMarker simpleA = $this$strictEqualTypesInternal.asRigidType(a);
        final RigidTypeMarker simpleB = $this$strictEqualTypesInternal.asRigidType(b);
        if (simpleA != null && simpleB != null) {
            return this.strictEqualRigidTypes($this$strictEqualTypesInternal, simpleA, simpleB);
        }
        final FlexibleTypeMarker flexibleA = $this$strictEqualTypesInternal.asFlexibleType(a);
        final FlexibleTypeMarker flexibleB = $this$strictEqualTypesInternal.asFlexibleType(b);
        return flexibleA != null && flexibleB != null && this.strictEqualRigidTypes($this$strictEqualTypesInternal, $this$strictEqualTypesInternal.lowerBound(flexibleA), $this$strictEqualTypesInternal.lowerBound(flexibleB)) && this.strictEqualRigidTypes($this$strictEqualTypesInternal, $this$strictEqualTypesInternal.upperBound(flexibleA), $this$strictEqualTypesInternal.upperBound(flexibleB));
    }
    
    private final boolean strictEqualRigidTypes(final TypeSystemContext $this$strictEqualRigidTypes, final RigidTypeMarker a, final RigidTypeMarker b) {
        if ($this$strictEqualRigidTypes.argumentsCount(a) != $this$strictEqualRigidTypes.argumentsCount(b) || $this$strictEqualRigidTypes.isMarkedNullable(a) != $this$strictEqualRigidTypes.isMarkedNullable(b) || $this$strictEqualRigidTypes.isDefinitelyNotNullType(a) != $this$strictEqualRigidTypes.isDefinitelyNotNullType(b) || !$this$strictEqualRigidTypes.areEqualTypeConstructors($this$strictEqualRigidTypes.typeConstructor(a), $this$strictEqualRigidTypes.typeConstructor(b))) {
            return false;
        }
        if ($this$strictEqualRigidTypes.identicalArguments(a, b)) {
            return true;
        }
        for (int i = 0; i < $this$strictEqualRigidTypes.argumentsCount(a); ++i) {
            final TypeArgumentMarker aArg = $this$strictEqualRigidTypes.getArgument(a, i);
            final TypeArgumentMarker bArg = $this$strictEqualRigidTypes.getArgument(b, i);
            if ($this$strictEqualRigidTypes.isStarProjection(aArg) != $this$strictEqualRigidTypes.isStarProjection(bArg)) {
                return false;
            }
            if (!$this$strictEqualRigidTypes.isStarProjection(aArg)) {
                if ($this$strictEqualRigidTypes.getVariance(aArg) != $this$strictEqualRigidTypes.getVariance(bArg)) {
                    return false;
                }
                final KotlinTypeMarker type = $this$strictEqualRigidTypes.getType(aArg);
                Intrinsics.checkNotNull(type);
                final KotlinTypeMarker type2 = $this$strictEqualRigidTypes.getType(bArg);
                Intrinsics.checkNotNull(type2);
                if (!this.strictEqualTypesInternal($this$strictEqualRigidTypes, type, type2)) {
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
