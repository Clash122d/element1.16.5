// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;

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
                TypeProjection typeProjection2;
                if (!parameter.getVariance().getAllowsOutPosition()) {
                    typeProjection2 = new TypeProjectionImpl(Variance.INVARIANT, DescriptorUtilsKt.getBuiltIns(parameter).getNothingType());
                }
                else {
                    final List<TypeParameterDescriptor> parameters = erasedUpperBound.getConstructor().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                    typeProjection2 = (parameters.isEmpty() ? TypeUtils.makeStarProjection(parameter, newTypeAttr) : new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound));
                }
                final TypeProjection object = typeProjection2;
                Intrinsics.checkNotNull(object);
                yield object;
            }
            default -> throw new NoWhenBranchMatchedException();
        };
    }
}
