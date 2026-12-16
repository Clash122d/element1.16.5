// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import java.util.Iterator;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.IceAbility;

public class IceClaws extends IceAbility implements AddonAbility
{
    private long cooldown;
    private long chargeUp;
    private int slowDur;
    private double damage;
    private double range;
    private boolean throwable;
    private Location head;
    private Location origin;
    private boolean launched;
    private long time;
    
    public IceClaws(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || !this.bPlayer.canIcebend()) {
            return;
        }
        if (hasAbility(player, (Class)IceClaws.class)) {
            final IceClaws ic = (IceClaws)getAbility(player, (Class)IceClaws.class);
            if (!ic.throwable) {
                ic.remove();
            }
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    public static void throwClaws(final Player player) {
        if (hasAbility(player, (Class)IceClaws.class)) {
            final IceClaws ic = (IceClaws)getAbility(player, (Class)IceClaws.class);
            if (!ic.launched && player.isSneaking()) {
                ic.launched = true;
                ic.origin = ic.player.getEyeLocation();
                ic.head = ic.origin.clone();
            }
        }
    }
    
    public static boolean freezeEntity(final Player player, final LivingEntity entity) {
        if (hasAbility(player, (Class)IceClaws.class)) {
            ((IceClaws)getAbility(player, (Class)IceClaws.class)).freezeEntity(entity);
            return true;
        }
        return false;
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Water.IceClaws.Cooldown");
        this.chargeUp = config.getLong("Abilities.Water.IceClaws.ChargeTime");
        this.slowDur = config.getInt("Abilities.Water.IceClaws.SlowDuration") / 50;
        this.damage = config.getDouble("Abilities.Water.IceClaws.Damage");
        this.range = config.getDouble("Abilities.Water.IceClaws.Range");
        this.throwable = config.getBoolean("Abilities.Water.IceClaws.Throwable");
    }
    
    public void progress() {
        if (this.player == null || this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.chargeUp) {
            if (!this.launched && this.throwable) {
                this.displayClaws();
            }
            else if (!this.shoot()) {
                this.remove();
            }
        }
        else {
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            this.displayChargeUp();
        }
    }
    
    public boolean shoot() {
        for (double i = 0.0; i < 1.0; i += 0.5) {
            this.head.add(this.origin.clone().getDirection().multiply(0.5));
            if (this.origin.distance(this.head) >= this.range) {
                return false;
            }
            if (!this.isTransparent(this.head.getBlock())) {
                return false;
            }
            GeneralMethods.displayColoredParticle(this.head, "66FFFF");
            GeneralMethods.displayColoredParticle(this.head, "CCFFFF");
            ParticleEffect.SNOW_SHOVEL.display(0.0f, 0.0f, 0.0f, 0.0f, 1, this.head, 257.0);
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.head, 1.5)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                    this.freezeEntity((LivingEntity)entity);
                    return false;
                }
            }
        }
        return true;
    }
    
    public Location getRightHandPos() {
        return GeneralMethods.getRightSide(this.player.getLocation(), 0.55).add(0.0, 1.2, 0.0);
    }
    
    private void displayClaws() {
        final Location location = this.getRightHandPos().toVector().add(this.player.getEyeLocation().getDirection().clone().multiply(0.75)).toLocation(this.player.getWorld());
        GeneralMethods.displayColoredParticle(location, "66FFFF");
        GeneralMethods.displayColoredParticle(location, "CCFFFF");
    }
    
    private void displayChargeUp() {
        final Location location = this.getRightHandPos().toVector().add(this.player.getEyeLocation().getDirection().clone().multiply(0.75)).toLocation(this.player.getWorld());
        ParticleEffect.WATER_SPLASH.display((float)Math.random() / 3.0f, (float)Math.random() / 3.0f, (float)Math.random() / 3.0f, 0.0f, 1, location, 256.0);
    }
    
    private void freezeEntity(final LivingEntity entity) {
        if (entity.hasPotionEffect(PotionEffectType.SPEED)) {
            entity.removePotionEffect(PotionEffectType.SPEED);
            entity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, this.slowDur, 3));
        }
        else {
            entity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, this.slowDur, 3));
        }
        this.bPlayer.addCooldown((Ability)this);
        this.remove();
        DamageHandler.damageEntity((Entity)entity, this.damage, (Ability)this);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "IceClaws";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.IceClaws.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.IceClaws.Enabled");
    }
}
