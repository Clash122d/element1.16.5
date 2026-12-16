// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.multiabilities;

import lombok.Generated;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.TempPotionEffect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.IceAbility;

public class WaterArmsFreeze extends IceAbility
{
    private boolean cancelled;
    private boolean usageCooldownEnabled;
    private int iceRange;
    private int distanceTravelled;
    private double iceDamage;
    private long usageCooldown;
    private WaterArms.Arm arm;
    private Location location;
    private Vector direction;
    private WaterArms waterArms;
    
    public WaterArmsFreeze(final Player player) {
        super(player);
        this.usageCooldownEnabled = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Enabled");
        this.iceRange = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Freeze.Range");
        this.iceDamage = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Freeze.Damage");
        this.usageCooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Freeze");
        this.direction = player.getEyeLocation().getDirection();
        this.createInstance();
    }
    
    private void createInstance() {
        this.waterArms = CoreAbility.getAbility(this.player, WaterArms.class);
        if (this.waterArms != null) {
            this.waterArms.switchPreferredArm();
            this.arm = this.waterArms.getActiveArm();
            if (this.arm.equals(WaterArms.Arm.LEFT)) {
                if (this.waterArms.isLeftArmCooldown() || this.bPlayer.isOnCooldown("WaterArms_LEFT")) {
                    return;
                }
                if (this.usageCooldownEnabled) {
                    this.bPlayer.addCooldown("WaterArms_LEFT", this.usageCooldown);
                }
                this.waterArms.setLeftArmCooldown(true);
            }
            if (this.arm.equals(WaterArms.Arm.RIGHT)) {
                if (this.waterArms.isRightArmCooldown() || this.bPlayer.isOnCooldown("WaterArms_RIGHT")) {
                    return;
                }
                if (this.usageCooldownEnabled) {
                    this.bPlayer.addCooldown("WaterArms_RIGHT", this.usageCooldown);
                }
                this.waterArms.setRightArmCooldown(true);
            }
            final Vector dir = this.player.getLocation().getDirection();
            this.location = this.waterArms.getActiveArmEnd().add(dir.normalize().multiply(1));
            this.direction = GeneralMethods.getDirection(this.location, GeneralMethods.getTargetedLocation(this.player, this.iceRange, Material.WATER, Material.ICE, Material.PACKED_ICE)).normalize();
            this.start();
        }
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.distanceTravelled > this.iceRange) {
            this.remove();
            return;
        }
        if (this.distanceTravelled >= 5 && !this.cancelled) {
            this.cancelled = true;
            if (CoreAbility.hasAbility(this.player, WaterArms.class)) {
                if (this.arm.equals(WaterArms.Arm.LEFT)) {
                    this.waterArms.setLeftArmCooldown(false);
                }
                else {
                    this.waterArms.setRightArmCooldown(false);
                }
                this.waterArms.setMaxIceBlasts(this.waterArms.getMaxIceBlasts() - 1);
            }
        }
        if (!this.canPlaceBlock(this.location.getBlock())) {
            this.remove();
            return;
        }
        this.progressIce();
    }
    
    private boolean canPlaceBlock(final Block block) {
        return (ElementalAbility.isTransparent(this.player, block) || (ElementalAbility.isWater(block) && TempBlockManager.isTempBlock(block))) && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation());
    }
    
    private void progressIce() {
        ParticleEffect.SNOW_SHOVEL.display(this.location, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.05f, 5);
        TempBlockManager.createTempBlock(this.location.getBlock(), Material.ICE).setRevertTime(10L);
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.5)) {
            if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                DamageHandler.damageEntity(entity, this.iceDamage, this);
                final PotionEffect effect = new PotionEffect(PotionEffectType.SLOW, 40, 2);
                new TempPotionEffect((LivingEntity)entity, effect);
                this.remove();
                return;
            }
        }
        for (int i = 0; i < 2; ++i) {
            this.location = this.location.add(this.direction.clone().multiply(1));
            if (!this.canPlaceBlock(this.location.getBlock())) {
                return;
            }
            ++this.distanceTravelled;
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (CoreAbility.hasAbility(this.player, WaterArms.class) && !this.cancelled) {
            if (this.arm.equals(WaterArms.Arm.LEFT)) {
                this.waterArms.setLeftArmCooldown(false);
            }
            else {
                this.waterArms.setRightArmCooldown(false);
            }
            this.waterArms.setMaxIceBlasts(this.waterArms.getMaxIceBlasts() - 1);
        }
    }
    
    @Override
    public String getName() {
        return "WaterArmsFreeze";
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public long getCooldown() {
        return this.usageCooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @Generated
    public void setUsageCooldownEnabled(final boolean usageCooldownEnabled) {
        this.usageCooldownEnabled = usageCooldownEnabled;
    }
    
    @Generated
    public void setIceRange(final int iceRange) {
        this.iceRange = iceRange;
    }
    
    @Generated
    public void setDistanceTravelled(final int distanceTravelled) {
        this.distanceTravelled = distanceTravelled;
    }
    
    @Generated
    public void setIceDamage(final double iceDamage) {
        this.iceDamage = iceDamage;
    }
    
    @Generated
    public void setUsageCooldown(final long usageCooldown) {
        this.usageCooldown = usageCooldown;
    }
    
    @Generated
    public void setArm(final WaterArms.Arm arm) {
        this.arm = arm;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    @Generated
    public void setWaterArms(final WaterArms waterArms) {
        this.waterArms = waterArms;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public boolean isUsageCooldownEnabled() {
        return this.usageCooldownEnabled;
    }
    
    @Generated
    public int getIceRange() {
        return this.iceRange;
    }
    
    @Generated
    public int getDistanceTravelled() {
        return this.distanceTravelled;
    }
    
    @Generated
    public double getIceDamage() {
        return this.iceDamage;
    }
    
    @Generated
    public long getUsageCooldown() {
        return this.usageCooldown;
    }
    
    @Generated
    public WaterArms.Arm getArm() {
        return this.arm;
    }
    
    @Generated
    public Vector getDirection() {
        return this.direction;
    }
    
    @Generated
    public WaterArms getWaterArms() {
        return this.waterArms;
    }
}
