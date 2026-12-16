// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.npc;

import org.bukkit.Location;
import javax.annotation.Nonnull;
import me.lucko.helper.metadata.MetadataMap;
import javax.annotation.Nullable;
import org.bukkit.entity.Player;
import java.util.function.Consumer;

public interface Npc
{
    void setClickCallback(@Nullable final Consumer<Player> p0);
    
    @Nonnull
    MetadataMap getMeta();
    
    @Deprecated
    void setSkin(@Nonnull final String p0);
    
    void setSkin(@Nonnull final String p0, @Nonnull final String p1);
    
    void setName(@Nonnull final String p0);
    
    void setShowNametag(final boolean p0);
    
    @Nonnull
    Location getInitialSpawn();
}
