// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.WoodHarvestingConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Sound;
import org.bukkit.Particle;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class WoodHarvesting extends PlantAbility implements Upgradeable
{
    private final int level;
    private final int height;
    private final int width;
    private final long cooldown;
    
    public WoodHarvesting(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.height = this.getSkillConfig().getHeight(this.level);
        this.width = this.getSkillConfig().getWidth(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "WoodHarvesting", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        final Block targetBlock = this.getTargetWoodBlock();
        if (targetBlock == null) {
            return;
        }
        this.harvestWood(targetBlock);
        this.remove();
    }
    
    private Block getTargetWoodBlock() {
        final Location center = this.player.getLocation();
        for (int x = -3; x <= 3; ++x) {
            for (int y = -2; y <= 2; ++y) {
                for (int z = -3; z <= 3; ++z) {
                    final Block block = center.clone().add((double)x, (double)y, (double)z).getBlock();
                    if (this.isWoodBlock(block)) {
                        return block;
                    }
                }
            }
        }
        return null;
    }
    
    private boolean isWoodBlock(final Block block) {
        final Material type = block.getType();
        return type.name().contains("LOG") || type.name().contains("WOOD");
    }
    
    private void harvestWood(final Block startBlock) {
        final List<Block> woodBlocks = new ArrayList<Block>();
        final List<ItemStack> drops = new ArrayList<ItemStack>();
        final Location startLoc = startBlock.getLocation();
        for (int halfWidth = this.width / 2, x = -halfWidth; x <= halfWidth; ++x) {
            for (int y = 0; y < this.height; ++y) {
                for (int z = -halfWidth; z <= halfWidth; ++z) {
                    final Block block = startLoc.clone().add((double)x, (double)y, (double)z).getBlock();
                    if (this.isWoodBlock(block)) {
                        woodBlocks.add(block);
                        drops.add(new ItemStack(block.getType()));
                        Particle.BLOCK_CRACK.builder().location(block.getLocation().add(0.5, 0.5, 0.5)).count(10).data((Object)block.getBlockData()).spawn();
                    }
                }
            }
        }
        for (final Block block2 : woodBlocks) {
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
        this.player.getWorld().playSound(this.player.getLocation(), Sound.BLOCK_WOOD_BREAK, 1.0f, 1.0f);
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
        return SkillType.C;
    }
    
    @Override
    public WoodHarvestingConfig getSkillConfig() {
        return WoodHarvestingConfig.getInstance();
    }
}
