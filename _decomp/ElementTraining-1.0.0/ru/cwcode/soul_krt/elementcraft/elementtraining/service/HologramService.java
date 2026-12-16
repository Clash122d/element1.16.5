// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service;

import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.time.Duration;
import eu.decentsoftware.holograms.api.DHAPI;
import java.util.List;
import org.bukkit.Location;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class HologramService
{
    private ElementTraining elementTraining;
    
    private HologramService() {
    }
    
    public Location getHologramLocation(final Location hologramLocation, final int linesCount) {
        return hologramLocation.toCenterLocation().add(0.0, 1.0 + 0.25 * (linesCount - 1), 0.0);
    }
    
    public void createHologram(final Location hologramLocation, final List<String> lines) {
        final String hologramKey = this.getHologramKey(hologramLocation);
        if (DHAPI.getHologram(hologramKey) != null) {
            this.updateHologram(hologramLocation, lines);
            return;
        }
        DHAPI.createHologram(this.getHologramKey(hologramLocation), this.getHologramLocation(hologramLocation, lines.size()), false, (List)lines);
    }
    
    public void showTempHologram(final Location hologramLocation, final List<String> lines, final Duration duration) {
        final String hologramKey = this.getHologramKey(hologramLocation);
        this.createHologram(hologramLocation, lines);
        Bukkit.getScheduler().runTaskLater((Plugin)this.elementTraining, () -> DHAPI.removeHologram(hologramKey), duration.toMillis() / 50L);
    }
    
    public void showHologram(final Location hologramLocation) {
        final Hologram hologram = DHAPI.getHologram(this.getHologramKey(hologramLocation));
        if (hologram != null) {
            hologram.enable();
        }
    }
    
    public void hideHologram(final Location hologramLocation) {
        final Hologram hologram = DHAPI.getHologram(this.getHologramKey(hologramLocation));
        if (hologram != null) {
            hologram.disable();
        }
    }
    
    public void updateHologram(final Location hologramLocation, final List<String> lines) {
        final Hologram hologram = DHAPI.getHologram(this.getHologramKey(hologramLocation));
        if (hologram == null) {
            this.createHologram(hologramLocation, lines);
            return;
        }
        DHAPI.setHologramLines(hologram, (List)lines);
        DHAPI.moveHologram(hologram, this.getHologramLocation(hologramLocation, lines.size()));
    }
    
    public void removeHologram(final Location hologramLocation) {
        DHAPI.removeHologram(this.getHologramKey(hologramLocation));
    }
    
    private String getHologramKey(final Location location) {
        return location.getWorld().getName() + location.getBlockX() + location.getBlockY() + location.getBlockZ();
    }
}
