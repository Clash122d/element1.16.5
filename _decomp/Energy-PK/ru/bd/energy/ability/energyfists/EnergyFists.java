// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energyfists;

import java.util.Arrays;
import lombok.Generated;
import org.bukkit.util.Vector;
import org.bukkit.World;
import org.bukkit.Particle;
import org.bukkit.entity.Entity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.Location;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.Random;
import org.bukkit.potion.PotionEffectType;
import java.util.List;
import ru.bd.energy.EnergyAbility;

public class EnergyFists extends EnergyAbility
{
    private static final List<PotionEffectType> EFFECTS;
    private static final Random RANDOM;
    private long cooldown;
    private int chargeTime;
    private int duration;
    private int effectDuration;
    private double damage;
    private final long started;
    private boolean charging;
    private long chargeStartTime;
    
    public EnergyFists(final Player player) {
        super(player);
        this.started = System.currentTimeMillis();
        this.charging = true;
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass()) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation())) {
            return;
        }
        this.cooldown = this.config.getLong("Cooldown");
        this.chargeTime = this.config.getInt("ChargeTime");
        this.duration = this.config.getInt("Duration");
        this.effectDuration = this.config.getInt("EffectDuration");
        this.damage = this.config.getInt("Damage");
        this.start();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked()) {
            this.remove();
            return;
        }
        if (this.charging) {
            if (!this.player.isSneaking()) {
                super.remove();
                return;
            }
            if (System.currentTimeMillis() - this.started > this.chargeTime) {
                this.charging = false;
                this.chargeStartTime = System.currentTimeMillis();
            }
        }
        else {
            if (System.currentTimeMillis() - this.chargeStartTime > this.duration) {
                this.remove();
                return;
            }
            this.handleAnimation();
        }
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "EnergyFists";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public void handleDamage(final EntityDamageEvent event) {
        if (this.charging) {
            return;
        }
        final Entity entity = event.getEntity();
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity livingEntity = (LivingEntity)entity;
        if (GeneralMethods.isWeapon(this.player.getInventory().getItemInMainHand().getType())) {
            return;
        }
        event.setDamage(this.damage);
        final PotionEffectType randomType = EnergyFists.EFFECTS.get(EnergyFists.RANDOM.nextInt(EnergyFists.EFFECTS.size()));
        final PotionEffect currentPotionEffect = livingEntity.getPotionEffect(randomType);
        if (currentPotionEffect != null) {
            livingEntity.removePotionEffect(randomType);
            livingEntity.addPotionEffect(new PotionEffect(randomType, this.effectDuration, currentPotionEffect.getAmplifier() + 1));
            return;
        }
        livingEntity.addPotionEffect(new PotionEffect(randomType, this.effectDuration, 0));
    }
    
    private void handleAnimation() {
        final World world = this.player.getWorld();
        final Location loc = this.player.getLocation();
        final Vector dir = this.player.getEyeLocation().getDirection();
        final Location mainHandLocation = GeneralMethods.getRightSide(loc, 0.55).add(0.0, 1.3, 0.0).toVector().add(dir.clone().multiply(0.75)).toLocation(world);
        world.spawnParticle(Particle.SPELL_WITCH, mainHandLocation, 5, 0.05, 0.05, 0.05, 0.0);
        final Location offHandLocation = GeneralMethods.getLeftSide(loc, 0.55).add(0.0, 1.3, 0.0).toVector().add(dir.clone().multiply(0.75)).toLocation(world);
        world.spawnParticle(Particle.SPELL_WITCH, offHandLocation, 5, 0.05, 0.05, 0.05, 0.0);
    }
    
    @Generated
    public int getChargeTime() {
        return this.chargeTime;
    }
    
    @Generated
    public int getDuration() {
        return this.duration;
    }
    
    @Generated
    public int getEffectDuration() {
        return this.effectDuration;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public long getStarted() {
        return this.started;
    }
    
    @Generated
    public boolean isCharging() {
        return this.charging;
    }
    
    @Generated
    public long getChargeStartTime() {
        return this.chargeStartTime;
    }
    
    static {
        EFFECTS = Arrays.asList(PotionEffectType.CONFUSION, PotionEffectType.HUNGER, PotionEffectType.BLINDNESS, PotionEffectType.SLOW, PotionEffectType.POISON, PotionEffectType.WEAKNESS);
        RANDOM = new Random();
    }
}
