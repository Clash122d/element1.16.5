// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ReflectJavaClassFinderKt
{
    @Nullable
    public static final Class<?> tryLoadClass(@NotNull final ClassLoader $this$tryLoadClass, @NotNull final String fqName) {
        Intrinsics.checkNotNullParameter($this$tryLoadClass, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Class<?> forName;
        try {
            forName = Class.forName(fqName, false, $this$tryLoadClass);
        }
        catch (final ClassNotFoundException e) {
            forName = null;
        }
        return forName;
    }
}
