// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.SandTrapConfig;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.util.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class SandTrap extends EarthAbility implements Upgradeable
{
    int level;
    private static final String[][] SHAPE;
    private final int maxRange;
    private final long cooldown;
    private final int removeSandCooldown = 10000;
    private final int spawnHeight = 2;
    private int currentLayer;
    private LivingEntity target;
    private Location location;
    
    public SandTrap(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.maxRange = this.getSkillConfig().getActivationRange(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.currentLayer = 0;
        this.target = (LivingEntity)player;
        if (!this.isPlayerCanBend()) {
            return;
        }
        final Entity targetEntity = player.getTargetEntity(this.maxRange);
        if (!(targetEntity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity livingEntity = (LivingEntity)targetEntity;
        final Location targetLocation = livingEntity.getLocation();
        if (GeneralMethods.isRegionProtectedFromBuild(player, "SandTrap", targetLocation)) {
            return;
        }
        if (!this.canPlaceBlocksInArea(targetLocation)) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.target = livingEntity;
        this.location = targetLocation;
        this.start();
    }
    
    private boolean canPlaceBlocksInArea(final Location centerLocation) {
        for (int layer = 0; layer < SandTrap.SHAPE.length; ++layer) {
            for (int zLen = SandTrap.SHAPE[layer].length, z = 0; z < zLen; ++z) {
                for (int xLen = SandTrap.SHAPE[layer][z].length(), x = 0; x < xLen; ++x) {
                    if (SandTrap.SHAPE[layer][z].charAt(x) == 'X') {
                        final Location blockLocation = centerLocation.clone().add((double)(x - xLen / 2), (double)(2 + layer), (double)(z - zLen / 2));
                        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "SandTrap", blockLocation)) {
                            return false;
                        }
                        if (!GeneralMethods.isBreakable(blockLocation.getBlock().getType())) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public void progress() {
        if (this.currentLayer == SandTrap.SHAPE.length) {
            EarthAbility.playEarthbendingSound(this.location);
            this.remove();
            return;
        }
        for (int zLen = SandTrap.SHAPE[this.currentLayer].length, z = 0; z < zLen; ++z) {
            for (int xLen = SandTrap.SHAPE[this.currentLayer][z].length(), x = 0; x < xLen; ++x) {
                if (SandTrap.SHAPE[this.currentLayer][z].charAt(x) == 'X') {
                    final Location blockLocation = this.location.clone().add((double)(x - xLen / 2), (double)(2 + this.currentLayer), (double)(z - zLen / 2)).toCenterLocation();
                    if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "SandTrap", blockLocation)) {
                        GeneralMethods.spawnFallingBlock(blockLocation, Material.SAND, (byte)0, (Consumer<EntityChangeBlockEvent>)(onForm -> {
                            onForm.setCancelled(true);
                            onForm.getEntity().remove();
                            if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "SandTrap", onForm.getBlock().getLocation())) {
                                TempBlockManager.createTempBlock(onForm.getBlock(), Material.SAND, true, block -> {}, 10000).setSuffocate(true);
                            }
                        })).setDropItem(false);
                    }
                }
            }
        }
        ++this.currentLayer;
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
        return this.target.getLocation();
    }
    
    @Override
    public SandTrapConfig getSkillConfig() {
        return SandTrapConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    static {
        SHAPE = new String[][] { { "   ", " X ", "   " }, { " X ", "XXX", " X " } };
    }
}
