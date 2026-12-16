// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock;

import org.bukkit.block.BlockState;
import org.bukkit.block.Sign;
import com.trafalcraft.antiRedstoneClock.object.RedstoneClockController;
import org.bukkit.event.entity.EntityExplodeEvent;
import java.util.Iterator;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.Material;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBlockBreak(final BlockBreakEvent e) {
        Block block = e.getBlock();
        if (this.checkRedStoneItems_1_13(block.getType()) || this.checkRedStoneItemsOlderThan_1_13(block.getType())) {
            this.cleanRedstone(block);
        }
        else if (this.checkSign(block)) {
            block.setType(Material.AIR);
        }
        else {
            block = block.getRelative(BlockFace.UP);
            if (this.checkRedStoneItems_1_13(block.getType()) || this.checkRedStoneItemsOlderThan_1_13(block.getType())) {
                this.cleanRedstone(block);
            }
            else if (this.checkSign(block)) {
                block.setType(Material.AIR);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onExplosion(final BlockExplodeEvent e) {
        for (final Block block : e.blockList()) {
            if (this.checkSign(block)) {
                block.setType(Material.AIR);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onExplosion(final EntityExplodeEvent e) {
        for (final Block block : e.blockList()) {
            if (this.checkSign(block)) {
                block.setType(Material.AIR);
            }
        }
    }
    
    private boolean checkRedStoneItems_1_13(final Material type) {
        return type == Material.getMaterial("REDSTONE_WIRE") || type == Material.getMaterial("REPEATER") || type == Material.getMaterial("PISTON") || type == Material.getMaterial("STICKY_PISTON") || type == Material.getMaterial("COMPARATOR") || type == Material.getMaterial("OBSERVER");
    }
    
    private boolean checkRedStoneItemsOlderThan_1_13(final Material type) {
        return type == Material.getMaterial("DIODE_BLOCK_OFF") || type == Material.getMaterial("DIODE_BLOCK_ON") || type == Material.getMaterial("PISTON_BASE") || type == Material.getMaterial("PISTON_EXTENSION") || type == Material.getMaterial("PISTON_STICKY_BASE") || type == Material.getMaterial("REDSTONE_COMPARATOR_OFF") || type == Material.getMaterial("REDSTONE_COMPARATOR_ON");
    }
    
    private void cleanRedstone(final Block block) {
        if (RedstoneClockController.contains(block.getLocation())) {
            RedstoneClockController.removeRedstoneByLocation(block.getLocation());
        }
    }
    
    private boolean checkSign(final Block block) {
        if (block.getType() == Material.getMaterial("OAK_SIGN") || block.getType() == Material.getMaterial("SIGN_POST") || block.getType() == Material.getMaterial("SIGN")) {
            final BlockState blockState = block.getState();
            final Sign sign = (Sign)blockState;
            if (this.checkSignLines(sign)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean checkSignLines(final Sign sign) {
        return sign.getLine(0).equalsIgnoreCase(Main.getInstance().getConfig().getString("Sign.Line1").replace("&", "§")) && sign.getLine(1).equalsIgnoreCase(Main.getInstance().getConfig().getString("Sign.Line2").replace("&", "§")) && sign.getLine(2).equalsIgnoreCase(Main.getInstance().getConfig().getString("Sign.Line3").replace("&", "§")) && sign.getLine(3).equalsIgnoreCase(Main.getInstance().getConfig().getString("Sign.Line4").replace("&", "§"));
    }
}
