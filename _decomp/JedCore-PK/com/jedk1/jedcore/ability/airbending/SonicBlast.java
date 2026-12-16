// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.airbending;

import org.bukkit.entity.Entity;
import com.jedk1.jedcore.JedCore;
import org.bukkit.Sound;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.collision.Sphere;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class SonicBlast extends AirAbility implements AddonAbility
{
    private long time;
    private Location location;
    private Vector direction;
    private boolean isCharged;
    private int travelled;
    private double damage;
    private double range;
    private double entityCollisionRadius;
    private long cooldown;
    private long warmup;
    private int nauseaDur;
    private int blindDur;
    private boolean chargeSwapping;
    
    public SonicBlast(final Player player) {
        super(player);
        if (hasAbility(player, (Class)SonicBlast.class) || this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.damage = config.getDouble("Abilities.Air.SonicBlast.Damage");
        this.range = config.getDouble("Abilities.Air.SonicBlast.Range");
        this.entityCollisionRadius = config.getDouble("Abilities.Air.SonicBlast.EntityCollisionRadius");
        this.cooldown = config.getLong("Abilities.Air.SonicBlast.Cooldown");
        this.warmup = config.getLong("Abilities.Air.SonicBlast.ChargeTime");
        this.chargeSwapping = config.getBoolean("Abilities.Air.SonicBlast.ChargeSwapping");
        this.nauseaDur = config.getInt("Abilities.Air.SonicBlast.Effects.NauseaDuration");
        this.blindDur = config.getInt("Abilities.Air.SonicBlast.Effects.BlindnessDuration");
        this.time = System.currentTimeMillis();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        final CoreAbility boundAbility = this.bPlayer.getBoundAbility();
        if (!this.chargeSwapping && this.travelled == 0 && !(boundAbility instanceof SonicBlast)) {
            this.remove();
            return;
        }
        if (this.player.isSneaking() && this.travelled == 0) {
            this.direction = this.player.getEyeLocation().getDirection().normalize();
            if (this.isCharged) {
                playAirbendingParticles(this.player.getLocation().add(0.0, 1.0, 0.0), 5, (float)Math.random(), (float)Math.random(), (float)Math.random());
            }
            else if (System.currentTimeMillis() > this.time + this.warmup) {
                this.isCharged = true;
            }
        }
        else if (this.isCharged) {
            if (!this.bPlayer.isOnCooldown((Ability)this)) {
                this.bPlayer.addCooldown((Ability)this);
            }
            if (this.travelled < this.range && this.isLocationSafe()) {
                this.advanceLocation();
            }
            else {
                this.remove();
            }
        }
        else {
            this.remove();
        }
    }
    
    private boolean isLocationSafe() {
        if (this.location == null) {
            final Location origin = this.player.getEyeLocation().clone();
            this.location = origin.clone();
        }
        return this.isTransparent(this.location.getBlock());
    }
    
    private void advanceLocation() {
        ++this.travelled;
        if (this.location == null) {
            final Location origin = this.player.getEyeLocation().clone();
            this.location = origin.clone();
        }
        for (int i = 0; i < 5; ++i) {
            for (int angle = 0; angle < 360; angle += 20) {
                final Location temp = this.location.clone();
                final Vector dir = GeneralMethods.getOrthogonalVector(this.direction.clone(), (double)angle, 1.0);
                temp.add(dir);
                playAirbendingParticles(temp, 1, 0.0f, 0.0f, 0.0f);
            }
            final boolean hit = CollisionDetector.checkEntityCollisions(this.player, new Sphere(this.location.toVector(), this.entityCollisionRadius), entity -> {
                DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                final LivingEntity lE = (LivingEntity)entity;
                lE.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, this.nauseaDur / 50, 1));
                lE.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, this.blindDur / 50, 1));
                return true;
            });
            if (hit) {
                this.remove();
                return;
            }
            this.location = this.location.add(this.direction.clone().multiply(0.2));
        }
        this.location.getWorld().playSound(this.location, Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 0.0f);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public double getCollisionRadius() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getDouble("Abilities.Air.SonicBlast.AbilityCollisionRadius");
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "SonicBlast";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Air.SonicBlast.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Air.SonicBlast.Enabled");
    }
}
