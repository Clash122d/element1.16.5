// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.util;

import eu.decentsoftware.holograms.api.holograms.Hologram;
import eu.decentsoftware.holograms.api.DHAPI;
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public class UtilHologram
{
    public static void createOrUpdateHologram(@NotNull final List<String> lines, @NotNull final Location location, @NotNull final String name) {
        final Hologram hologram = DHAPI.getHologram(name);
        if (hologram != null) {
            if (!hologram.getLocation().equals((Object)location)) {
                hologram.setLocation(location);
                hologram.realignLines();
            }
            DHAPI.setHologramLines(hologram, (List)lines);
        }
        else {
            DHAPI.createHologram(name, location, (List)lines);
        }
    }
    
    public static void remove(@NotNull final String name) {
        final Hologram hologram = DHAPI.getHologram(name);
        if (hologram != null) {
            DHAPI.removeHologram(name);
        }
    }
}
