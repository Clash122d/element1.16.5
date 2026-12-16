// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.WolfPitConfig;
import org.bukkit.util.RayTraceResult;
import org.bukkit.block.Block;
import java.util.concurrent.ThreadLocalRandom;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class WolfPit extends EarthAbility implements Upgradeable
{
    int level;
    Location origin;
    long cooldown;
    long duration;
    int width;
    int height;
    int deep;
    int currentDeep;
    Mode mode;
    float yaw;
    
    public WolfPit(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.width = 3;
        this.height = 5;
        this.deep = this.getSkillConfig().getLength(this.level);
        this.currentDeep = 0;
        if (!this.trySetCooldown()) {
            return;
        }
        this.origin = player.getLocation();
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.mode == null) {
            this.setup();
        }
        if (++this.currentDeep > this.deep) {
            this.remove();
            return;
        }
        if (this.mode == Mode.OVERGROUND) {
            for (int w = (int)(-Math.floor(this.width / 2.0)); w < Math.ceil(this.width / 2.0); ++w) {
                for (int h = 0; h < this.height; ++h) {
                    this.replaceWithAir(w, h);
                }
            }
        }
        else {
            for (int w = (int)(-Math.floor(this.width / 2.0)); w < Math.ceil(this.width / 2.0); ++w) {
                for (int h = -this.height; h < 0; ++h) {
                    if (this.currentDeep >= Math.abs(h)) {
                        this.replaceWithAir(w, h);
                    }
                }
            }
        }
    }
    
    private void replaceWithAir(final int w, final int h) {
        final Block bl = this.origin.clone().add(VectorUtils.rotateVector(new Vector(w, h, this.currentDeep), this.yaw, 0.0f)).getBlock();
        if (!this.canManipulateBlock(bl)) {
            return;
        }
        if (!GeneralMethods.isRegionProtectedFromBuild(this.player, bl.getLocation())) {
            TempBlockManager.createTempBlock(bl, Material.AIR, true, block -> {}, (int)this.duration);
            if (ThreadLocalRandom.current().nextInt(100) < 4) {
                EarthAbility.playEarthbendingSound(this.origin);
            }
        }
    }
    
    private boolean canManipulateBlock(final Block block) {
        return GeneralMethods.isBreakable(block.getType()) && this.isEarthbendable(block) && !TempBlockManager.isTempBlock(block);
    }
    
    private void setup() {
        final Location eyeLocation = this.player.getEyeLocation();
        eyeLocation.setPitch(0.0f);
        eyeLocation.setYaw((float)roundYawToDirection(eyeLocation.getYaw()));
        this.yaw = eyeLocation.getYaw() - 90.0f;
        final RayTraceResult rayTraceResult = eyeLocation.getWorld().rayTraceBlocks(eyeLocation, eyeLocation.getDirection(), 5.0);
        if (rayTraceResult != null && rayTraceResult.getHitBlock() != null) {
            this.mode = Mode.OVERGROUND;
        }
        else {
            this.mode = Mode.UNDERGROUND;
        }
    }
    
    public static int roundYawToDirection(float yaw) {
        yaw %= 360.0f;
        if (yaw < 0.0f) {
            yaw += 360.0f;
        }
        final int[] directions = { 0, 90, 180, 270, 360 };
        int closest = directions[0];
        float minDiff = Math.abs(yaw - closest);
        for (int i = 1; i < directions.length; ++i) {
            final float diff = Math.abs(yaw - directions[i]);
            if (diff < minDiff) {
                minDiff = diff;
                closest = directions[i];
            }
        }
        if (closest == 360) {
            return 0;
        }
        return closest;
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
        return this.origin;
    }
    
    @Override
    public WolfPitConfig getSkillConfig() {
        return WolfPitConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.E;
    }
    
    enum Mode
    {
        OVERGROUND, 
        UNDERGROUND;
    }
}
