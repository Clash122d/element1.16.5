// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.powervines;

import org.bukkit.util.Vector;
import java.util.Iterator;
import ru.bd.energy.Methods;
import java.util.Random;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.HashSet;
import java.util.ArrayList;
import org.bukkit.entity.Entity;
import java.util.Set;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.Location;

public class Vine
{
    private final Location origin;
    private final List<Location> particlesLocation;
    private final double radius;
    private final double height;
    private final Player player;
    private final double damagePerSecond;
    private final PowerVines ability;
    private final double spiralRadius;
    private final double random;
    private Location location;
    private double SPIRAL_STEP;
    private double currentY;
    private int ticks;
    private Set<Entity> entities;
    
    public Vine(final PowerVines ability, final Location location, final Player player, final double radius, final double height, final double damagePerSecond) {
        this.SPIRAL_STEP = 0.3;
        this.origin = location;
        this.location = location;
        this.radius = radius;
        this.particlesLocation = new ArrayList<Location>();
        this.entities = new HashSet<Entity>();
        this.height = height;
        this.random = Math.random();
        this.player = player;
        this.spiralRadius = 1.0 + Math.random() * 2.0 - 1.0;
        this.ticks = 0;
        this.damagePerSecond = damagePerSecond;
        this.ability = ability;
        this.currentY = 0.0;
    }
    
    public void update() {
        this.spawnParticles();
        this.updateEntities();
        this.grow();
        ++this.ticks;
    }
    
    private void grow() {
        if (this.currentY <= this.height) {
            this.particlesLocation.add(this.location);
            this.location = this.getNextLocation();
            this.currentY += this.SPIRAL_STEP;
        }
    }
    
    private void updateEntities() {
        final List<Entity> entityList = (List<Entity>)GeneralMethods.getEntitiesAroundPoint(this.location, this.radius).stream().filter(entity -> !entity.equals(this.player)).collect(Collectors.toList());
        this.entities.addAll(entityList);
        (this.entities = this.entities.stream().filter(entity -> !entity.isDead()).collect((Collector<? super Object, ?, Set<Entity>>)Collectors.toSet())).forEach(this::setVelocity);
        if (this.ticks % 20 == 0) {
            this.entities.stream().filter(entity -> entity instanceof LivingEntity).forEach(entity -> DamageHandler.damageEntity(entity, this.damagePerSecond, (Ability)this.ability));
        }
    }
    
    private Location getNextLocation() {
        final double x = this.spiralRadius * Math.cos(this.currentY) * this.random;
        final double z = this.spiralRadius * Math.sin(this.currentY) * this.random;
        return new Location(this.location.getWorld(), this.origin.getX() + x, this.origin.getY() + this.currentY, this.origin.getZ() + z);
    }
    
    private void spawnParticles() {
        for (final Location location : this.particlesLocation) {
            final int rnd = new Random().nextInt(4);
            if (rnd == 1) {
                Methods.spawnDarkPurpleParticles(location);
                Methods.displayParticle(location, 0.0, 0.0, 1.0);
            }
            if (rnd == 0) {
                Methods.spawnDarkPurpleParticles(location);
            }
        }
    }
    
    private void setVelocity(final Entity entity) {
        final Vector vector = this.location.toVector().subtract(entity.getLocation().toVector()).normalize();
        final double distance = this.location.distance(entity.getLocation());
        if (distance <= 0.1) {
            entity.setVelocity(new Vector(0, 0, 0));
        }
        entity.setVelocity(vector.multiply(0.3));
    }
}
