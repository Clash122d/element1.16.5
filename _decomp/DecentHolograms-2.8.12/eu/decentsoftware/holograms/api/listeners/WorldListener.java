// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.listeners;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import eu.decentsoftware.holograms.api.utils.exception.LocationParseException;
import eu.decentsoftware.holograms.api.utils.Log;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.World;
import eu.decentsoftware.holograms.api.utils.scheduler.S;
import eu.decentsoftware.holograms.api.holograms.DisableCause;
import eu.decentsoftware.holograms.api.holograms.objects.HologramObject;
import org.bukkit.event.world.WorldUnloadEvent;
import eu.decentsoftware.holograms.api.holograms.HologramManager;
import org.bukkit.event.Listener;

public class WorldListener implements Listener
{
    private final HologramManager hologramManager;
    
    public WorldListener(final HologramManager hologramManager) {
        this.hologramManager = hologramManager;
    }
    
    @EventHandler
    public void onWorldUnload(final WorldUnloadEvent event) {
        final World world = event.getWorld();
        S.async(() -> this.hologramManager.getHolograms().stream().filter(HologramObject::isEnabled).filter(hologram -> hologram.getLocation().getWorld().equals((Object)world)).forEach(hologram -> hologram.disable(DisableCause.WORLD_UNLOAD)));
    }
    
    @EventHandler
    public void onWorldLoad(final WorldLoadEvent event) {
        final World world = event.getWorld();
        S.async(() -> {
            final Set<String> hologramsToLoad = this.getHologramsToLoadByWorld(world);
            if (!hologramsToLoad.isEmpty()) {
                hologramsToLoad.forEach(fileName -> {
                    try {
                        final Hologram hologram = Hologram.fromFile(fileName);
                        if (hologram.isEnabled()) {
                            hologram.showAll();
                            hologram.realignLines();
                            this.hologramManager.registerHologram(hologram);
                        }
                    }
                    catch (final LocationParseException ignored) {
                        Log.warn("Failed to load hologram from file: " + fileName);
                    }
                    return;
                });
            }
            this.hologramManager.getHolograms().stream().filter(hologram -> !hologram.isEnabled()).filter(hologram -> hologram.getLocation().getWorld().equals((Object)world)).filter(hologram -> hologram.getDisableCause().equals(DisableCause.WORLD_UNLOAD)).forEach(Hologram::enable);
        });
    }
    
    private Set<String> getHologramsToLoadByWorld(final World world) {
        final Set<String> hologramsToLoad = new HashSet<String>();
        if (this.hologramManager.getToLoad().containsKey(world.getName())) {
            hologramsToLoad.addAll(this.hologramManager.getToLoad().get(world.getName()));
        }
        if (this.hologramManager.getToLoad().containsKey(world.getUID().toString())) {
            hologramsToLoad.addAll(this.hologramManager.getToLoad().get(world.getUID().toString()));
        }
        return hologramsToLoad;
    }
}
