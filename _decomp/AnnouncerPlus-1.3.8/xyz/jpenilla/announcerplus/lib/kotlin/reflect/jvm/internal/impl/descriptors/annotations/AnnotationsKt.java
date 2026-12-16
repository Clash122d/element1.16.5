// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class AnnotationsKt
{
    @NotNull
    public static final Annotations composeAnnotations(@NotNull final Annotations first, @NotNull final Annotations second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return first.isEmpty() ? second : (second.isEmpty() ? first : new CompositeAnnotations(new Annotations[] { first, second }));
    }
}
