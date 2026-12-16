// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

@Deprecated
public interface AsyncCatcher
{
    default void catchOp(@NotNull final String identifier) {
        if (!Bukkit.isPrimaryThread()) {
            throw new IllegalStateException("Asynchronous " + identifier);
        }
    }
}
