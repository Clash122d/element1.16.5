// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import org.bukkit.block.Block;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.EarthenWallConfig;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.concurrent.ThreadLocalRandom;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.Material;
import java.util.List;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthenWall extends EarthAbility implements Upgradeable
{
    int level;
    static final List<Material> OVERGROUND_MATERIALS;
    static final List<Material> UNDERGROUND_MATERIALS;
    Location location;
    int distance;
    long cooldown;
    int millisToRemoveBlocks;
    
    public EarthenWall(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.distance = 3;
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.millisToRemoveBlocks = this.getSkillConfig().getDuration(this.level);
        this.location = player.getLocation().subtract(0.0, 1.0, 0.0);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "EarthenWall", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.start();
    }
    
    @Override
    public void progress() {
        final Location eyeLoc = this.player.getEyeLocation();
        final float originYaw = eyeLoc.getYaw();
        for (int yaw = -90; yaw < 90; yaw += 15) {
            eyeLoc.setYaw(originYaw + yaw);
            final Vector direction = eyeLoc.getDirection().setY(0).normalize();
            final int maxSafeDistance = this.findMaxDistanceToObstacle(this.player.getLocation(), direction);
            if (maxSafeDistance >= 1) {
                final int actualDistance = Math.min(this.distance, maxSafeDistance);
                for (int height = (int)Math.round((90 - Math.abs(yaw)) / 30.0), h = -height; h < height; ++h) {
                    final Location block = this.player.getLocation().add(direction.clone().multiply(actualDistance)).add(0.0, (double)h, 0.0);
                    if (!GeneralMethods.NON_BREAKABLE_SET.contains(block.getBlock().getType())) {
                        if (!GeneralMethods.isRegionProtectedFromBuild(this.player, block.getBlock().getLocation())) {
                            final List<Material> materials = (h >= 0) ? EarthenWall.OVERGROUND_MATERIALS : EarthenWall.UNDERGROUND_MATERIALS;
                            final Material material = materials.get(ThreadLocalRandom.current().nextInt(materials.size()));
                            TempBlockManager.createTempBlock(block.getBlock(), material, true, __ -> {}, this.millisToRemoveBlocks);
                        }
                    }
                }
            }
        }
        EarthAbility.playEarthbendingSound(this.location);
        this.remove();
    }
    
    private int findMaxDistanceToObstacle(final Location startLocation, final Vector direction) {
        for (int dist = 1; dist <= this.distance; ++dist) {
            final Location checkLocation = startLocation.clone().add(direction.clone().multiply(dist));
            if (this.hasObstacleAt(checkLocation)) {
                return dist - 1;
            }
        }
        return this.distance;
    }
    
    private boolean hasObstacleAt(final Location location) {
        for (int h = -2; h <= 2; ++h) {
            final Location checkLoc = location.clone().add(0.0, (double)h, 0.0);
            final Material blockType = checkLoc.getBlock().getType();
            if (GeneralMethods.NON_BREAKABLE_SET.contains(blockType)) {
                return true;
            }
        }
        return false;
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
        return this.location;
    }
    
    @Override
    public EarthenWallConfig getSkillConfig() {
        return EarthenWallConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    static {
        OVERGROUND_MATERIALS = List.of(Material.STONE, Material.COBBLESTONE, Material.MOSSY_COBBLESTONE);
        UNDERGROUND_MATERIALS = List.of(Material.DIRT, Material.COARSE_DIRT);
    }
}
