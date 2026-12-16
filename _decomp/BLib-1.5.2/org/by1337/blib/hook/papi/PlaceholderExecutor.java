// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.hook.papi;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;

@FunctionalInterface
public interface PlaceholderExecutor
{
    @Nullable
    String run(@Nullable final Player p0, @NotNull final String[] p1);
}
