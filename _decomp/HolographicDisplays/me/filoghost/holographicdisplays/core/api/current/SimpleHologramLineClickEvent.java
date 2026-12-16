// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.api.hologram.line.HologramLineClickEvent;

class SimpleHologramLineClickEvent implements HologramLineClickEvent
{
    private final Player player;
    
    SimpleHologramLineClickEvent(final Player player) {
        this.player = player;
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public String toString() {
        return "HologramLineClickEvent{player=" + this.player + "}";
    }
}
