// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class TypeComponentPositionKt
{
    public static final boolean shouldEnhance(@NotNull final TypeComponentPosition $this$shouldEnhance) {
        Intrinsics.checkNotNullParameter($this$shouldEnhance, "<this>");
        return $this$shouldEnhance != TypeComponentPosition.INFLEXIBLE;
    }
}
