// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.NatureForcesConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.TreeType;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Ageable;
import org.bukkit.block.Block;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class NatureForces extends PlantAbility implements Upgradeable
{
    private final int level;
    private final int radius;
    private final long cooldown;
    
    public NatureForces(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.radius = this.getSkillConfig().getRadius(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "NatureForces", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        this.growPlants();
        this.remove();
    }
    
    private void growPlants() {
        final Location center = this.player.getLocation();
        for (int x = -this.radius; x <= this.radius; ++x) {
            for (int y = -this.radius; y <= this.radius; ++y) {
                for (int z = -this.radius; z <= this.radius; ++z) {
                    final Location loc = center.clone().add((double)x, (double)y, (double)z);
                    final Block block = loc.getBlock();
                    if (block.getType() == Material.DIRT || block.getType() == Material.GRASS_BLOCK) {
                        final Block above = block.getRelative(0, 1, 0);
                        if (above.getType() == Material.AIR) {
                            above.setType(Material.GRASS);
                            Particle.VILLAGER_HAPPY.builder().location(above.getLocation().add(0.5, 0.5, 0.5)).count(5).spawn();
                        }
                    }
                    else if (this.isGrowableCrop(block)) {
                        this.growCrop(block);
                        Particle.VILLAGER_HAPPY.builder().location(block.getLocation().add(0.5, 0.5, 0.5)).count(3).spawn();
                    }
                }
            }
        }
    }
    
    private boolean isGrowableCrop(final Block block) {
        final Material type = block.getType();
        return type == Material.WHEAT || type == Material.CARROTS || type == Material.POTATOES || type == Material.BEETROOTS || type == Material.COCOA || type == Material.NETHER_WART || type == Material.SWEET_BERRY_BUSH || type.name().contains("SAPLING");
    }
    
    private void growCrop(final Block block) {
        final BlockData data = block.getBlockData();
        if (data instanceof final Ageable ageable) {
            if (ageable.getAge() < ageable.getMaximumAge()) {
                ageable.setAge(ageable.getMaximumAge());
                block.setBlockData((BlockData)ageable);
            }
        }
        else if (block.getType().name().contains("SAPLING")) {
            final Location saplingLoc = block.getLocation();
            final Material saplingType = block.getType();
            block.setType(Material.AIR);
            saplingLoc.getWorld().generateTree(saplingLoc, (saplingType == Material.OAK_SAPLING) ? TreeType.TREE : ((saplingType == Material.BIRCH_SAPLING) ? TreeType.BIRCH : ((saplingType == Material.SPRUCE_SAPLING) ? TreeType.REDWOOD : ((saplingType == Material.JUNGLE_SAPLING) ? TreeType.JUNGLE : ((saplingType == Material.ACACIA_SAPLING) ? TreeType.ACACIA : ((saplingType == Material.DARK_OAK_SAPLING) ? TreeType.DARK_OAK : TreeType.TREE))))));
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
        return SkillType.B;
    }
    
    @Override
    public NatureForcesConfig getSkillConfig() {
        return NatureForcesConfig.getInstance();
    }
}
