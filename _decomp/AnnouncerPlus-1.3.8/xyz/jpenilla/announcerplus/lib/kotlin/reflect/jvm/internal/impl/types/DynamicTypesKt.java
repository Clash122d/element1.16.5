// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class DynamicTypesKt
{
    public static final boolean isDynamic(@NotNull final KotlinType $this$isDynamic) {
        Intrinsics.checkNotNullParameter($this$isDynamic, "<this>");
        return $this$isDynamic.unwrap() instanceof DynamicType;
    }
}
