// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import org.bukkit.Chunk;
import org.bukkit.World;
import java.util.Iterator;
import java.util.function.Predicate;
import me.filoghost.holographicdisplays.core.CorePreconditions;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseHologramManager<H extends BaseHologram>
{
    private final List<H> holograms;
    private final List<H> unmodifiableHologramsView;
    
    public BaseHologramManager() {
        this.holograms = new ArrayList<H>();
        this.unmodifiableHologramsView = Collections.unmodifiableList((List<? extends H>)this.holograms);
    }
    
    protected void addHologram(final H hologram) {
        CorePreconditions.checkMainThread();
        this.holograms.add(hologram);
    }
    
    public List<H> getHolograms() {
        return this.unmodifiableHologramsView;
    }
    
    public void deleteHologram(final H hologram) {
        CorePreconditions.checkMainThread();
        hologram.setDeleted();
        this.holograms.remove(hologram);
    }
    
    public void deleteHologramsIf(final Predicate<H> condition) {
        CorePreconditions.checkMainThread();
        final Iterator<H> iterator = this.holograms.iterator();
        while (iterator.hasNext()) {
            final H hologram = iterator.next();
            if (condition.test(hologram)) {
                iterator.remove();
                hologram.setDeleted();
            }
        }
    }
    
    public void deleteHolograms() {
        CorePreconditions.checkMainThread();
        final Iterator<H> iterator = this.holograms.iterator();
        while (iterator.hasNext()) {
            final H hologram = iterator.next();
            iterator.remove();
            hologram.setDeleted();
        }
    }
    
    public void onWorldLoad(final World world) {
        for (final H hologram : this.holograms) {
            hologram.onWorldLoad(world);
        }
    }
    
    public void onWorldUnload(final World world) {
        for (final H hologram : this.holograms) {
            hologram.onWorldUnload(world);
        }
    }
    
    public void onChunkLoad(final Chunk chunk) {
        for (final H hologram : this.holograms) {
            hologram.onChunkLoad(chunk);
        }
    }
    
    public void onChunkUnload(final Chunk chunk) {
        for (final H hologram : this.holograms) {
            hologram.onChunkUnload(chunk);
        }
    }
}
