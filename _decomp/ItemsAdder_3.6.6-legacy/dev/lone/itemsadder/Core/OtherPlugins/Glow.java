// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins;

import org.inventivetalent.glow.GlowAPI;
import java.util.Collection;
import org.inventivetalent.glow.GlowAPI$Color;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.Location;

public class Glow
{
    private static boolean hasGlowAPI;
    private static RetPar<Location, List<Player>> getNearbyPlayers;
    
    public static void init(final boolean hasGlowAPI, final RetPar<Location, List<Player>> getNearbyPlayers) {
        Glow.hasGlowAPI = hasGlowAPI;
        Glow.getNearbyPlayers = getNearbyPlayers;
    }
    
    public static void set(final Entity entity, final String s) {
        if (Glow.hasGlowAPI) {
            GlowAPI.setGlowing(entity, GlowAPI$Color.valueOf(s), (Collection)Glow.getNearbyPlayers.call(entity.getLocation()));
        }
    }
}
