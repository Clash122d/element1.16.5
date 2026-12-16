// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import me.simplicitee.project.addons.util.AbilityUtils;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Random;
import lombok.Generated;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ArmorStand;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.util.Vector;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.List;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class Dissonance extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long cooldown;
    private final double hitbox;
    private final double distance;
    private final double speed;
    private final double range;
    private final Location origin;
    private final List<Projectile> projectiles;
    private LivingEntity target;
    
    public Dissonance(final Player player) {
        super(player);
        this.projectiles = new ArrayList<Projectile>();
        this.target = null;
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.Dissonance.Duration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.Dissonance.Cooldown");
        this.hitbox = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.Dissonance.HitBox");
        this.distance = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.Dissonance.Distance");
        this.speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.Dissonance.Speed");
        this.range = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.Dissonance.Range");
        final int projectilesCount = ProjectAddons.instance.getConfig().getInt("Abilities.Air.Dissonance.ProjectilesCount");
        this.origin = player.getLocation();
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        final Vector vertical = new Vector(0, 3, 0);
        final Location loc = this.player.getLocation().clone();
        for (final Vector vector : VectorUtils.createCircle(loc.clone(), 1.5, 360.0 / projectilesCount, vertical.clone())) {
            final Vector outsideDirection = vector.clone().subtract(loc.toVector()).normalize();
            final Vector arc = vertical.clone().add(outsideDirection).normalize().multiply(this.speed);
            this.projectiles.add(new Projectile(this, new Location(loc.getWorld(), 0.0, 0.0, 0.0).add(vector), arc));
        }
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        final Entity entity = GeneralMethods.getTargetedEntity(this.player, this.range, (List)List.of(this.player));
        if (entity instanceof final LivingEntity livingEntity) {
            if (!(livingEntity instanceof ArmorStand)) {
                this.target = livingEntity;
            }
        }
        this.projectiles.removeIf(projectile -> !projectile.handle());
        if (this.projectiles.isEmpty()) {
            this.remove();
        }
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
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
        return "Dissonance";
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
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.Dissonance.Enabled");
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public double getHitbox() {
        return this.hitbox;
    }
    
    @Generated
    public double getDistance() {
        return this.distance;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public List<Projectile> getProjectiles() {
        return this.projectiles;
    }
    
    @Generated
    public LivingEntity getTarget() {
        return this.target;
    }
    
    private static class Projectile
    {
        private final Dissonance where;
        private final Random random;
        private final Location location;
        private Vector direction;
        private final long initTime;
        
        public Projectile(final Dissonance where, final Location location, final Vector direction) {
            this.random = new Random();
            this.initTime = System.currentTimeMillis();
            this.where = where;
            this.location = location;
            this.direction = direction;
        }
        
        public boolean handle() {
            if (System.currentTimeMillis() - this.initTime > 500L) {
                final LivingEntity newTarget = this.where.getTarget();
                if (newTarget != null && newTarget.isValid()) {
                    final Vector target = GeneralMethods.getDirection(this.location, newTarget.getLocation()).normalize().multiply(0.1);
                    this.direction = this.direction.clone().add(target).normalize().multiply(this.where.getSpeed());
                }
            }
            ParticleEffect.ENCHANTMENT_TABLE.display(this.location.clone(), 0.0f, 0.0f, 0.0f, 0.0f, 1);
            if (this.random.nextBoolean()) {
                this.location.getWorld().playSound(this.location, Sound.ENTITY_GHAST_DEATH, 1.0f, 1.0f);
            }
            if (this.location.getWorld() != this.where.getOrigin().getWorld()) {
                return false;
            }
            if (this.location.distanceSquared(this.where.getOrigin()) > this.where.getDistance() * this.where.getDistance()) {
                return false;
            }
            if (GeneralMethods.isSolid(this.location.getBlock())) {
                return false;
            }
            if (AbilityUtils.getEntityCollision(this.location, this.where.getPlayer(), this.where.getHitbox(), livingEntity -> {
                livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 80, 1, true, false));
                livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 80, 1, true, false));
                livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 80, 1, true, false));
                livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 80, 1, true, false));
                return true;
            })) {
                return false;
            }
            this.location.add(this.direction);
            return true;
        }
    }
}
