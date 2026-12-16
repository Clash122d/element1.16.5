// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.hologram;

import java.util.Collections;
import me.filoghost.holographicdisplays.api.Position;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import me.filoghost.holographicdisplays.api.HolographicDisplaysAPI;

public class InternalHologramManager
{
    private final HolographicDisplaysAPI api;
    private final List<InternalHologram> holograms;
    
    public InternalHologramManager(final HolographicDisplaysAPI api) {
        this.api = api;
        this.holograms = new ArrayList<InternalHologram>();
    }
    
    @Nullable
    public InternalHologram getHologramByName(final String name) {
        for (final InternalHologram hologram : this.holograms) {
            if (hologram.getName().equalsIgnoreCase(name)) {
                return hologram;
            }
        }
        return null;
    }
    
    public InternalHologram createHologram(final String name, final Position position) {
        if (this.getHologramByName(name) != null) {
            throw new IllegalStateException("hologram named \"" + name + "\" already exists");
        }
        final InternalHologram hologram = new InternalHologram(this.api, name, position);
        this.holograms.add(hologram);
        return hologram;
    }
    
    public List<InternalHologram> getHolograms() {
        return Collections.unmodifiableList((List<? extends InternalHologram>)this.holograms);
    }
    
    public void deleteHologram(final InternalHologram hologram) {
        this.holograms.remove(hologram);
        hologram.delete();
    }
    
    public void deleteHolograms() {
        for (final InternalHologram hologram : this.holograms) {
            hologram.delete();
        }
        this.holograms.clear();
    }
}
