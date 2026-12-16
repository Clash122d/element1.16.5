// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.hologram.individual;

import org.bukkit.entity.Player;
import java.util.Set;
import me.lucko.helper.Services;
import java.util.List;
import javax.annotation.Nonnull;
import me.lucko.helper.serialize.Position;
import me.lucko.helper.hologram.BaseHologram;

public interface IndividualHologram extends BaseHologram
{
    @Nonnull
    default IndividualHologram create(@Nonnull final Position position, @Nonnull final List<HologramLine> lines) {
        return Services.load(IndividualHologramFactory.class).newHologram(position, lines);
    }
    
    void updateLines(@Nonnull final List<HologramLine> p0);
    
    @Nonnull
    Set<Player> getViewers();
    
    void addViewer(@Nonnull final Player p0);
    
    void removeViewer(@Nonnull final Player p0);
    
    default boolean hasViewers() {
        return this.getViewers().size() > 0;
    }
}
