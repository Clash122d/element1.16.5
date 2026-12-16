// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import org.bukkit.entity.LivingEntity;
import java.util.Iterator;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import me.simplicitee.project.addons.util.AbilityUtils;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class BurstBeam extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long activationDuration;
    private final long cooldown;
    private final double distance;
    private final double hitBox;
    private final double explosionDamage;
    private final double beamDamage;
    private final float explosion;
    private final Random random;
    private long explosionCooldown;
    
    public BurstBeam(final Player player) {
        super(player);
        this.random = new Random();
        this.explosionCooldown = System.currentTimeMillis();
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.BurstBeam.Duration");
        this.activationDuration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.BurstBeam.ActivationDuration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.BurstBeam.Cooldown");
        this.distance = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.BurstBeam.Distance");
        this.hitBox = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.BurstBeam.HitBox");
        this.explosionDamage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.BurstBeam.ExplosionDamage");
        this.beamDamage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.BurstBeam.BeamDamage");
        this.explosion = (float)ProjectAddons.instance.getConfig().getDouble("Abilities.Air.BurstBeam.Explosion");
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (this.random.nextBoolean()) {
            this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDERMAN_STARE, 0.5f, 1.0f);
        }
        if (this.getStartTime() + this.activationDuration >= System.currentTimeMillis()) {
            final Vector direction = this.player.getEyeLocation().clone().getDirection().normalize().multiply(0.5);
            final Location loc = this.player.getEyeLocation().clone().add(direction);
            ParticleEffect.ENCHANTMENT_TABLE.display(loc, 0.1f, 0.1f, 0.1f, 0.0f, 4);
            return;
        }
        final Location location = this.player.getEyeLocation().clone();
        final Vector direction2 = location.getDirection().normalize();
        if (location.getWorld() != this.player.getWorld()) {
            this.remove();
            return;
        }
        int iterations = 0;
        while (location.distanceSquared(this.player.getLocation()) <= this.distance * this.distance) {
            if (++iterations >= 100) {
                this.remove();
                return;
            }
            ParticleEffect.ENCHANTMENT_TABLE.display(location.clone(), 0.1f, 0.1f, 0.1f, 0.0f, 4);
            final boolean solid = GeneralMethods.isSolid(location.getBlock());
            AbilityUtils.getEntityCollision(location, this.player, this.hitBox, livingEntity -> {
                DamageHandler.damageEntity((Entity)livingEntity, solid ? this.explosionDamage : this.beamDamage, (Ability)this);
                return false;
            });
            if (solid) {
                if (System.currentTimeMillis() - this.explosionCooldown < 1000L) {
                    return;
                }
                this.explosionCooldown = System.currentTimeMillis();
                location.getWorld().playSound(location, Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 1.0f);
                ParticleEffect.EXPLOSION_NORMAL.display(location, this.explosion, this.explosion, this.explosion, 0.0f, 20);
            }
            else {
                location.add(direction2);
            }
        }
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        this.player.stopSound(Sound.ENTITY_ENDERMAN_STARE);
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), 25.0, true)) {
            if (entity instanceof final Player targetPlayer) {
                targetPlayer.stopSound(Sound.ENTITY_ENDERMAN_STARE);
            }
        }
        super.remove();
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "BurstBeam";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "BoomEaro";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.BurstBeam.Enabled");
    }
}
