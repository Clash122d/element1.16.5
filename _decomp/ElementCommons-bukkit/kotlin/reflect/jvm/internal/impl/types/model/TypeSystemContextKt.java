// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class TypeSystemContextKt
{
    @NotNull
    public static final TypeVariance convertVariance(@NotNull final Variance $this$convertVariance) {
        Intrinsics.checkNotNullParameter($this$convertVariance, "<this>");
        return switch (WhenMappings.$EnumSwitchMapping$0[$this$convertVariance.ordinal()]) {
            case 1 -> TypeVariance.INV;
            case 2 -> TypeVariance.IN;
            case 3 -> TypeVariance.OUT;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
}
