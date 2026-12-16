// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;

public final class RawProjectionComputer extends ErasureProjectionComputer
{
    @NotNull
    @Override
    public TypeProjection computeProjection(@NotNull final TypeParameterDescriptor parameter, @NotNull final ErasureTypeAttributes typeAttr, @NotNull final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, @NotNull final KotlinType erasedUpperBound) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        Intrinsics.checkNotNullParameter(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.checkNotNullParameter(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof JavaTypeAttributes)) {
            return super.computeProjection(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        final JavaTypeAttributes newTypeAttr = (JavaTypeAttributes)(((JavaTypeAttributes)typeAttr).isRaw() ? typeAttr : ((JavaTypeAttributes)typeAttr).withFlexibility(JavaTypeFlexibility.INFLEXIBLE));
        return switch (WhenMappings.$EnumSwitchMapping$0[newTypeAttr.getFlexibility().ordinal()]) {
            case 1 -> new TypeProjectionImpl(Variance.INVARIANT, erasedUpperBound);
            case 2,  3 -> {
                if (!parameter.getVariance().getAllowsOutPosition()) {
                    yield new TypeProjectionImpl(Variance.INVARIANT, DescriptorUtilsKt.getBuiltIns(parameter).getNothingType());
                }
                final List<TypeParameterDescriptor> parameters = erasedUpperBound.getConstructor().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                if (!parameters.isEmpty()) {
                    yield new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound);
                }
                final TypeProjection starProjection = TypeUtils.makeStarProjection(parameter, newTypeAttr);
                Intrinsics.checkNotNull(starProjection);
                yield starProjection;
            }
            default -> throw new NoWhenBranchMatchedException();
        };
    }
}
