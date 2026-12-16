// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.npc;

import javax.annotation.Nonnull;
import org.bukkit.Location;
import me.lucko.helper.terminable.Terminable;

public interface NpcFactory extends Terminable
{
    @Nonnull
    @Deprecated
    Npc spawnNpc(@Nonnull final Location p0, @Nonnull final String p1, @Nonnull final String p2);
    
    @Nonnull
    Npc spawnNpc(@Nonnull final Location p0, @Nonnull final String p1, @Nonnull final String p2, @Nonnull final String p3);
    
    void close();
}
