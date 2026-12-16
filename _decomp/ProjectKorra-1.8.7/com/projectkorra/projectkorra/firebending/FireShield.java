// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import org.bukkit.util.Vector;
import org.bukkit.entity.Projectile;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Random;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireShield extends FireAbility
{
    private final Random random;
    private boolean shield;
    private boolean ignite;
    private long discDuration;
    private long shieldDuration;
    private long interval;
    private long discCooldown;
    private long shieldCooldown;
    private double radius;
    private double discRadius;
    private double discFireTicks;
    private double shieldFireTicks;
    private Location location;
    private int increment;
    
    public FireShield(final Player player) {
        this(player, false);
    }
    
    public FireShield(final Player player, final boolean shield) {
        super(player);
        this.increment = 20;
        this.shield = shield;
        this.ignite = true;
        this.discCooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireShield.Disc.Cooldown");
        this.discDuration = CoreAbility.getConfig().getLong("Abilities.Fire.FireShield.Disc.Duration");
        this.discRadius = CoreAbility.getConfig().getDouble("Abilities.Fire.FireShield.Disc.Radius");
        this.discFireTicks = CoreAbility.getConfig().getDouble("Abilities.Fire.FireShield.Disc.FireTicks");
        this.shieldCooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireShield.Shield.Cooldown");
        this.shieldDuration = CoreAbility.getConfig().getLong("Abilities.Fire.FireShield.Shield.Duration");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Fire.FireShield.Shield.Radius");
        this.shieldFireTicks = CoreAbility.getConfig().getDouble("Abilities.Fire.FireShield.Shield.FireTicks");
        this.random = new Random();
        if (CoreAbility.hasAbility(player, FireShield.class) || this.bPlayer.isOnCooldown("FireShield")) {
            return;
        }
        if (!player.getEyeLocation().getBlock().isLiquid()) {
            this.start();
            if (!shield) {
                this.bPlayer.addCooldown(this);
            }
        }
    }
    
    @Deprecated
    public static boolean isWithinShield(final Location loc) {
        for (final FireShield fshield : CoreAbility.getAbilities(FireShield.class)) {
            final Location playerLoc = fshield.player.getLocation();
            if (fshield.shield) {
                if (!playerLoc.getWorld().equals(loc.getWorld())) {
                    return false;
                }
                if (playerLoc.distanceSquared(loc) <= fshield.radius * fshield.radius) {
                    return true;
                }
                continue;
            }
            else {
                final Location tempLoc = playerLoc.clone().add(playerLoc.multiply(fshield.discRadius));
                if (!tempLoc.getWorld().equals(loc.getWorld())) {
                    return false;
                }
                if (tempLoc.getWorld().equals(loc.getWorld()) && tempLoc.distance(loc) <= fshield.discRadius * fshield.discRadius) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.remove();
            return;
        }
        if ((!this.player.isSneaking() && this.shield) || (System.currentTimeMillis() > this.getStartTime() + this.shieldDuration && this.shield && this.shieldDuration > 0L)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.getStartTime() + this.discDuration && !this.shield) {
            this.remove();
            return;
        }
        if (this.shield) {
            this.location = this.player.getEyeLocation().clone();
            for (double theta = 0.0; theta < 180.0; theta += this.increment) {
                for (double phi = 0.0; phi < 360.0; phi += this.increment) {
                    final double rphi = Math.toRadians(phi);
                    final double rtheta = Math.toRadians(theta);
                    final Location display = this.location.clone().add(this.radius / 1.5 * Math.cos(rphi) * Math.sin(rtheta), this.radius / 1.5 * Math.cos(rtheta), this.radius / 1.5 * Math.sin(rphi) * Math.sin(rtheta));
                    if (this.random.nextInt(6) == 0) {
                        ParticleEffect.SMOKE.display(display, 0.0f, 0.0f, 0.0f, 0.0f, 1);
                    }
                    if (this.random.nextInt(4) == 0) {
                        ParticleEffect.FLAME.display(display, 0.1f, 0.1f, 0.1f, 0.013f, 1);
                    }
                    if (this.random.nextInt(7) == 0) {
                        FireAbility.playFirebendingSound(display);
                    }
                }
            }
            this.increment += 20;
            if (this.increment >= 70) {
                this.increment = 20;
            }
            for (final Block testblock : GeneralMethods.getBlocksAroundPoint(this.player.getLocation(), this.radius)) {
                if (testblock.getType() == Material.FIRE) {
                    testblock.setType(Material.AIR);
                    testblock.getWorld().playEffect(testblock.getLocation(), Effect.EXTINGUISH, 0);
                }
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.radius)) {
                if (GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation())) {
                    continue;
                }
                if (entity instanceof LivingEntity) {
                    if (this.player.getEntityId() == entity.getEntityId() || !this.ignite) {
                        continue;
                    }
                    entity.setFireTicks((int)(this.shieldFireTicks * 20.0));
                    new FireDamageTimer(entity, this.player);
                }
                else {
                    if (!(entity instanceof Projectile)) {
                        continue;
                    }
                    entity.remove();
                }
            }
        }
        else {
            this.location = this.player.getEyeLocation().clone();
            final Vector direction = this.location.getDirection();
            this.location = this.location.clone().add(direction.multiply(this.radius));
            ParticleEffect.FLAME.display(this.location, 0.2f, 0.2f, 0.2f, 0.023f, 3);
            for (double theta2 = 0.0; theta2 < 360.0; theta2 += 20.0) {
                final Vector vector = GeneralMethods.getOrthogonalVector(direction, theta2, this.discRadius / 1.5);
                final Location display2 = this.location.clone().add(vector);
                if (this.random.nextInt(6) == 0) {
                    ParticleEffect.SMOKE.display(display2, 0.0f, 0.0f, 0.0f, 0.0f, 1);
                }
                ParticleEffect.FLAME.display(display2, 0.3f, 0.2f, 0.3f, 0.023f, 2);
                if (this.random.nextInt(4) == 0) {
                    FireAbility.playFirebendingSound(display2);
                }
            }
            for (final Entity entity2 : GeneralMethods.getEntitiesAroundPoint(this.location, this.discRadius)) {
                if (GeneralMethods.isRegionProtectedFromBuild(this, entity2.getLocation())) {
                    continue;
                }
                if (entity2 instanceof LivingEntity) {
                    if (this.player.getEntityId() == entity2.getEntityId() || !this.ignite) {
                        continue;
                    }
                    entity2.setFireTicks((int)(this.discFireTicks * 20.0));
                    new FireDamageTimer(entity2, this.player);
                }
                else {
                    if (!(entity2 instanceof Projectile)) {
                        continue;
                    }
                    entity2.remove();
                }
            }
        }
    }
    
    @Override
    public String getName() {
        return "FireShield";
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public long getCooldown() {
        return this.shield ? this.shieldCooldown : this.discCooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public double getCollisionRadius() {
        return this.shield ? this.radius : this.discRadius;
    }
    
    public boolean isShield() {
        return this.shield;
    }
    
    public void setShield(final boolean shield) {
        this.shield = shield;
    }
    
    public boolean isIgnite() {
        return this.ignite;
    }
    
    public void setIgnite(final boolean ignite) {
        this.ignite = ignite;
    }
    
    public long getDuration() {
        return this.shield ? this.shieldDuration : this.discDuration;
    }
    
    public void setDiscDuration(final long duration) {
        this.discDuration = duration;
    }
    
    public void setShieldDuration(final long duration) {
        this.shieldDuration = duration;
    }
    
    public long getInterval() {
        return this.interval;
    }
    
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    public double getRadius() {
        return this.radius;
    }
    
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    public double getDiscRadius() {
        return this.discRadius;
    }
    
    public void setDiscRadius(final double discRadius) {
        this.discRadius = discRadius;
    }
    
    public double getFireTicks(final boolean shield) {
        return shield ? this.shieldFireTicks : this.discFireTicks;
    }
    
    public void setFireTicks(final double fireTicks, final boolean shield) {
        if (shield) {
            this.shieldFireTicks = fireTicks;
        }
        else {
            this.discFireTicks = fireTicks;
        }
    }
    
    public void setDiscCooldown(final long cooldown) {
        this.discCooldown = cooldown;
    }
    
    public void setShieldCooldown(final long cooldown) {
        this.shieldCooldown = cooldown;
    }
}
