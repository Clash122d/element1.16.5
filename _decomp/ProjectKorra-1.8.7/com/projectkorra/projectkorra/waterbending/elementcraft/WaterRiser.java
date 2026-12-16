// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.water.WaterRiserConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.util.Vector;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.HashSet;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterRiser extends WaterAbility implements Upgradeable
{
    int level;
    private static final Set<Material> blockedBlocks;
    private final Set<TempBlock> blocks;
    long duration;
    int maxHeight;
    int maxWaterColumnWidth;
    double speedVelocity;
    double heightVelocity;
    double heightScatter;
    long cooldown;
    long startRising;
    boolean hasGravity;
    private int configMaxActivationHeight;
    private int configMaxColumnHeight;
    private Location lastLocation;
    private static final double MAX_TELEPORT_DISTANCE = 10.0;
    private static final int MAX_ACTIVATION_HEIGHT = 30;
    private static final int MAX_WATER_COLUMN_HEIGHT = 25;
    
    public WaterRiser(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.blocks = new HashSet<TempBlock>();
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        if (!this.isPlayerCanBend()) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(player, "WaterRiser", player.getLocation())) {
            return;
        }
        final ConfigurationSection config = (ConfigurationSection)CoreAbility.getConfig();
        this.maxHeight = config.getInt("Abilities.Water.WaterRiser.MaxHeight", 10);
        this.maxWaterColumnWidth = config.getInt("Abilities.Water.WaterRiser.MaxWaterColumnWidth", 2) - 1;
        this.speedVelocity = config.getDouble("Abilities.Water.WaterRiser.SpeedVelocity", 0.2);
        this.heightVelocity = config.getDouble("Abilities.Water.WaterRiser.HeightVelocity", 0.45);
        this.heightScatter = config.getDouble("Abilities.Water.WaterRiser.HeightScatter", 1.25);
        this.configMaxActivationHeight = config.getInt("Abilities.Water.WaterRiser.MaxActivationHeight", 30);
        this.configMaxColumnHeight = config.getInt("Abilities.Water.WaterRiser.MaxWaterColumnHeight", 25);
        final Block bottomBlock = GeneralMethods.getBottomBlock(player).orElse(null);
        if (bottomBlock == null) {
            return;
        }
        if (!this.canActivateAtLocation(bottomBlock)) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.startRising = System.currentTimeMillis();
        this.hasGravity = player.hasGravity();
        this.lastLocation = player.getLocation().clone();
        player.setGravity(false);
        this.start();
    }
    
    private boolean canActivateAtLocation(final Block bottomBlock) {
        if (this.player.getWorld().getEnvironment() == World.Environment.NETHER) {
            return false;
        }
        if (WaterRiser.blockedBlocks.contains(bottomBlock.getType())) {
            return false;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "WaterRiser", bottomBlock.getLocation())) {
            return false;
        }
        final double heightDifference = this.player.getLocation().getY() - bottomBlock.getLocation().getY();
        return heightDifference <= this.configMaxActivationHeight;
    }
    
    private boolean hasTeleported(final Location currentLocation) {
        if (this.lastLocation == null) {
            return false;
        }
        if (!this.lastLocation.getWorld().equals(currentLocation.getWorld())) {
            return true;
        }
        final double distance = this.lastLocation.distance(currentLocation);
        return distance > 10.0;
    }
    
    @Override
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.isDead()) {
            this.cleanupAndRemove();
            return;
        }
        final Location currentLocation = this.player.getLocation();
        if (this.hasTeleported(currentLocation)) {
            this.cleanupAndRemove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "WaterRiser", currentLocation)) {
            this.cleanupAndRemove();
            return;
        }
        final boolean isExpired = this.startRising + this.duration <= System.currentTimeMillis();
        final boolean isChanged = !(this.getBendingPlayer().getBoundAbility() instanceof WaterRiser);
        if (isExpired || isChanged) {
            this.cleanupAndRemove();
            return;
        }
        if (Bukkit.getCurrentTick() % 4 != 0) {
            this.lastLocation = currentLocation.clone();
            return;
        }
        this.blocks.forEach(TempBlock::revertBlock);
        this.blocks.clear();
        final Block block = GeneralMethods.getBottomBlock(this.player).orElse(null);
        if (block == null || WaterRiser.blockedBlocks.contains(block.getType())) {
            this.cleanupAndRemove();
            return;
        }
        final double heightDifference = currentLocation.getY() - block.getLocation().getY();
        if (heightDifference > this.configMaxActivationHeight) {
            this.cleanupAndRemove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "WaterRiser", block.getLocation())) {
            this.cleanupAndRemove();
            return;
        }
        this.updatePlayerVelocity(block, currentLocation);
        this.createWaterColumn(currentLocation, block);
        this.lastLocation = currentLocation.clone();
    }
    
    private void updatePlayerVelocity(final Block block, final Location currentLocation) {
        final Vector playerVelocity = this.player.getVelocity();
        final Vector additionalVelocity = currentLocation.getDirection().multiply(this.speedVelocity);
        if (block.getType() == Material.WATER) {
            additionalVelocity.multiply(2);
        }
        playerVelocity.add(additionalVelocity);
        final int playerBlockY = currentLocation.getBlockY();
        final double overheightDistance = playerBlockY - block.getLocation().getBlockY() - this.maxHeight;
        if (this.player.isSneaking() || overheightDistance > this.heightScatter) {
            playerVelocity.setY(-this.heightVelocity);
        }
        else if (Math.abs(overheightDistance) <= this.heightScatter) {
            playerVelocity.setY(0);
        }
        else {
            playerVelocity.setY(this.heightVelocity);
        }
        this.player.setVelocity(playerVelocity);
    }
    
    private void createWaterColumn(final Location playerLocation, final Block bottomBlock) {
        final Location workLocation = playerLocation.clone();
        double currentRange = 0.0;
        final int maxY = playerLocation.getBlockY();
        for (int minY = Math.max(bottomBlock.getLocation().getBlockY() + 1, maxY - this.configMaxColumnHeight), y = maxY; y > minY; --y) {
            workLocation.setY((double)y);
            for (double rangeX = -currentRange; rangeX <= currentRange; ++rangeX) {
                for (double rangeZ = -currentRange; rangeZ <= currentRange; ++rangeZ) {
                    final Location waterLocation = workLocation.clone().add(rangeX, 0.0, rangeZ);
                    if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "WaterRiser", waterLocation)) {
                        final Block targetBlock = waterLocation.getBlock();
                        if (this.canReplaceBlock(targetBlock)) {
                            final TempBlock tempBlock = TempBlockManager.createTempBlock(targetBlock, Material.WATER, true, 1000, false);
                            if (tempBlock != null) {
                                this.blocks.add(tempBlock);
                            }
                        }
                    }
                }
            }
            currentRange = Math.min(currentRange + 0.5, this.maxWaterColumnWidth);
        }
    }
    
    private boolean canReplaceBlock(final Block block) {
        final Material type = block.getType();
        return (!type.isSolid() || this.canReplaceSolidBlock(type)) && !GeneralMethods.NON_BREAKABLE_SET.contains(type);
    }
    
    private boolean canReplaceSolidBlock(final Material material) {
        return material.name().contains("GRASS") || material.name().contains("FLOWER") || material.name().contains("SAPLING") || material == Material.SNOW || material == Material.SNOW_BLOCK;
    }
    
    private void cleanupAndRemove() {
        this.blocks.forEach(TempBlock::revertBlock);
        this.blocks.clear();
        if (this.player != null && this.player.isOnline()) {
            this.player.setGravity(this.hasGravity);
        }
        this.remove();
    }
    
    @Override
    public void remove() {
        super.remove();
        if (!this.blocks.isEmpty()) {
            this.blocks.forEach(TempBlock::revertBlock);
            this.blocks.clear();
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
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
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    @Override
    public WaterRiserConfig getSkillConfig() {
        return WaterRiserConfig.getInstance();
    }
    
    static {
        blockedBlocks = Set.of(Material.LAVA, Material.SOUL_SAND, Material.MAGMA_BLOCK);
    }
}
