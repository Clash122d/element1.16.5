// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.air;

import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import lombok.Generated;
import java.util.Iterator;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.VectorUtils;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.Location;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirSaws extends AirAbility implements AddonAbility
{
    private static final Random RANDOM;
    private final Location origin;
    private final long cooldown;
    private final int radius;
    private final double hitBox;
    private final double damage;
    private final double speed;
    private final double sawDistance;
    private final double sawRadius;
    private final double sawAngleIncrement;
    private final double sawKnockback;
    private final List<SawProjectile> projectiles;
    private boolean firstTick;
    
    public AirSaws(final Player player) {
        super(player);
        this.projectiles = new ArrayList<SawProjectile>();
        this.firstTick = false;
        this.origin = this.player.getEyeLocation();
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.AirSaws.Cooldown");
        this.radius = ProjectAddons.instance.getConfig().getInt("Abilities.Air.AirSaws.Radius");
        this.hitBox = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.AirSaws.HitBox");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.AirSaws.Damage");
        this.speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.AirSaws.Speed");
        this.sawDistance = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.AirSaws.SawDistance");
        this.sawRadius = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.AirSaws.SawRadius");
        this.sawAngleIncrement = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.AirSaws.SawAngleIncrement");
        this.sawKnockback = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.AirSaws.SawKnockback");
        if (hasAbility(player, (Class)AirSaws.class)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.firstTick) {
            this.firstTick = true;
            this.fireProjectiles();
            return;
        }
        this.handleProjectiles();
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
        return "AirSaws";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "ElementCraft";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    private void fireProjectiles() {
        final Location location = this.player.getEyeLocation().clone();
        location.setPitch(0.0f);
        final Vector direction = location.getDirection().clone().normalize().multiply(this.speed);
        final List<Vector> cachedShape = VectorUtils.createCircle(new Location(location.getWorld(), 0.0, 0.0, 0.0), this.sawRadius, this.sawAngleIncrement, VectorUtils.rotateVector90(direction));
        final Location spawnLocation = location.clone().subtract(0.0, 0.5, 0.0);
        this.projectiles.add(new SawProjectile(this, direction, spawnLocation.clone(), cachedShape));
        final Location leftSpawn = GeneralMethods.getLeftSide(spawnLocation, this.sawDistance);
        this.projectiles.add(new SawProjectile(this, direction, leftSpawn, cachedShape));
        final Location rightSpawn = GeneralMethods.getRightSide(spawnLocation, this.sawDistance);
        this.projectiles.add(new SawProjectile(this, direction, rightSpawn, cachedShape));
    }
    
    private void handleProjectiles() {
        final Iterator<SawProjectile> iterator = this.projectiles.iterator();
        while (iterator.hasNext()) {
            final SawProjectile projectile = iterator.next();
            if (projectile.handle()) {
                continue;
            }
            iterator.remove();
        }
        if (this.projectiles.isEmpty()) {
            this.remove();
        }
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public int getRadius() {
        return this.radius;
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
    public double getSawKnockback() {
        return this.sawKnockback;
    }
    
    static {
        RANDOM = new Random();
    }
    
    private static class SawProjectile
    {
        private final AirSaws where;
        private final Vector direction;
        private final Location location;
        private final List<Vector> cachedShape;
        
        public boolean handle() {
            this.location.add(this.direction);
            final Player player = this.where.getPlayer();
            if (player.getLocation().getWorld() != this.location.getWorld()) {
                return false;
            }
            final int radius = this.where.getRadius();
            if (this.where.getOrigin().distanceSquared(this.location) > radius * radius) {
                return false;
            }
            for (final Vector vector : this.cachedShape) {
                final Location point = new Location(this.location.getWorld(), vector.getX() + this.location.getX(), vector.getY() + this.location.getY(), vector.getZ() + this.location.getZ());
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this.where, point)) {
                    return false;
                }
                final Block block = point.getBlock();
                if (block.getType().isSolid()) {
                    return false;
                }
                AirAbility.getAirbendingParticles().display(point, 0.1f, 0.1f, 0.1f, 0.0f, 1);
                if (AirSaws.RANDOM.nextInt(4) == 0) {
                    AirAbility.playAirbendingSound(point);
                }
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(point, this.where.getHitBox(), true)) {
                    if (entity == player) {
                        continue;
                    }
                    if (entity instanceof final LivingEntity livingEntity) {
                        DamageHandler.damageEntity((Entity)livingEntity, this.where.damage, (Ability)this.where);
                        final Location loc = livingEntity.getLocation();
                        final Vector entityVector = livingEntity.getVelocity();
                        entityVector.setX(loc.getX() - point.getX());
                        entityVector.setZ(loc.getZ() - point.getZ());
                        entityVector.multiply(this.where.getSawKnockback());
                        GeneralMethods.setVelocity((Entity)livingEntity, entityVector);
                        return false;
                    }
                }
            }
            return true;
        }
        
        @Generated
        public SawProjectile(final AirSaws where, final Vector direction, final Location location, final List<Vector> cachedShape) {
            this.where = where;
            this.direction = direction;
            this.location = location;
            this.cachedShape = cachedShape;
        }
    }
}
