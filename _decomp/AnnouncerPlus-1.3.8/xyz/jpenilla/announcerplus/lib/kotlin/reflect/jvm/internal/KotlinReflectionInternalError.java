// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0002j\u0002`\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Error;", "Ljava/lang/Error;", "message", "", "<init>", "(Ljava/lang/String;)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
public final class KotlinReflectionInternalError extends Error
{
    public KotlinReflectionInternalError(@NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super(message);
    }
}
