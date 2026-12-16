// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.world.WorldInitEvent;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.event.Listener;

public class MVWorldInitListener implements Listener
{
    MultiverseCore plugin;
    
    public MVWorldInitListener(final MultiverseCore plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void initWorld(final WorldInitEvent event) {
        if (!this.plugin.getMVWorldManager().isKeepingSpawnInMemory(event.getWorld())) {
            event.getWorld().setKeepSpawnInMemory(false);
        }
    }
}
