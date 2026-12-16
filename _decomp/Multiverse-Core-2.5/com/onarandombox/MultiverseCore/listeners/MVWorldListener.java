// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.World;
import org.bukkit.event.world.WorldUnloadEvent;
import com.onarandombox.MultiverseCore.api.MVWorldManager;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.event.Listener;

public class MVWorldListener implements Listener
{
    private MultiverseCore plugin;
    private MVWorldManager worldManager;
    
    public MVWorldListener(final MultiverseCore plugin) {
        this.plugin = plugin;
        this.worldManager = plugin.getMVWorldManager();
    }
    
    @EventHandler
    public void unloadWorld(final WorldUnloadEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getWorld() instanceof World) {
            final World world = event.getWorld();
            if (world != null) {
                this.plugin.getMVWorldManager().unloadWorld(world.getName(), false);
            }
        }
    }
    
    @EventHandler
    public void loadWorld(final WorldLoadEvent event) {
        final World world = event.getWorld();
        if (world != null) {
            if (this.plugin.getMVWorldManager().getUnloadedWorlds().contains(world.getName())) {
                this.plugin.getMVWorldManager().loadWorld(world.getName());
            }
            final MultiverseWorld mvWorld = this.plugin.getMVWorldManager().getMVWorld(world);
            if (mvWorld != null) {
                world.setPVP(mvWorld.isPVPEnabled());
                world.setDifficulty(mvWorld.getDifficulty());
            }
        }
    }
}
