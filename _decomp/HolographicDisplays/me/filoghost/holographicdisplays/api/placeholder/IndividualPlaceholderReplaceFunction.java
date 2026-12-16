// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.placeholder;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

@FunctionalInterface
public interface IndividualPlaceholderReplaceFunction
{
    @Nullable
    String getReplacement(@NotNull final Player p0, @Nullable final String p1);
}
