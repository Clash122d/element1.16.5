// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.Material;
import org.bukkit.block.Block;

public final class RegenTempBlock
{
    public static void addTempRegen(final Block block, final Material material, final byte data, final long delay) {
        addTempRegen(block, material, data, delay, null);
    }
    
    public static void addTempRegen(final Block block, final Material material, final byte data, final long delay, final TempBlock.RevertTask revertTask) {
        addTempRegen(block, material, data, delay, revertTask, true);
    }
    
    public static void addTempRegen(final Block block, final Material material, final byte data, final long delay, final TempBlock.RevertTask revertTask, final boolean ignoreBreak) {
        if (VersionUtil.isPassiveSand(block)) {
            VersionUtil.revertSand(block);
        }
        TempBlockManager.createTempBlock(block, material, ignoreBreak, revertTask).setRevertTime(delay);
    }
    
    public static void addTempRegenLiquid(final Block block, final Material material, final int level, final long delay) {
        if (VersionUtil.isPassiveSand(block)) {
            VersionUtil.revertSand(block);
        }
        TempBlockManager.createTempBlockWithLevel(block, material, level).setRevertTime(delay);
    }
}
