// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ExceptionUtilsKt
{
    @NotNull
    public static final RuntimeException rethrow(@NotNull final Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        throw e;
    }
    
    public static final boolean isProcessCanceledException(@NotNull final Throwable $this$isProcessCanceledException) {
        Intrinsics.checkNotNullParameter($this$isProcessCanceledException, "<this>");
        Class superclass;
        for (Class klass = $this$isProcessCanceledException.getClass(); !Intrinsics.areEqual(klass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException"); klass = superclass) {
            superclass = klass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }
}
