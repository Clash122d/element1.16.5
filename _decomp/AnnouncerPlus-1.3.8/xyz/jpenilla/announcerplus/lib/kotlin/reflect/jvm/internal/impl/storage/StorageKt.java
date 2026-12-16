// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class StorageKt
{
    @NotNull
    public static final <T> T getValue(@NotNull final NotNullLazyValue<? extends T> $this$getValue, @Nullable final Object _this, @NotNull final KProperty<?> p) {
        Intrinsics.checkNotNullParameter($this$getValue, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        return $this$getValue.invoke();
    }
    
    @Nullable
    public static final <T> T getValue(@NotNull final NullableLazyValue<? extends T> $this$getValue, @Nullable final Object _this, @NotNull final KProperty<?> p) {
        Intrinsics.checkNotNullParameter($this$getValue, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        return $this$getValue.invoke();
    }
}
