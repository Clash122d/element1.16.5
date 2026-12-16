// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.hologram;

import org.bukkit.entity.Player;
import java.util.function.Consumer;
import me.lucko.helper.serialize.Position;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import org.bukkit.entity.ArmorStand;
import java.util.Collection;
import me.lucko.helper.terminable.Terminable;

public interface BaseHologram extends Terminable
{
    void spawn();
    
    void despawn();
    
    boolean isSpawned();
    
    @Nonnull
    Collection<ArmorStand> getArmorStands();
    
    @Nullable
    ArmorStand getArmorStand(final int p0);
    
    void updatePosition(@Nonnull final Position p0);
    
    void setClickCallback(@Nullable final Consumer<Player> p0);
}
