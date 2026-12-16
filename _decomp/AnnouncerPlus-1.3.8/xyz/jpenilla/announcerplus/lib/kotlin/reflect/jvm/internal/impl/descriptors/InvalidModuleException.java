// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class InvalidModuleException extends IllegalStateException
{
    public InvalidModuleException(@NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super(message);
    }
}
