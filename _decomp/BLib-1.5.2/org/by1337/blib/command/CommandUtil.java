// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.world.BLocation;
import org.jetbrains.annotations.NotNull;

public interface CommandUtil
{
    void summon(@NotNull final String p0, @NotNull final BLocation p1, @Nullable final String p2);
    
    void tellRaw(@NotNull final String p0, @NotNull final Player p1);
}
