// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.placeholder;

import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;

@FunctionalInterface
public interface PlaceholderExecutor
{
    @Nullable
    String run(@Nullable final Player player);
}
