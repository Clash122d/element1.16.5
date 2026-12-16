// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Listeners;

import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.EventPriority;
import java.util.Iterator;
import org.bukkit.util.Vector;
import com.MobFarmManager.Zrips.BlockTracker.BlockTrackerListener;
import org.bukkit.Material;
import java.util.Map;
import net.Zrips.CMILib.Container.CMIWorld;
import org.bukkit.Location;
import java.util.HashMap;
import java.util.Collection;
import net.Zrips.CMILib.Version.Version;
import java.util.ArrayList;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import java.util.Arrays;
import com.MobFarmManager.Zrips.MFM;
import org.bukkit.event.hanging.HangingPlaceEvent;
import org.bukkit.event.Listener;

public class BlockListener implements Listener
{
    @EventHandler
    public void onCreatureSpawnEvent(final HangingPlaceEvent hangingPlaceEvent) {
        if (hangingPlaceEvent.isCancelled()) {
            return;
        }
        if (!hangingPlaceEvent.getEntity().getType().toString().contains("ITEM_FRAME")) {
            return;
        }
        if (MFM.getInstance().getChunkManager().CheckChunk(Arrays.asList(hangingPlaceEvent.getEntity().getLocation().getChunk().getEntities()), (Entity)hangingPlaceEvent.getEntity(), (CommandSender)hangingPlaceEvent.getPlayer(), null, false, null).isSame()) {
            hangingPlaceEvent.setCancelled(true);
        }
    }
    
    public static List<Block> getPistonRetractBlocks(final BlockPistonRetractEvent blockPistonRetractEvent) {
        final ArrayList list = new ArrayList();
        if (Version.isCurrentEqualOrLower(Version.v1_7_R4)) {
            list.add(blockPistonRetractEvent.getBlock());
        }
        else {
            list.addAll(blockPistonRetractEvent.getBlocks());
        }
        return list;
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onBlockPistonRetract(final BlockPistonRetractEvent blockPistonRetractEvent) {
        if (!MFM.getInstance().getConfigManager().isBlockTypesLimit()) {
            return;
        }
        if (!MFM.getInstance().getConfigManager().isBlockTypesCheckPistonMove()) {
            return;
        }
        if (MFM.getInstance().getConfigManager().getIgnoredWorlds().contains(blockPistonRetractEvent.getBlock().getWorld().getName())) {
            return;
        }
        if (!blockPistonRetractEvent.isSticky()) {
            return;
        }
        if (blockPistonRetractEvent.getDirection().getModY() != 0) {
            return;
        }
        final List<Block> pistonRetractBlocks = getPistonRetractBlocks(blockPistonRetractEvent);
        final Vector direction = blockPistonRetractEvent.getDirection().getDirection();
        final HashMap hashMap = new HashMap();
        Location location = null;
        for (final Block block : pistonRetractBlocks) {
            final Material type = block.getType();
            if (MFM.getInstance().getConfigManager().getBlockLimit().get(type) == null) {
                continue;
            }
            final Location location2 = block.getLocation();
            final Location add = location2.clone().add(direction);
            if (location2.getChunk().equals(add.getChunk())) {
                continue;
            }
            hashMap.put(type, hashMap.getOrDefault(type, 0) + 1);
            if (location != null) {
                continue;
            }
            location = new Location(add.getWorld(), (double)(add.getChunk().getX() * 16), (double)block.getLocation().getBlockY(), (double)(add.getChunk().getZ() * 16));
        }
        if (hashMap.isEmpty()) {
            return;
        }
        if (location == null) {
            return;
        }
        final int minHeight = CMIWorld.getMinHeight(location.getWorld());
        final int maxHeight = CMIWorld.getMaxHeight(location.getWorld());
        for (final Map.Entry entry : hashMap.entrySet()) {
            final Integer n = MFM.getInstance().getConfigManager().getBlockLimit().get(entry.getKey());
            if (n == null) {
                continue;
            }
            if (BlockTrackerListener.check(location, (Material)entry.getKey(), 0, (int)entry.getValue(), n, minHeight, maxHeight) < n) {
                continue;
            }
            blockPistonRetractEvent.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onBlockPistonExtend(final BlockPistonExtendEvent blockPistonExtendEvent) {
        if (!MFM.getInstance().getConfigManager().isBlockTypesLimit()) {
            return;
        }
        if (!MFM.getInstance().getConfigManager().isBlockTypesCheckPistonMove()) {
            return;
        }
        if (MFM.getInstance().getConfigManager().getIgnoredWorlds().contains(blockPistonExtendEvent.getBlock().getWorld().getName())) {
            return;
        }
        if (blockPistonExtendEvent.getDirection().getModY() != 0) {
            return;
        }
        final Vector direction = blockPistonExtendEvent.getDirection().getDirection();
        final HashMap hashMap = new HashMap();
        Location location = null;
        for (final Block block : blockPistonExtendEvent.getBlocks()) {
            final Material type = block.getType();
            if (MFM.getInstance().getConfigManager().getBlockLimit().get(type) == null) {
                continue;
            }
            final Location location2 = block.getLocation();
            final Location add = location2.clone().add(direction);
            if (location2.getChunk().equals(add.getChunk())) {
                continue;
            }
            hashMap.put(type, hashMap.getOrDefault(type, 0) + 1);
            if (location != null) {
                continue;
            }
            location = new Location(add.getWorld(), (double)(add.getChunk().getX() * 16), (double)block.getLocation().getBlockY(), (double)(add.getChunk().getZ() * 16));
        }
        if (hashMap.isEmpty()) {
            return;
        }
        if (location == null) {
            return;
        }
        final int minHeight = CMIWorld.getMinHeight(location.getWorld());
        final int maxHeight = CMIWorld.getMaxHeight(location.getWorld());
        for (final Map.Entry entry : hashMap.entrySet()) {
            final Integer n = MFM.getInstance().getConfigManager().getBlockLimit().get(entry.getKey());
            if (n == null) {
                continue;
            }
            if (BlockTrackerListener.check(location, (Material)entry.getKey(), 0, (int)entry.getValue(), n, minHeight, maxHeight) <= n) {
                continue;
            }
            blockPistonExtendEvent.setCancelled(true);
        }
    }
}
