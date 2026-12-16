// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.api.hologram.Hologram;
import java.util.Collection;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.base.ImmutablePosition;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;
import me.filoghost.holographicdisplays.core.base.BaseHologramManager;

public class APIHologramManager extends BaseHologramManager<APIHologram>
{
    private final LineTrackerManager lineTrackerManager;
    
    public APIHologramManager(final LineTrackerManager lineTrackerManager) {
        this.lineTrackerManager = lineTrackerManager;
    }
    
    public APIHologram createHologram(final ImmutablePosition position, final Plugin plugin) {
        final APIHologram hologram = new APIHologram(position, plugin, this, this.lineTrackerManager);
        super.addHologram(hologram);
        return hologram;
    }
    
    Collection<Hologram> getHologramsByPlugin(final Plugin plugin) {
        final List<Hologram> ownedHolograms = new ArrayList<Hologram>();
        for (final APIHologram hologram : this.getHolograms()) {
            if (hologram.getCreatorPlugin().equals(plugin)) {
                ownedHolograms.add(hologram);
            }
        }
        return (Collection<Hologram>)Collections.unmodifiableList((List<?>)ownedHolograms);
    }
}
