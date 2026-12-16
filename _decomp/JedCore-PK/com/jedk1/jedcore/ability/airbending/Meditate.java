// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.airbending;

import com.jedk1.jedcore.JedCore;
import org.bukkit.Location;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.Element;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class Meditate extends AirAbility implements AddonAbility
{
    private long time;
    private double startHealth;
    private String unfocusMsg;
    private long warmup;
    private long cooldown;
    private int boostDuration;
    private int particleDensity;
    private boolean lossFocusMessage;
    private int absorptionBoost;
    private int speedBoost;
    private int jumpBoost;
    
    public Meditate(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.unfocusMsg = config.getString("Abilities.Air.Meditate.UnfocusMessage");
        this.lossFocusMessage = config.getBoolean("Abilities.Air.Meditate.LossFocusMessage");
        this.warmup = config.getLong("Abilities.Air.Meditate.ChargeTime");
        this.cooldown = config.getLong("Abilities.Air.Meditate.Cooldown");
        this.boostDuration = config.getInt("Abilities.Air.Meditate.BoostDuration");
        this.particleDensity = config.getInt("Abilities.Air.Meditate.ParticleDensity");
        this.absorptionBoost = config.getInt("Abilities.Air.Meditate.AbsorptionBoost");
        this.speedBoost = config.getInt("Abilities.Air.Meditate.SpeedBoost");
        this.jumpBoost = config.getInt("Abilities.Air.Meditate.JumpBoost");
        this.time = System.currentTimeMillis();
        this.startHealth = this.player.getHealth();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.player.getHealth() < this.startHealth) {
            if (this.lossFocusMessage) {
                this.player.sendMessage(String.valueOf(Element.AIR.getColor()) + this.unfocusMsg);
            }
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.warmup) {
            ParticleEffect.INSTANT_SPELL.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, this.particleDensity, this.player.getLocation(), 256.0);
            if (!this.player.isSneaking()) {
                this.bPlayer.addCooldown((Ability)this);
                this.givePlayerBuffs();
                this.remove();
            }
        }
        else {
            if (this.player.isSneaking()) {
                ParticleEffect.MOB_SPELL_AMBIENT.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, this.particleDensity, this.player.getLocation(), 256.0);
                return;
            }
            this.remove();
        }
    }
    
    private void givePlayerBuffs() {
        if (this.player.hasPotionEffect(PotionEffectType.SPEED)) {
            this.player.removePotionEffect(PotionEffectType.SPEED);
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, this.boostDuration / 50, this.speedBoost - 1));
        }
        else {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, this.boostDuration / 50, this.speedBoost - 1));
        }
        if (this.player.hasPotionEffect(PotionEffectType.JUMP)) {
            this.player.removePotionEffect(PotionEffectType.JUMP);
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, this.boostDuration / 50, this.jumpBoost - 1));
        }
        else {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, this.boostDuration / 50, this.jumpBoost - 1));
        }
        if (this.player.hasPotionEffect(PotionEffectType.ABSORPTION)) {
            this.player.removePotionEffect(PotionEffectType.ABSORPTION);
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, this.boostDuration / 50, this.absorptionBoost - 1));
        }
        else {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, this.boostDuration / 50, this.absorptionBoost - 1));
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Meditate";
    }
    
    public boolean isHarmlessAbility() {
        return true;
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Air.Meditate.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Air.Meditate.Enabled");
    }
}
