// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.time.Duration;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.util.VectorUtils;
import lombok.Generated;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Sound;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class DiaphragmRoar extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long cooldown;
    private final double distance;
    private final double hitBox;
    private final double damage;
    private final double speed;
    private final double knockBack;
    private final Location origin;
    private long startTime;
    private boolean waitClicks;
    private int clicks;
    private Projectile projectile;
    
    public DiaphragmRoar(final Player player) {
        super(player);
        this.startTime = System.currentTimeMillis();
        this.waitClicks = true;
        this.clicks = 0;
        this.projectile = null;
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.DiaphragmRoar.Duration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.DiaphragmRoar.Cooldown");
        this.distance = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.DiaphragmRoar.Distance");
        this.hitBox = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.DiaphragmRoar.HitBox");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.DiaphragmRoar.Damage");
        this.speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.DiaphragmRoar.Speed");
        this.knockBack = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.DiaphragmRoar.KnockBack");
        this.origin = player.getLocation();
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
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.startTime + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        if (!this.waitClicks) {
            if (this.projectile == null) {
                final Location location = this.player.getEyeLocation().clone();
                final Vector direction = location.getDirection().normalize().multiply(this.speed);
                this.projectile = new Projectile(this, location, direction);
            }
            if (!this.projectile.handle()) {
                this.remove();
            }
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
        }
    }
    
    public void click() {
        if (!this.waitClicks) {
            return;
        }
        ++this.clicks;
        if (this.clicks >= 2) {
            this.waitClicks = false;
            this.startTime = System.currentTimeMillis();
            this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDER_DRAGON_AMBIENT, 1.0f, 1.0f);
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
        return "DiaphragmRoar";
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
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.DiaphragmRoar.Enabled");
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public double getDistance() {
        return this.distance;
    }
    
    @Generated
    public double getHitBox() {
        return this.hitBox;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public double getKnockBack() {
        return this.knockBack;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public long getStartTime() {
        return this.startTime;
    }
    
    @Generated
    public boolean isWaitClicks() {
        return this.waitClicks;
    }
    
    @Generated
    public int getClicks() {
        return this.clicks;
    }
    
    @Generated
    public Projectile getProjectile() {
        return this.projectile;
    }
    
    private static class Projectile
    {
        private final DiaphragmRoar where;
        private final Location location;
        private final Vector direction;
        private double currentRadius;
        
        public boolean handle() {
            this.currentRadius *= 1.2;
            for (final Vector vector : VectorUtils.createCircle(new Location(this.location.getWorld(), 0.0, 0.0, 0.0), this.currentRadius, 4.0, this.direction, true)) {
                ParticleEffect.ENCHANTMENT_TABLE.display(this.location.clone().add(vector), 0.1f, 0.1f, 0.1f, 0.0f, 5);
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
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.where.getHitBox() + this.currentRadius, true)) {
                if (entity instanceof final LivingEntity livingEntity) {
                    if (this.where.getPlayer() == livingEntity) {
                        continue;
                    }
                    DamageHandler.damageEntity((Entity)livingEntity, this.where.getDamage(), (Ability)this.where);
                    this.bypassAntiCheat((Entity)livingEntity);
                    GeneralMethods.setVelocity((Entity)livingEntity, this.direction.clone().normalize().multiply(this.where.getKnockBack()));
                    return false;
                }
            }
            this.location.add(this.direction);
            return true;
        }
        
        private void bypassAntiCheat(final Entity entity) {
            if (entity instanceof final Player targetPlayer) {
                ProjectKorra.vulcanBypassManager.applyTempBypass(Duration.ofSeconds(5L), event -> {
                    if (!event.getPlayer().equals(targetPlayer)) {
                        return false;
                    }
                    else {
                        final String check = event.getCheck().getName();
                        return check.equals("jump") || check.equals("flight") || check.equals("motion");
                    }
                });
            }
        }
        
        @Generated
        public Projectile(final DiaphragmRoar where, final Location location, final Vector direction) {
            this.currentRadius = 0.5;
            this.where = where;
            this.location = location;
            this.direction = direction;
        }
    }
}
