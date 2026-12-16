// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.air;

import lombok.Generated;
import java.util.List;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Objects;
import java.awt.Color;
import java.util.Random;
import java.util.ArrayList;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.Entity;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.HashSet;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.inventory.MainHand;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.HashMap;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.Map;
import org.bukkit.Location;
import java.util.Set;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class GaleGust extends AirAbility implements AddonAbility
{
    @Attribute("Cooldown")
    private final long cooldown;
    @Attribute("Radius")
    private final double radius;
    @Attribute("Damage")
    private final double damage;
    @Attribute("Range")
    private final double range;
    private final int stopOnHitTime;
    private final double speed;
    private final int redParticlesChance;
    private final Vector direction;
    private final Set<Point> points;
    private Location current;
    private final Map<LivingEntity, StopEntity> stopEntities;
    
    public GaleGust(final Player player) {
        super(player);
        this.stopEntities = new HashMap<LivingEntity, StopEntity>();
        final String name = this.getName();
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air." + name + ".Cooldown");
        this.radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Air." + name + ".Radius");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air." + name + ".Damage");
        this.range = ProjectAddons.instance.getConfig().getDouble("Abilities.Air." + name + ".Range");
        this.redParticlesChance = ProjectAddons.instance.getConfig().getInt("Abilities.Air." + name + ".RedParticlesChance");
        this.speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Air." + name + ".Speed");
        this.stopOnHitTime = ProjectAddons.instance.getConfig().getInt("Abilities.Air." + name + ".StopOnHitTime");
        if (player.getMainHand() == MainHand.LEFT) {
            this.current = GeneralMethods.getLeftSide(player.getLocation().add(0.0, 1.2, 0.0), 0.55);
        }
        else {
            this.current = GeneralMethods.getRightSide(player.getLocation().add(0.0, 1.2, 0.0), 0.55);
        }
        this.direction = player.getEyeLocation().getDirection().normalize().multiply(this.speed);
        this.points = new HashSet<Point>();
        this.bPlayer.addCooldown((Ability)this);
        this.start();
    }
    
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this) || !this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.player.getLocation().distance(this.current) > this.range) {
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            this.direction.add(this.player.getEyeLocation().getDirection()).normalize().multiply(this.speed);
        }
        this.current = this.current.add(this.direction);
        if (!this.current.getBlock().isLiquid() && this.current.getBlock().getType() != Material.AIR) {
            this.remove();
            return;
        }
        this.points.add(new Point(this.current.clone().setDirection(this.direction)));
        final Iterator<StopEntity> iterator = this.stopEntities.values().iterator();
        while (iterator.hasNext()) {
            final StopEntity entity = iterator.next();
            if (entity.getTime() >= this.stopOnHitTime) {
                iterator.remove();
            }
            else {
                final LivingEntity livingEntity = entity.getEntity();
                if (livingEntity.isDead() || livingEntity.getWorld() != this.player.getWorld()) {
                    iterator.remove();
                }
                else {
                    entity.increment();
                    livingEntity.setVelocity(new Vector());
                    livingEntity.teleport(livingEntity.getLocation());
                }
            }
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.current, this.radius)) {
            if (e == this.player) {
                continue;
            }
            if (e instanceof final LivingEntity livingEntity2) {
                if (this.damage > 0.0) {
                    DamageHandler.damageEntity(e, this.damage, (Ability)this);
                    if (this.stopOnHitTime > 0) {
                        e.setVelocity(new Vector());
                        e.teleport(e.getLocation());
                        this.stopEntities.put(livingEntity2, new StopEntity(livingEntity2));
                    }
                }
            }
            e.setFireTicks(0);
        }
        final List<Point> remove = new ArrayList<Point>();
        for (final Point point : this.points) {
            final double radi = point.getRadius() + 0.12;
            if (radi > this.radius) {
                remove.add(point);
            }
            else {
                for (int i = 0; i < 3; ++i) {
                    final Vector vector = GeneralMethods.getOrthogonalVector(point.getLocation().getDirection(), 120 * i + point.getAngle(), point.getRadius());
                    final Location loc = point.getLocation().clone().add(vector);
                    playAirbendingParticles(loc.clone(), 1, 0.0f, 0.0f, 0.0f);
                    if (new Random().nextInt(100) < this.redParticlesChance) {
                        GeneralMethods.displayColoredParticle(loc.clone(), Color.RED);
                    }
                }
                point.setAngle(point.getAngle() + Math.random() * 60.0).setRadius(radi);
            }
        }
        final List<Point> list = remove;
        final Set<Point> points = this.points;
        Objects.requireNonNull(points);
        list.forEach(points::remove);
        if (this.points.isEmpty()) {
            this.remove();
        }
    }
    
    public void remove() {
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
        return "GaleGust";
    }
    
    public Location getLocation() {
        return this.current;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air." + this.getName() + ".Enabled");
    }
    
    public String getDescription() {
        return "Create a very strong and sudden wind to blow away entities!";
    }
    
    public String getInstructions() {
        return "Left Click, Sneak to control";
    }
    
    public static class Point
    {
        private final Location point;
        private double radius;
        private double angle;
        
        private Point(final Location point) {
            this.point = point;
            this.radius = 0.0;
            this.angle = 0.0;
        }
        
        public Location getLocation() {
            return this.point;
        }
        
        public Point setRadius(final double radius) {
            this.radius = radius;
            return this;
        }
        
        public Point setAngle(final double angle) {
            this.angle = angle;
            return this;
        }
        
        @Generated
        public Location getPoint() {
            return this.point;
        }
        
        @Generated
        public double getRadius() {
            return this.radius;
        }
        
        @Generated
        public double getAngle() {
            return this.angle;
        }
    }
    
    private static class StopEntity
    {
        private final LivingEntity entity;
        private int time;
        
        public void increment() {
            ++this.time;
        }
        
        @Generated
        public StopEntity(final LivingEntity entity) {
            this.time = 0;
            this.entity = entity;
        }
        
        @Generated
        public LivingEntity getEntity() {
            return this.entity;
        }
        
        @Generated
        public int getTime() {
            return this.time;
        }
        
        @Generated
        public void setTime(final int time) {
            this.time = time;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof StopEntity)) {
                return false;
            }
            final StopEntity other = (StopEntity)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getTime() != other.getTime()) {
                return false;
            }
            final Object this$entity = this.getEntity();
            final Object other$entity = other.getEntity();
            if (this$entity == null) {
                if (other$entity == null) {
                    return true;
                }
            }
            else if (this$entity.equals(other$entity)) {
                return true;
            }
            return false;
        }
        
        @Generated
        protected boolean canEqual(final Object other) {
            return other instanceof StopEntity;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getTime();
            final Object $entity = this.getEntity();
            result = result * 59 + (($entity == null) ? 43 : $entity.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "GaleGust.StopEntity(entity=" + String.valueOf(this.getEntity()) + ", time=" + this.getTime();
        }
    }
}
