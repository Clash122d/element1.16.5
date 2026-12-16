// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.SeismConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.HashMap;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.MovementHandler;
import org.bukkit.entity.LivingEntity;
import java.util.Map;
import org.bukkit.potion.PotionEffect;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.List;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class Seism extends EarthAbility implements Upgradeable
{
    int level;
    private Location origin;
    private long cooldown;
    private long duration;
    private int blockThreshold;
    private int radius;
    private Expireable expireable;
    List<Block> affectedBlocks;
    List<TempBlock> toRevert;
    PotionEffect slowness;
    Map<LivingEntity, MovementHandler> movementHandlerMap;
    
    public Seism(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.blockThreshold = 5;
        this.radius = this.getSkillConfig().getRadius(this.level);
        this.affectedBlocks = new ArrayList<Block>();
        this.toRevert = new ArrayList<TempBlock>();
        this.movementHandlerMap = new HashMap<LivingEntity, MovementHandler>();
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Seism", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.origin = player.getLocation();
        this.slowness = new PotionEffect(PotionEffectType.SLOW, 50, 4);
        this.start();
    }
    
    private void setup() {
        this.expireable = new Expireable(this.duration, System.currentTimeMillis());
        for (int x = -this.radius; x <= this.radius; ++x) {
            for (int z = -this.radius; z <= this.radius; ++z) {
                if (x * x + z * z <= this.radius * this.radius) {
                    final Location checkLocation = this.origin.clone().add((double)x, 0.0, (double)z);
                    Block foundBlock = null;
                    for (int y = 0; y <= this.blockThreshold; ++y) {
                        final Block currentBlock = checkLocation.clone().subtract(0.0, (double)y, 0.0).getBlock();
                        if (this.canUseBlock(currentBlock)) {
                            foundBlock = currentBlock;
                            break;
                        }
                    }
                    if (foundBlock != null) {
                        this.affectedBlocks.add(foundBlock);
                    }
                }
            }
        }
    }
    
    @Override
    public void progress() {
        if (this.expireable == null) {
            this.setup();
        }
        this.toRevert.removeIf(tempBlock -> {
            if (tempBlock.getRevertTime() < System.currentTimeMillis()) {
                tempBlock.revertBlock();
            }
            return tempBlock.isReverted();
        });
        if (this.expireable.isExpired()) {
            if (this.toRevert.isEmpty()) {
                this.remove();
            }
            return;
        }
        this.affectedBlocks.forEach(block -> {
            final int rand = ThreadLocalRandom.current().nextInt(100);
            if (rand > 2) {
                return;
            }
            else {
                final BlockFace direction = (rand > 1) ? BlockFace.UP : BlockFace.SELF;
                if (!this.canUseBlock(block)) {
                    return;
                }
                else {
                    final Block targetBlock = block.getRelative(direction);
                    if (!this.canCreateTempBlock(targetBlock)) {
                        return;
                    }
                    else {
                        final TempBlock tempBlock2 = TempBlockManager.createTempBlock(targetBlock, (direction == BlockFace.SELF) ? Material.AIR : block.getType(), false, null, 300, false);
                        this.toRevert.add(tempBlock2);
                        if (ThreadLocalRandom.current().nextInt(100) < 2) {
                            EarthAbility.playEarthbendingSound(tempBlock2.getLocation());
                        }
                        return;
                    }
                }
            }
        });
        this.origin.getNearbyLivingEntities((double)this.radius).forEach(livingEntity -> {
            if (livingEntity != this.player) {
                if (!(livingEntity instanceof Player) || !GeneralMethods.isRegionProtectedFromBuild(this.player, "Seism", livingEntity.getLocation())) {
                    if (!this.movementHandlerMap.containsKey(livingEntity)) {
                        final MovementHandler handler = new MovementHandler(livingEntity, this);
                        handler.stopWithDuration(40L, "\u0417\u0435\u043c\u043b\u0435\u0442\u0440\u044f\u0441\u0435\u043d\u0438\u0435");
                        this.movementHandlerMap.put(livingEntity, handler);
                    }
                    livingEntity.addPotionEffect(this.slowness);
                }
            }
        });
    }
    
    private boolean canUseBlock(final Block block) {
        return block.getType().isSolid() && !GeneralMethods.NON_BREAKABLE_SET.contains(block.getType()) && !TempBlockManager.isTempBlock(block) && !GeneralMethods.isRegionProtectedFromBuild(this.player, block.getLocation()) && !this.isSpecialBlock(block.getType());
    }
    
    private boolean isSpecialBlock(final Material material) {
        return material == Material.END_PORTAL_FRAME || material == Material.END_PORTAL || material == Material.NETHER_PORTAL || material == Material.END_GATEWAY || material == Material.COMMAND_BLOCK || material == Material.CHAIN_COMMAND_BLOCK || material == Material.REPEATING_COMMAND_BLOCK || material == Material.STRUCTURE_BLOCK || material == Material.JIGSAW || material == Material.SPAWNER || material == Material.REDSTONE_WIRE || material == Material.REDSTONE_TORCH || material == Material.REDSTONE_WALL_TORCH || material == Material.REDSTONE_BLOCK || material == Material.REDSTONE_LAMP || material == Material.REDSTONE_ORE || material == Material.REPEATER || material == Material.COMPARATOR || material == Material.PISTON || material == Material.STICKY_PISTON || material == Material.PISTON_HEAD || material == Material.MOVING_PISTON || material == Material.LEVER || material == Material.STONE_BUTTON || material == Material.OAK_BUTTON || material == Material.SPRUCE_BUTTON || material == Material.BIRCH_BUTTON || material == Material.JUNGLE_BUTTON || material == Material.ACACIA_BUTTON || material == Material.DARK_OAK_BUTTON || material == Material.CRIMSON_BUTTON || material == Material.WARPED_BUTTON || material == Material.POLISHED_BLACKSTONE_BUTTON || material == Material.STONE_PRESSURE_PLATE || material == Material.OAK_PRESSURE_PLATE || material == Material.SPRUCE_PRESSURE_PLATE || material == Material.BIRCH_PRESSURE_PLATE || material == Material.JUNGLE_PRESSURE_PLATE || material == Material.ACACIA_PRESSURE_PLATE || material == Material.DARK_OAK_PRESSURE_PLATE || material == Material.CRIMSON_PRESSURE_PLATE || material == Material.WARPED_PRESSURE_PLATE || material == Material.POLISHED_BLACKSTONE_PRESSURE_PLATE || material == Material.HEAVY_WEIGHTED_PRESSURE_PLATE || material == Material.LIGHT_WEIGHTED_PRESSURE_PLATE || material == Material.OBSERVER || material == Material.DAYLIGHT_DETECTOR || material == Material.DISPENSER || material == Material.DROPPER || material == Material.HOPPER || material == Material.RAIL || material == Material.POWERED_RAIL || material == Material.DETECTOR_RAIL || material == Material.ACTIVATOR_RAIL || material == Material.IRON_DOOR || material == Material.IRON_TRAPDOOR || material == Material.NOTE_BLOCK || material == Material.JUKEBOX || material == Material.TRIPWIRE_HOOK || material == Material.TRIPWIRE || material == Material.TARGET;
    }
    
    private boolean canCreateTempBlock(final Block block) {
        return !GeneralMethods.NON_BREAKABLE_SET.contains(block.getType()) && !this.isSpecialBlock(block.getType()) && !TempBlockManager.isTempBlock(block) && !GeneralMethods.isRegionProtectedFromBuild(this.player, block.getLocation());
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    @Override
    public Location getLocation() {
        return this.origin;
    }
    
    @Override
    public SeismConfig getSkillConfig() {
        return SeismConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.U;
    }
}
