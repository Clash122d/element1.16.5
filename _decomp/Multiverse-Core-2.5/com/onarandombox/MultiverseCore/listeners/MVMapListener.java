// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.map.MapView;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.event.server.MapInitializeEvent;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.event.Listener;

public class MVMapListener implements Listener
{
    private final MultiverseCore plugin;
    
    public MVMapListener(final MultiverseCore plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void mapInitialize(final MapInitializeEvent event) {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if ((player.getItemInHand().getType() == Material.MAP || player.getItemInHand().getType() == Material.EMPTY_MAP) && player.getItemInHand().getDurability() == event.getMap().getId()) {
                final Location playerLoc = player.getLocation();
                final MapView map = event.getMap();
                map.setCenterX(playerLoc.getBlockX());
                map.setCenterZ(playerLoc.getBlockZ());
                map.setWorld(playerLoc.getWorld());
            }
        }
    }
}
