// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.water.FreezingWaveConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.util.Vector;
import org.bukkit.block.data.type.Snow;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class FreezingWave extends WaterAbility implements Upgradeable
{
    int level;
    int length;
    int width;
    int damage;
    int slownessLevel;
    int slownessDuration;
    long cooldown;
    Location startLocation;
    int currenLength;
    List<TempBlock> toRevert;
    
    public FreezingWave(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.length = this.getSkillConfig().getLength();
        this.width = this.getSkillConfig().getWidth();
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.slownessLevel = this.getSkillConfig().getSlownessLevel(this.level);
        this.slownessDuration = this.getSkillConfig().getSlownessDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.currenLength = 0;
        this.toRevert = new ArrayList<TempBlock>();
        if (GeneralMethods.isRegionProtectedFromBuild(player, "FreezingWave", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.startLocation = player.getEyeLocation().add(player.getEyeLocation().getDirection());
        this.start();
    }
    
    @Override
    public void progress() {
        TempBlock tempBlock = null;
        this.toRevert.removeIf(tempBlock -> {
            if (tempBlock.getRevertTime() < System.currentTimeMillis()) {
                tempBlock.revertBlock();
            }
            if (tempBlock.isReverted()) {
                GeneralMethods.getBottomBlock(tempBlock.getLocation()).ifPresent(block -> {
                    final Block snowBlock = block.getLocation().add(0.0, 1.0, 0.0).getBlock();
                    TempBlockManager.createTempBlock(snowBlock, Material.SNOW).setRevertTime(20000L);
                    ((Snow)snowBlock.getBlockData()).setLayers(1);
                    return;
                });
                return true;
            }
            else {
                return false;
            }
        });
        if (this.currenLength > this.length) {
            this.remove();
            return;
        }
        for (int j = 0; j < this.width; ++j) {
            final Location location = this.startLocation.toCenterLocation().add(VectorUtils.rotateVector(new Vector(this.currenLength, -1, j - (int)(0.5 * this.width)), (float)this.roundYawToDirection(this.startLocation.getYaw()), 0.0f));
            if (GeneralMethods.NON_BREAKABLE_SET.contains(location.getBlock().getType())) {
                return;
            }
            if (!GeneralMethods.isRegionProtectedFromBuild(this.player, location)) {
                tempBlock = TempBlockManager.createTempBlock(location.getBlock(), Material.ICE, true, 150, false);
                this.toRevert.add(tempBlock);
            }
            location.getNearbyLivingEntities(0.5).forEach(entity -> {
                if (this.player.getUniqueId().equals(entity.getUniqueId())) {
                    return;
                }
                else {
                    entity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, this.slownessDuration, this.slownessLevel - 1, false, false, false));
                    entity.damage((double)this.damage, (Entity)this.player);
                    return;
                }
            });
        }
        ++this.currenLength;
    }
    
    private int roundYawToDirection(float yaw) {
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
    public FreezingWaveConfig getSkillConfig() {
        return FreezingWaveConfig.getInstance();
    }
}
