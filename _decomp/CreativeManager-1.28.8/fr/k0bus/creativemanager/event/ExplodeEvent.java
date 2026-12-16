// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.EventHandler;
import fr.k0bus.creativemanager.log.BlockLog;
import java.util.Iterator;
import org.bukkit.Material;
import org.bukkit.block.Block;
import fr.k0bus.creativemanager.settings.Protections;
import org.bukkit.event.block.BlockExplodeEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class ExplodeEvent implements Listener
{
    private final CreativeManager plugin;
    
    public ExplodeEvent(final CreativeManager cm) {
        this.plugin = cm;
    }
    
    @EventHandler
    public void onBlockBreak(final BlockExplodeEvent e) {
        if (CreativeManager.getSettings().getProtection(Protections.LOOT)) {
            for (final Block block : e.blockList()) {
                final BlockLog blockLog = this.plugin.getDataManager().getBlockFrom(block.getLocation());
                if (blockLog != null && blockLog.isCreative()) {
                    block.setType(Material.AIR);
                    this.plugin.getDataManager().removeBlock(blockLog.getLocation());
                }
            }
        }
    }
    
    @EventHandler
    public void onBlockBreak(final EntityExplodeEvent e) {
        if (CreativeManager.getSettings().getProtection(Protections.LOOT)) {
            for (final Block block : e.blockList()) {
                final BlockLog blockLog = this.plugin.getDataManager().getBlockFrom(block.getLocation());
                if (blockLog != null && blockLog.isCreative()) {
                    block.setType(Material.AIR);
                    this.plugin.getDataManager().removeBlock(blockLog.getLocation());
                }
            }
        }
    }
    
    @EventHandler
    public void onBlockChange(final EntityChangeBlockEvent e) {
        final BlockLog blockLog = this.plugin.getDataManager().getBlockFrom(e.getBlock().getLocation());
        if (blockLog != null && blockLog.isCreative()) {
            e.setCancelled(true);
        }
    }
}
