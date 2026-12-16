// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.avatar;

import lombok.Generated;
import org.bukkit.Location;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.PotionEffectUtils;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import java.time.Duration;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AvatarAbility;

public class AvatarState extends AvatarAbility
{
    private final Long startedTime;
    private boolean regenEnabled;
    private boolean speedEnabled;
    private boolean resistanceEnabled;
    private boolean fireResistanceEnabled;
    private int regenPower;
    private int speedPower;
    private int resistancePower;
    private int fireResistancePower;
    @Attribute("Duration")
    private long duration;
    @Attribute("Cooldown")
    private long cooldown;
    private double factor;
    
    public AvatarState(final Player player) {
        super(player);
        this.startedTime = System.currentTimeMillis();
        final AvatarState old = CoreAbility.getAbility(player, AvatarState.class);
        if (old != null) {
            old.remove();
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.regenEnabled = CoreAbility.getConfig().getBoolean("Abilities.Avatar.AvatarState.PotionEffects.Regeneration.Enabled");
        this.speedEnabled = CoreAbility.getConfig().getBoolean("Abilities.Avatar.AvatarState.PotionEffects.Speed.Enabled");
        this.resistanceEnabled = CoreAbility.getConfig().getBoolean("Abilities.Avatar.AvatarState.PotionEffects.DamageResistance.Enabled");
        this.fireResistanceEnabled = CoreAbility.getConfig().getBoolean("Abilities.Avatar.AvatarState.PotionEffects.FireResistance.Enabled");
        this.regenPower = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.PotionEffects.Regeneration.Power") - 1;
        this.speedPower = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.PotionEffects.Speed.Power") - 1;
        this.resistancePower = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.PotionEffects.DamageResistance.Power") - 1;
        this.fireResistancePower = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.PotionEffects.FireResistance.Power") - 1;
        this.duration = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Duration");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Cooldown");
        this.factor = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.PowerMultiplier");
        AvatarAbility.playAvatarSound(player.getLocation());
        this.removeEffects();
        this.start();
        this.bPlayer.addCooldown(this);
    }
    
    public static double getValue(final double value) {
        final double factor = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.PowerMultiplier");
        return factor * value;
    }
    
    public static int getValue(final int value) {
        return (int)getValue((double)value);
    }
    
    public static double getValue(final double value, final Player player) {
        final AvatarState avatarState = CoreAbility.getAbility(player, AvatarState.class);
        if (avatarState != null) {
            return avatarState.getFactor() * value;
        }
        return value;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.duration != 0L && System.currentTimeMillis() - this.startedTime > this.duration) {
            this.remove();
            return;
        }
        this.removeEffects();
        if (System.currentTimeMillis() - this.startedTime <= Duration.ofSeconds(5L).toMillis()) {
            this.bPlayer.removeAllPossibleControls(1);
        }
        this.addPotionEffects();
    }
    
    @Override
    public void remove() {
        if (this.player.getHealth() > 6.0) {
            this.player.setHealth(6.0);
        }
        super.remove();
    }
    
    private void addPotionEffects() {
        final int duration = 70;
        if (this.regenEnabled) {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 70, this.regenPower));
        }
        if (this.speedEnabled) {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 70, this.speedPower));
        }
        if (this.resistanceEnabled) {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 70, this.resistancePower));
        }
        if (this.fireResistanceEnabled) {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 70, this.fireResistancePower));
        }
    }
    
    private void removeEffects() {
        for (final PotionEffect potionEffect : this.player.getActivePotionEffects()) {
            final PotionEffectType potionEffectType = potionEffect.getType();
            if (PotionEffectUtils.isHarmfulEffect(potionEffectType)) {
                this.player.removePotionEffect(potionEffectType);
            }
        }
    }
    
    @Override
    public String getName() {
        return "AvatarState";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Generated
    public Long getStartedTime() {
        return this.startedTime;
    }
    
    @Generated
    public boolean isRegenEnabled() {
        return this.regenEnabled;
    }
    
    @Generated
    public boolean isSpeedEnabled() {
        return this.speedEnabled;
    }
    
    @Generated
    public boolean isResistanceEnabled() {
        return this.resistanceEnabled;
    }
    
    @Generated
    public boolean isFireResistanceEnabled() {
        return this.fireResistanceEnabled;
    }
    
    @Generated
    public int getRegenPower() {
        return this.regenPower;
    }
    
    @Generated
    public int getSpeedPower() {
        return this.speedPower;
    }
    
    @Generated
    public int getResistancePower() {
        return this.resistancePower;
    }
    
    @Generated
    public int getFireResistancePower() {
        return this.fireResistancePower;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public double getFactor() {
        return this.factor;
    }
    
    @Generated
    public void setRegenEnabled(final boolean regenEnabled) {
        this.regenEnabled = regenEnabled;
    }
    
    @Generated
    public void setSpeedEnabled(final boolean speedEnabled) {
        this.speedEnabled = speedEnabled;
    }
    
    @Generated
    public void setResistanceEnabled(final boolean resistanceEnabled) {
        this.resistanceEnabled = resistanceEnabled;
    }
    
    @Generated
    public void setFireResistanceEnabled(final boolean fireResistanceEnabled) {
        this.fireResistanceEnabled = fireResistanceEnabled;
    }
    
    @Generated
    public void setRegenPower(final int regenPower) {
        this.regenPower = regenPower;
    }
    
    @Generated
    public void setSpeedPower(final int speedPower) {
        this.speedPower = speedPower;
    }
    
    @Generated
    public void setResistancePower(final int resistancePower) {
        this.resistancePower = resistancePower;
    }
    
    @Generated
    public void setFireResistancePower(final int fireResistancePower) {
        this.fireResistancePower = fireResistancePower;
    }
    
    @Generated
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setFactor(final double factor) {
        this.factor = factor;
    }
}
