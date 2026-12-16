// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.passive;

import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.earthbending.lava.LavaSurgeWave;
import com.projectkorra.projectkorra.earthbending.lava.LavaSurgeWall;
import org.bukkit.block.Block;

public class EarthPassive
{
    public static boolean canPhysicsChange(final Block block) {
        return !LavaSurgeWall.getAffectedBlocks().containsKey(block) && !LavaSurgeWall.getWallBlocks().containsKey(block) && !LavaSurgeWave.isBlockWave(block) && !TempBlockManager.isTempBlock(block);
    }
    
    public static boolean canFlowFromTo(final Block from, final Block to) {
        return !LavaSurgeWall.getAffectedBlocks().containsKey(to) && !LavaSurgeWall.getAffectedBlocks().containsKey(from) && !LavaSurgeWall.getWallBlocks().containsKey(to) && !LavaSurgeWall.getWallBlocks().containsKey(from) && !LavaSurgeWave.isBlockWave(to) && !LavaSurgeWave.isBlockWave(from);
    }
}
