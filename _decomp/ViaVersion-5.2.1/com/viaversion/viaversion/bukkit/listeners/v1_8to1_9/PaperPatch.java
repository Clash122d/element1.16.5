// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.listeners.v1_8to1_9;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.event.block.BlockPlaceEvent;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import org.bukkit.plugin.Plugin;
import com.viaversion.viaversion.bukkit.util.CollisionChecker;
import com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener;

public class PaperPatch extends ViaBukkitListener
{
    private final CollisionChecker CHECKER;
    
    public PaperPatch(final Plugin plugin) {
        super(plugin, Protocol1_8To1_9.class);
        this.CHECKER = CollisionChecker.getInstance();
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onPlace(final BlockPlaceEvent e) {
        if (!this.isOnPipe(e.getPlayer())) {
            return;
        }
        if (this.CHECKER != null) {
            final Boolean intersect = this.CHECKER.intersects(e.getBlockPlaced(), (Entity)e.getPlayer());
            if (intersect != null) {
                if (intersect) {
                    e.setCancelled(true);
                }
                return;
            }
        }
        final Material block = e.getBlockPlaced().getType();
        if (this.isPlacable(block)) {
            return;
        }
        final Location location = e.getPlayer().getLocation();
        final Block locationBlock = location.getBlock();
        if (locationBlock.equals(e.getBlock())) {
            e.setCancelled(true);
        }
        else if (locationBlock.getRelative(BlockFace.UP).equals(e.getBlock())) {
            e.setCancelled(true);
        }
        else {
            final Location diff = location.clone().subtract(e.getBlock().getLocation().add(0.5, 0.0, 0.5));
            if (Math.abs(diff.getX()) <= 0.8 && Math.abs(diff.getZ()) <= 0.8) {
                if (diff.getY() <= 0.1 && diff.getY() >= -0.1) {
                    e.setCancelled(true);
                    return;
                }
                final BlockFace relative = e.getBlockAgainst().getFace(e.getBlock());
                if (relative == BlockFace.UP && diff.getY() < 1.0 && diff.getY() >= 0.0) {
                    e.setCancelled(true);
                }
            }
        }
    }
    
    private boolean isPlacable(final Material material) {
        if (!material.isSolid()) {
            return true;
        }
        switch (material.getId()) {
            case 63:
            case 68:
            case 70:
            case 72:
            case 147:
            case 148:
            case 176:
            case 177: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
}
