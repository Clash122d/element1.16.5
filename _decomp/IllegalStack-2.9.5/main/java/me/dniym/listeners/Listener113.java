// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.listeners;

import org.apache.logging.log4j.LogManager;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.block.CreatureSpawner;
import main.java.me.dniym.enums.Msg;
import org.bukkit.entity.EntityType;
import main.java.me.dniym.enums.Protections;
import org.bukkit.event.entity.SpawnerSpawnEvent;
import org.bukkit.plugin.Plugin;
import main.java.me.dniym.IllegalStack;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;

public class Listener113 implements Listener
{
    private static final Logger LOGGER;
    IllegalStack plugin;
    
    public Listener113(final IllegalStack illegalStack) {
        this.plugin = illegalStack;
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
        Listener113.LOGGER.info("Enabling 1.13+ Checks");
    }
    
    @EventHandler
    public void spawnerSpawnEvent(final SpawnerSpawnEvent e) {
        if (Protections.SpawnerReset.isEnabled(e.getLocation())) {
            final CreatureSpawner cs = e.getSpawner();
            final EntityType et = e.getEntityType();
            if (et != null && Protections.ResetSpawnersOfTypeOnSpawn.isWhitelisted(et)) {
                e.setCancelled(true);
                final EntityType oldType = cs.getSpawnedType();
                cs.setSpawnedType(EntityType.PIG);
                cs.setBlockData(cs.getBlockData());
                cs.update(true);
                fListener.getLog().append(Msg.StaffMsgSpawnerOnSpawnReset.getValue(oldType.name(), e.getLocation()), Protections.ResetSpawnersOfTypeOnSpawn);
            }
        }
    }
    
    @EventHandler
    public void spawnerChangeCheck(final PlayerInteractEvent event) {
        if (Protections.PreventSpawnEggsOnSpawners.isEnabled(event.getPlayer())) {
            final Player plr = event.getPlayer();
            ItemStack is = plr.getInventory().getItemInMainHand();
            if (is == null) {
                is = plr.getInventory().getItemInOffHand();
            }
            if (is != null && is.getType().name().toLowerCase().contains("spawn_egg") && event.getAction() == Action.RIGHT_CLICK_BLOCK) {
                final Block blk = event.getClickedBlock();
                if (blk.getType() == Material.SPAWNER && !event.getPlayer().isOp()) {
                    plr.sendMessage(Msg.PlayerSpawnEggBlock.getValue());
                    event.setCancelled(true);
                }
                else if (blk.getType() == Material.SPAWNER) {
                    fListener.getLog().append(Msg.StaffMsgChangedSpawnerType.getValue(plr, is.getType().name()), Protections.PreventSpawnEggsOnSpawners);
                }
            }
        }
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + Listener113.class.getSimpleName());
    }
}
