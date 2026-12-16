// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.airbending;

import com.jedk1.jedcore.JedCore;
import java.util.Iterator;
import org.bukkit.util.Vector;
import com.jedk1.jedcore.JCMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirBreath extends AirAbility implements AddonAbility
{
    private long time;
    private boolean isAvatar;
    private long cooldown;
    private long duration;
    private int particles;
    private boolean coolLava;
    private boolean extinguishFire;
    private boolean extinguishMobs;
    private boolean damageEnabled;
    private double playerDamage;
    private double mobDamage;
    private double knockback;
    private int range;
    private double launch;
    private boolean regenOxygen;
    private boolean avatarAmplify;
    private int avatarRange;
    private double avatarKnockback;
    
    public AirBreath(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.isAvatar = this.bPlayer.isAvatarState();
        if (this.isAvatar && this.avatarAmplify) {
            this.range = this.avatarRange;
            this.knockback = this.avatarKnockback;
        }
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Air.AirBreath.Cooldown");
        this.duration = config.getLong("Abilities.Air.AirBreath.Duration");
        this.particles = config.getInt("Abilities.Air.AirBreath.Particles");
        this.coolLava = config.getBoolean("Abilities.Air.AirBreath.AffectBlocks.Lava");
        this.extinguishFire = config.getBoolean("Abilities.Air.AirBreath.AffectBlocks.Fire");
        this.extinguishMobs = config.getBoolean("Abilities.Air.AirBreath.ExtinguishEntities");
        this.damageEnabled = config.getBoolean("Abilities.Air.AirBreath.Damage.Enabled");
        this.playerDamage = config.getDouble("Abilities.Air.AirBreath.Damage.Player");
        this.mobDamage = config.getDouble("Abilities.Air.AirBreath.Damage.Mob");
        this.knockback = config.getDouble("Abilities.Air.AirBreath.Knockback");
        this.range = config.getInt("Abilities.Air.AirBreath.Range");
        this.launch = config.getDouble("Abilities.Air.AirBreath.LaunchPower");
        this.regenOxygen = config.getBoolean("Abilities.Air.AirBreath.RegenTargetOxygen");
        this.avatarAmplify = config.getBoolean("Abilities.Air.AirBreath.Avatar.Enabled");
        this.avatarRange = config.getInt("Abilities.Air.AirBreath.Avatar.Range");
        this.avatarKnockback = config.getDouble("Abilities.Air.AirBreath.Avatar.Knockback");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!(this.bPlayer.getBoundAbility() instanceof AirBreath)) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (System.currentTimeMillis() < this.time + this.duration) {
            playAirbendingSound(this.player.getLocation());
            this.createBeam();
            return;
        }
        this.bPlayer.addCooldown((Ability)this);
        this.remove();
    }
    
    private boolean isLocationSafe(final Location loc) {
        final Block block = loc.getBlock();
        return !GeneralMethods.isRegionProtectedFromBuild(this.player, "AirBreath", loc) && this.isTransparent(block);
    }
    
    private void createBeam() {
        Location loc = this.player.getEyeLocation();
        final Vector dir = this.player.getLocation().getDirection();
        final double step = 1.0;
        double size = 0.0;
        double damageregion = 1.5;
        for (double i = 0.0; i < this.range; ++i) {
            loc = loc.add(dir.clone().multiply(1.0));
            size += 0.005;
            damageregion += 0.01;
            if (!this.isLocationSafe(loc)) {
                if (!this.isTransparent(loc.getBlock()) && this.player.getLocation().getPitch() > 30.0f) {
                    GeneralMethods.setVelocity((Entity)this.player, this.player.getLocation().getDirection().multiply(-this.launch));
                }
                return;
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(loc, damageregion)) {
                if (entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                    if (entity instanceof Player && Commands.invincible.contains(((Player)entity).getName())) {
                        continue;
                    }
                    if (entity instanceof LivingEntity) {
                        if (this.damageEnabled) {
                            if (entity instanceof Player) {
                                DamageHandler.damageEntity(entity, this.playerDamage, (Ability)this);
                            }
                            else {
                                DamageHandler.damageEntity(entity, this.mobDamage, (Ability)this);
                            }
                        }
                        if (this.regenOxygen && isWater(entity.getLocation().getBlock()) && !((LivingEntity)entity).hasPotionEffect(PotionEffectType.WATER_BREATHING)) {
                            ((LivingEntity)entity).addPotionEffect(new PotionEffect(PotionEffectType.WATER_BREATHING, 100, 2));
                        }
                        if (this.extinguishMobs) {
                            entity.setFireTicks(0);
                        }
                    }
                    dir.multiply(this.knockback);
                    entity.setVelocity(dir);
                }
            }
            if (isWater(loc.getBlock())) {
                ParticleEffect.BUBBLE.display(loc, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)size, this.particles);
            }
            JCMethods.extinguishBlocks(this.player, "AirBreath", this.range, 2, this.extinguishFire, this.coolLava);
            if (getAirbendingParticles() == ParticleEffect.CLOUD) {
                ParticleEffect.CLOUD.display(loc, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)size, this.particles);
                ParticleEffect.SPELL.display(loc, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)size, this.particles);
            }
            else {
                getAirbendingParticles().display(loc, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)size, this.particles);
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "AirBreath";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Air.AirBreath.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Air.AirBreath.Enabled");
    }
}
