// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class KotlinTypeKt
{
    public static final boolean isNullable(@NotNull final KotlinType $this$isNullable) {
        Intrinsics.checkNotNullParameter($this$isNullable, "<this>");
        return TypeUtils.isNullableType($this$isNullable);
    }
    
    public static final boolean isError(@NotNull final KotlinType $this$isError) {
        Intrinsics.checkNotNullParameter($this$isError, "<this>");
        final UnwrappedType unwrapped = $this$isError.unwrap();
        final int n = 0;
        return unwrapped instanceof ErrorType || (unwrapped instanceof FlexibleType && ((FlexibleType)unwrapped).getDelegate() instanceof ErrorType);
    }
}
