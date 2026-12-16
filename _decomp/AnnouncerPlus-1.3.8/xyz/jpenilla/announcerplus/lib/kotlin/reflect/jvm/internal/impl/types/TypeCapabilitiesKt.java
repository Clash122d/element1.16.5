// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class TypeCapabilitiesKt
{
    public static final boolean isCustomTypeParameter(@NotNull final KotlinType $this$isCustomTypeParameter) {
        Intrinsics.checkNotNullParameter($this$isCustomTypeParameter, "<this>");
        final UnwrappedType unwrap = $this$isCustomTypeParameter.unwrap();
        final CustomTypeParameter customTypeParameter = (unwrap instanceof CustomTypeParameter) ? unwrap : null;
        return customTypeParameter != null && customTypeParameter.isTypeParameter();
    }
    
    @Nullable
    public static final CustomTypeParameter getCustomTypeParameter(@NotNull final KotlinType $this$getCustomTypeParameter) {
        Intrinsics.checkNotNullParameter($this$getCustomTypeParameter, "<this>");
        final UnwrappedType unwrap = $this$getCustomTypeParameter.unwrap();
        final CustomTypeParameter customTypeParameter = (unwrap instanceof CustomTypeParameter) ? unwrap : null;
        CustomTypeParameter customTypeParameter2;
        if (customTypeParameter != null) {
            final CustomTypeParameter it = customTypeParameter;
            final int n = 0;
            customTypeParameter2 = (it.isTypeParameter() ? it : null);
        }
        else {
            customTypeParameter2 = null;
        }
        return customTypeParameter2;
    }
}
