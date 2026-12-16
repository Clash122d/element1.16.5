// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.HarvestConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Sound;
import org.bukkit.Material;
import org.bukkit.Particle;
import java.util.Collection;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import java.util.Random;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class Harvest extends PlantAbility implements Upgradeable
{
    private final int level;
    private final int radius;
    private final long cooldown;
    private static final Random random;
    
    public Harvest(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.radius = this.getSkillConfig().getRadius(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Harvest", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        final Block targetLeaves = this.getTargetLeaves();
        if (targetLeaves == null) {
            return;
        }
        this.harvestLeaves(targetLeaves);
        this.remove();
    }
    
    private Block getTargetLeaves() {
        final Location center = this.player.getLocation();
        for (int x = -3; x <= 3; ++x) {
            for (int y = -2; y <= 2; ++y) {
                for (int z = -3; z <= 3; ++z) {
                    final Block block = center.clone().add((double)x, (double)y, (double)z).getBlock();
                    if (this.isLeavesBlock(block)) {
                        return block;
                    }
                }
            }
        }
        return null;
    }
    
    private boolean isLeavesBlock(final Block block) {
        return block.getType().name().contains("LEAVES");
    }
    
    private void harvestLeaves(final Block centerBlock) {
        final List<Block> leavesBlocks = new ArrayList<Block>();
        final List<ItemStack> drops = new ArrayList<ItemStack>();
        final Location centerLoc = centerBlock.getLocation();
        for (int x = -this.radius; x <= this.radius; ++x) {
            for (int y = -this.radius; y <= this.radius; ++y) {
                for (int z = -this.radius; z <= this.radius; ++z) {
                    final Block block = centerLoc.clone().add((double)x, (double)y, (double)z).getBlock();
                    if (this.isLeavesBlock(block)) {
                        leavesBlocks.add(block);
                        drops.addAll(this.getLeavesDrop(block));
                        Particle.BLOCK_CRACK.builder().location(block.getLocation().add(0.5, 0.5, 0.5)).count(8).data((Object)block.getBlockData()).spawn();
                    }
                }
            }
        }
        for (final Block block2 : leavesBlocks) {
            block2.setType(Material.AIR);
        }
        final Location dropLocation = this.player.getLocation();
        for (final ItemStack item : drops) {
            if (this.player.getInventory().firstEmpty() != -1) {
                this.player.getInventory().addItem(new ItemStack[] { item });
            }
            else {
                dropLocation.getWorld().dropItem(dropLocation, item);
            }
        }
        this.player.getWorld().playSound(this.player.getLocation(), Sound.BLOCK_GRASS_BREAK, 1.0f, 0.8f);
    }
    
    private List<ItemStack> getLeavesDrop(final Block leavesBlock) {
        final List<ItemStack> drops = new ArrayList<ItemStack>();
        final Material leavesType = leavesBlock.getType();
        if (Harvest.random.nextInt(50) == 0) {
            drops.add(new ItemStack(Material.STICK));
        }
        if (leavesType == Material.OAK_LEAVES && Harvest.random.nextInt(200) == 0) {
            drops.add(new ItemStack(Material.APPLE));
        }
        if (Harvest.random.nextInt(20) == 0) {
            final Material saplingType = this.getSaplingFromLeaves(leavesType);
            if (saplingType != null) {
                drops.add(new ItemStack(saplingType));
            }
        }
        return drops;
    }
    
    private Material getSaplingFromLeaves(final Material leavesType) {
        switch (leavesType) {
            case OAK_LEAVES: {
                return Material.OAK_SAPLING;
            }
            case BIRCH_LEAVES: {
                return Material.BIRCH_SAPLING;
            }
            case SPRUCE_LEAVES: {
                return Material.SPRUCE_SAPLING;
            }
            case JUNGLE_LEAVES: {
                return Material.JUNGLE_SAPLING;
            }
            case ACACIA_LEAVES: {
                return Material.ACACIA_SAPLING;
            }
            case DARK_OAK_LEAVES: {
                return Material.DARK_OAK_SAPLING;
            }
            default: {
                return null;
            }
        }
    }
    
    private boolean hasPlantSource(final Player player, final double range) {
        final Location center = player.getLocation();
        for (int x = (int)(-range); x <= range; ++x) {
            for (int y = (int)(-range); y <= range; ++y) {
                for (int z = (int)(-range); z <= range; ++z) {
                    final Location loc = center.clone().add((double)x, (double)y, (double)z);
                    final Material type = loc.getBlock().getType();
                    if (ElementalAbility.isPlant(loc.getBlock()) || type == Material.GRASS_BLOCK || type == Material.DIRT || type.name().contains("LEAVES") || type.name().contains("LOG") || type.name().contains("WOOD")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public void progress() {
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
        return this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.F;
    }
    
    @Override
    public HarvestConfig getSkillConfig() {
        return HarvestConfig.getInstance();
    }
    
    static {
        random = new Random();
    }
}
