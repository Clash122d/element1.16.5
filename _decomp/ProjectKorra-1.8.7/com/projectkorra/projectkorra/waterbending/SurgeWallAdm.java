// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.WaterAbility;
import java.util.Set;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class SurgeWallAdm extends SurgeWall implements AdminAbility
{
    public SurgeWallAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "SurgeAdm";
    }
    
    @Override
    protected String getSurgeWaveName() {
        return "SurgeWaveAdm";
    }
    
    @Override
    protected Class<? extends SurgeWave> getSurgeWaveType() {
        return SurgeWaveAdm.class;
    }
    
    public static void formAdm(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final int range = CoreAbility.getConfig().getInt("Abilities.Water.SurgeAdm.Wall.Range");
        SurgeWallAdm wall = CoreAbility.getAbility(player, SurgeWallAdm.class);
        SurgeWaveAdm wave = CoreAbility.getAbility(player, SurgeWaveAdm.class);
        if (wave != null) {
            if (wave.isProgressing() && !wave.isFreezing()) {
                new SurgeWaveAdm(player);
            }
            else if (wave.isActivateFreeze()) {
                wave.remove();
                return;
            }
        }
        if (wall == null) {
            final Block source = BlockSource.getWaterSourceBlock(player, range, ClickType.SHIFT_DOWN, true, true, bPlayer.canPlantbend());
            if (wave == null && source == null && WaterReturn.hasWaterBottle(player)) {
                if (bPlayer.isOnCooldown("SurgeWallAdm")) {
                    return;
                }
                final Location eyeLoc = player.getEyeLocation();
                final Block block = eyeLoc.add(eyeLoc.getDirection().normalize()).getBlock();
                if (ElementalAbility.isTransparent(player, block) && ElementalAbility.isTransparent(player, eyeLoc.getBlock())) {
                    final TempBlock tempBlock = TempBlockManager.createTempBlock(block, Material.WATER);
                    SurgeWallAdm.SOURCE_BLOCKS.add(tempBlock);
                    wall = new SurgeWallAdm(player);
                    wall.moveWater();
                    if (!wall.isProgressing()) {
                        SurgeWallAdm.SOURCE_BLOCKS.remove(tempBlock);
                        tempBlock.revertBlock();
                        wall.remove();
                    }
                    else {
                        WaterReturn.emptyWaterBottle(player);
                    }
                    SurgeWallAdm.SOURCE_BLOCKS.remove(tempBlock);
                    tempBlock.revertBlock();
                    return;
                }
            }
            if (!bPlayer.isOnCooldown("SurgeWaveAdm")) {
                wave = new SurgeWaveAdm(player);
            }
            return;
        }
        if (WaterAbility.isWaterbendable(player, null, player.getTargetBlock((Set)null, range))) {
            wave = new SurgeWaveAdm(player);
            return;
        }
        if (wall != null) {
            wall.moveWater();
        }
    }
}
