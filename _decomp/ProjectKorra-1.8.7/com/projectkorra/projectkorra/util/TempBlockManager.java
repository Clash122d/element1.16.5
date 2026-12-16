// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import java.util.Iterator;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.Levelled;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.event.TempBlockCreationEvent;
import org.bukkit.craftbukkit.v1_16_R3.block.CraftBlockState;
import org.bukkit.block.data.BlockData;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import java.util.concurrent.ConcurrentMap;

public final class TempBlockManager
{
    private static final ConcurrentMap<Block, TempBlock> BLOCKS;
    public static int DEFAULT_MAX_TIME;
    private static final BlockFace[] FACES;
    
    public static TempBlock createTempBlock(final Block block, final Material newType) {
        return createTempBlock(block, newType, true);
    }
    
    public static TempBlock createTempBlock(final Block block, final Material newType, final boolean ignoreBreak) {
        return createTempBlock(block, newType, ignoreBreak, null);
    }
    
    public static TempBlock createTempBlock(final Block block, final Material newType, final boolean ignoreBreak, final boolean applyPhysic) {
        return createTempBlock(block, newType, 0, ignoreBreak, null, TempBlockManager.DEFAULT_MAX_TIME, applyPhysic);
    }
    
    public static TempBlock createTempBlock(final Block block, final Material newType, final boolean ignoreBreak, final TempBlock.RevertTask revertTask) {
        return createTempBlock(block, newType, ignoreBreak, revertTask, TempBlockManager.DEFAULT_MAX_TIME);
    }
    
    public static TempBlock createTempBlock(final Block block, final Material newType, final boolean ignoreBreak, final TempBlock.RevertTask revertTask, final int time) {
        return createTempBlock(block, newType, 0, ignoreBreak, revertTask, time, true);
    }
    
    public static TempBlock createTempBlock(final Block block, final Material newType, final boolean ignoreBreak, final TempBlock.RevertTask revertTask, final int time, final boolean applyPhysics) {
        return createTempBlock(block, newType, 0, ignoreBreak, revertTask, time, applyPhysics);
    }
    
    public static TempBlock createTempBlock(final Block block, final Material newType, final boolean ignoreBreak, final int time, final boolean applyPhysics) {
        return createTempBlock(block, newType, 0, ignoreBreak, null, time, applyPhysics);
    }
    
    public static TempBlock createTempBlockWithLevel(final Block block, final Material newType, final int level) {
        return createTempBlockWithLevel(block, newType, level, true);
    }
    
    public static TempBlock createTempBlockWithLevel(final Block block, final Material newType, final int level, final boolean ignoreBreak) {
        return createTempBlockWithLevel(block, newType, level, ignoreBreak, null);
    }
    
    public static TempBlock createTempBlockWithLevel(final Block block, final Material newType, final int level, final boolean ignoreBreak, final TempBlock.RevertTask revertTask) {
        return createTempBlockWithLevel(block, newType, level, ignoreBreak, revertTask, TempBlockManager.DEFAULT_MAX_TIME);
    }
    
    public static TempBlock createTempBlockWithLevel(final Block block, final Material newType, final int level, final boolean ignoreBreak, final TempBlock.RevertTask revertTask, final int time) {
        return createTempBlock(block, newType, level, ignoreBreak, revertTask, time, level != 0);
    }
    
    public static TempBlock createTempBlock(final Block block, final Material newType, final BlockData blockData, final boolean ignoreBreak, final TempBlock.RevertTask revertTask, final int time, final boolean applyPhysic) {
        if (block.getState() == null || block.getState().getClass() != CraftBlockState.class) {
            return new DummyTempBlock(block, newType);
        }
        final TempBlockCreationEvent tempBlockCreationEvent = new TempBlockCreationEvent(block, newType);
        Bukkit.getPluginManager().callEvent((Event)tempBlockCreationEvent);
        if (tempBlockCreationEvent.isCancelled()) {
            return new DummyTempBlock(block, newType);
        }
        final TempBlock tempBlock = TempBlockManager.BLOCKS.get(block);
        if (tempBlock != null) {
            final Block currentBlock = tempBlock.getBlock();
            if (newType != currentBlock.getType()) {
                currentBlock.setType(newType, applyPhysic);
                currentBlock.setBlockData(blockData, !applyPhysic);
                tempBlock.setNewType(newType);
            }
            return tempBlock;
        }
        final TempBlock newTempBlock = new TempBlock(block, newType, ignoreBreak, revertTask, time);
        block.setType(newType, applyPhysic);
        block.setBlockData(blockData, !applyPhysic);
        TempBlockManager.BLOCKS.put(block, newTempBlock);
        return newTempBlock;
    }
    
    public static TempBlock createTempBlock(final Block block, final Material newType, final int level, final boolean ignoreBreak, final TempBlock.RevertTask revertTask, final int time, final boolean applyPhysic) {
        if (block.getState() == null || block.getState().getClass() != CraftBlockState.class) {
            return new DummyTempBlock(block, newType);
        }
        final TempBlockCreationEvent tempBlockCreationEvent = new TempBlockCreationEvent(block, newType);
        Bukkit.getPluginManager().callEvent((Event)tempBlockCreationEvent);
        if (tempBlockCreationEvent.isCancelled()) {
            return new DummyTempBlock(block, newType);
        }
        final TempBlock tempBlock = TempBlockManager.BLOCKS.get(block);
        if (tempBlock != null) {
            final Block currentBlock = tempBlock.getBlock();
            if (newType != currentBlock.getType()) {
                currentBlock.setType(newType, false);
                if (newType == Material.WATER || newType == Material.LAVA) {
                    final Levelled liquidData = (Levelled)currentBlock.getBlockData();
                    liquidData.setLevel(level);
                    currentBlock.setBlockData((BlockData)liquidData, false);
                }
                tempBlock.setNewType(newType);
            }
            return tempBlock;
        }
        final TempBlock newTempBlock = new TempBlock(block, newType, ignoreBreak, revertTask, time);
        block.setType(newType, false);
        final BlockState state = block.getState();
        TempBlockManager.BLOCKS.put(block, newTempBlock);
        return newTempBlock;
    }
    
    public static void revertBlock(final Block block, final Material defaultType) {
        final TempBlock tempBlock = getTempBlock(block);
        if (tempBlock == null) {
            if (defaultType == Material.LAVA && GeneralMethods.isAdjacentToThreeOrMoreSources(block)) {
                block.setType(Material.LAVA);
            }
            else if (defaultType == Material.WATER && GeneralMethods.isAdjacentToThreeOrMoreSources(block)) {
                block.setType(Material.WATER);
            }
            else {
                block.setType(defaultType);
            }
            return;
        }
        tempBlock.revertBlock();
    }
    
    public static boolean isTouchingTempBlock(final Block block) {
        for (final BlockFace face : TempBlockManager.FACES) {
            if (isTempBlock(block.getRelative(face))) {
                return true;
            }
        }
        return false;
    }
    
    public static void removeBlock(final Block block) {
        if (block == null) {
            return;
        }
        TempBlockManager.BLOCKS.remove(block);
    }
    
    public static void revertAll() {
        for (final TempBlock tempblock : TempBlockManager.BLOCKS.values()) {
            tempblock.revertBlock();
        }
    }
    
    public static boolean isTempBlock(final Location location) {
        return location != null && isTempBlock(location.getBlock());
    }
    
    public static boolean isTempBlock(final Block block) {
        return getTempBlock(block) != null;
    }
    
    public static TempBlock getTempBlock(final Location location) {
        if (location == null) {
            return null;
        }
        return getTempBlock(location.getBlock());
    }
    
    public static TempBlock getTempBlock(final Block block) {
        if (block == null) {
            return null;
        }
        return TempBlockManager.BLOCKS.get(block);
    }
    
    public static void handleAutoRegen() {
        final long currentTime = System.currentTimeMillis();
        for (final TempBlock tempBlock : TempBlockManager.BLOCKS.values()) {
            if (currentTime < tempBlock.getRevertTime()) {
                continue;
            }
            tempBlock.revertBlock();
        }
    }
    
    static {
        BLOCKS = new ConcurrentHashMap<Block, TempBlock>();
        TempBlockManager.DEFAULT_MAX_TIME = 300000;
        FACES = new BlockFace[] { BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST, BlockFace.UP, BlockFace.DOWN };
    }
}
