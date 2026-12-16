// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.entity.EntityType;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import java.util.logging.Level;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.EventHandler;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import com.onarandombox.MultiverseCore.api.MVWorldManager;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.event.Listener;

public class MVEntityListener implements Listener
{
    private MultiverseCore plugin;
    private MVWorldManager worldManager;
    
    public MVEntityListener(final MultiverseCore plugin) {
        this.plugin = plugin;
        this.worldManager = plugin.getMVWorldManager();
    }
    
    @EventHandler
    public void foodLevelChange(final FoodLevelChangeEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getEntity() instanceof Player) {
            final Player p = (Player)event.getEntity();
            final MultiverseWorld w = this.plugin.getMVWorldManager().getMVWorld(p.getWorld().getName());
            if (w != null && !w.getHunger() && event.getFoodLevel() < ((Player)event.getEntity()).getFoodLevel()) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void entityRegainHealth(final EntityRegainHealthEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final EntityRegainHealthEvent.RegainReason reason = event.getRegainReason();
        final MultiverseWorld world = this.worldManager.getMVWorld(event.getEntity().getLocation().getWorld());
        if (world != null && reason == EntityRegainHealthEvent.RegainReason.REGEN && !world.getAutoHeal()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void creatureSpawn(final CreatureSpawnEvent event) {
        if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.CUSTOM || event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.SPAWNER_EGG || event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.BREEDING) {
            return;
        }
        final World world = event.getEntity().getWorld();
        if (event.isCancelled()) {
            return;
        }
        if (!this.worldManager.isMVWorld(world.getName())) {
            return;
        }
        final EntityType type = event.getEntityType();
        if (type == null || type.getName() == null) {
            this.plugin.log(Level.FINER, "Found a null typed creature.");
            return;
        }
        final MultiverseWorld mvworld = this.worldManager.getMVWorld(world.getName());
        event.setCancelled(this.plugin.getMVWorldManager().getTheWorldPurger().shouldWeKillThisCreature(mvworld, (Entity)event.getEntity()));
    }
}
