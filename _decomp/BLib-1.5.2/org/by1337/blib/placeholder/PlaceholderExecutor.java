// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.placeholder;

import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;

@FunctionalInterface
@Deprecated(forRemoval = true, since = "1.0.7.1-beta")
public interface PlaceholderExecutor
{
    @Nullable
    String run(@Nullable final Player p0);
}
