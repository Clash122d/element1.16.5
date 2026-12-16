// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.v2;

import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.base.ImmutablePosition;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;
import me.filoghost.holographicdisplays.core.base.BaseHologramManager;

public class V2HologramManager extends BaseHologramManager<V2Hologram>
{
    private final LineTrackerManager lineTrackerManager;
    
    public V2HologramManager(final LineTrackerManager lineTrackerManager) {
        this.lineTrackerManager = lineTrackerManager;
    }
    
    V2Hologram createHologram(final ImmutablePosition position, final Plugin plugin) {
        final V2Hologram hologram = new V2Hologram(position, plugin, this.lineTrackerManager, this);
        super.addHologram(hologram);
        return hologram;
    }
}
