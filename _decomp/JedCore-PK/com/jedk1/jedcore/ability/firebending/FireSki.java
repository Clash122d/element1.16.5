// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.jedk1.jedcore.JCMethods;
import java.util.Iterator;
import com.jedk1.jedcore.util.FireTick;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.util.Vector;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.World;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.collision.CollisionDetector;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireSki extends FireAbility implements AddonAbility
{
    private Location location;
    private long time;
    private boolean couldFly;
    private boolean wasFlying;
    private long cooldown;
    private long duration;
    private double speed;
    private boolean ignite;
    private int fireTicks;
    private double requiredHeight;
    
    public FireSki(final Player player) {
        super(player);
        this.couldFly = false;
        this.wasFlying = false;
        if (!this.isEnabled()) {
            return;
        }
        if (hasAbility(player, (Class)FireSki.class)) {
            final FireSki fs = (FireSki)getAbility(player, (Class)FireSki.class);
            fs.remove();
            return;
        }
        if (!this.bPlayer.canBend(getAbility("FireJet"))) {
            return;
        }
        this.setFields();
        if (CollisionDetector.isOnGround((Entity)player) || CollisionDetector.distanceAboveGround((Entity)player) < this.requiredHeight) {
            return;
        }
        this.couldFly = player.getAllowFlight();
        this.wasFlying = player.isFlying();
        this.time = System.currentTimeMillis();
        this.location = player.getLocation();
        player.setAllowFlight(true);
        player.setFlying(true);
        this.bPlayer.addCooldown((Ability)getAbility("FireJet"), this.getCooldown());
        this.start();
    }
    
    public static boolean isPunchActivated(final World world) {
        final ConfigurationSection config = JedCoreConfig.getConfig(world);
        return config.getBoolean("Abilities.Fire.FireSki.PunchActivated");
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Fire.FireSki.Cooldown");
        this.duration = config.getLong("Abilities.Fire.FireSki.Duration");
        this.speed = config.getDouble("Abilities.Fire.FireSki.Speed");
        this.ignite = config.getBoolean("Abilities.Fire.FireSki.IgniteEntities");
        this.fireTicks = config.getInt("Abilities.Fire.FireSki.FireTicks");
        this.requiredHeight = config.getDouble("Abilities.Fire.FireSki.RequiredHeight");
    }
    
    private void allowFlight() {
        this.player.setAllowFlight(true);
        this.player.setFlying(true);
    }
    
    private void removeFlight() {
        this.player.setAllowFlight(false);
        this.player.setFlying(false);
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns(getAbility("FireJet"))) {
            this.remove();
            return;
        }
        if (this.collision()) {
            this.remove();
            return;
        }
        this.movePlayer();
        if (System.currentTimeMillis() > this.time + this.duration || isWater(this.player.getLocation().getBlock())) {
            this.remove();
        }
    }
    
    private void movePlayer() {
        (this.location = this.player.getEyeLocation()).setPitch(0.0f);
        final Vector dV = this.location.getDirection().normalize();
        Vector travel = new Vector();
        if (this.getPlayerDistance() > 1.8) {
            this.removeFlight();
            travel = new Vector(dV.getX() * this.speed, -0.09, dV.getZ() * this.speed);
        }
        else if (this.getPlayerDistance() < 1.7) {
            this.allowFlight();
            travel = new Vector(dV.getX() * this.speed, 0.2, dV.getZ() * this.speed);
        }
        else {
            travel = new Vector(dV.getX() * this.speed, 0.0, dV.getZ() * this.speed);
        }
        playFirebendingSound(this.player.getLocation());
        this.createBeam();
        if (this.ignite) {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation().clone().add(0.0, -1.0, 0.0), 2.0)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                    FireTick.set(entity, this.fireTicks);
                }
            }
        }
        this.player.setVelocity(travel);
        this.player.setFallDistance(0.0f);
    }
    
    private double getPlayerDistance() {
        final Location l = this.player.getLocation().clone();
        while (l.getBlock() != null && l.getBlockY() > 1 && !GeneralMethods.isSolid(l.getBlock())) {
            l.add(0.0, -0.1, 0.0);
        }
        return this.player.getLocation().getY() - l.getY();
    }
    
    private void createBeam() {
        final Location right = this.player.getEyeLocation().add(this.getRightHeadDirection(this.player).multiply(1.75));
        right.setPitch(-15.0f);
        final Location right2 = right.subtract(right.getDirection().multiply(4)).add(0.0, -1.5, 0.0);
        final Location left = this.player.getEyeLocation().add(this.getLeftHeadDirection(this.player).multiply(1.75));
        left.setPitch(-15.0f);
        final Location left2 = left.subtract(left.getDirection().multiply(4)).add(0.0, -1.5, 0.0);
        double size = 0.0;
        for (final Location l : JCMethods.getLinePoints(this.player.getEyeLocation().add(0.0, -0.5, 0.0).add(this.getRightHeadDirection(this.player).multiply(0.2)), right2, 6)) {
            size += 0.05;
            ParticleEffect.SMOKE.display(l, (float)(Math.random() * size + 0.01), (float)(Math.random() * size + 0.01), (float)(Math.random() * size + 0.01), 0.08f, 1);
            ParticleEffect.FLAME.display(l, (float)(Math.random() * size + 0.01), (float)(Math.random() * size + 0.01), (float)(Math.random() * size + 0.01), 0.08f, 4);
        }
        size = 0.0;
        for (final Location l : JCMethods.getLinePoints(this.player.getEyeLocation().add(0.0, -0.5, 0.0).add(this.getLeftHeadDirection(this.player).multiply(0.2)), left2, 6)) {
            size += 0.05;
            ParticleEffect.SMOKE.display(l, (float)(Math.random() * size + 0.01), (float)(Math.random() * size + 0.01), (float)(Math.random() * size + 0.01), 0.08f, 1);
            ParticleEffect.FLAME.display(l, (float)(Math.random() * size + 0.01), (float)(Math.random() * size + 0.01), (float)(Math.random() * size + 0.01), 0.08f, 4);
        }
    }
    
    public Vector getRightHeadDirection(final Player player) {
        final Vector direction = player.getLocation().getDirection().normalize();
        return new Vector(-direction.getZ(), 0.0, direction.getX()).normalize();
    }
    
    public Vector getLeftHeadDirection(final Player player) {
        final Vector direction = player.getLocation().getDirection().normalize();
        return new Vector(direction.getZ(), 0.0, -direction.getX()).normalize();
    }
    
    private boolean collision() {
        final Location l = this.player.getEyeLocation();
        l.setPitch(0.0f);
        final Vector dV = l.getDirection().normalize();
        l.add(new Vector(dV.getX() * 0.8, 0.0, dV.getZ() * 0.8));
        return l.getBlock().getType().isSolid() || l.clone().add(0.0, -1.0, 0.0).getBlock().getType().isSolid() || l.clone().add(0.0, -2.0, 0.0).getBlock().getType().isSolid();
    }
    
    public void remove() {
        this.removeFlight();
        if (this.couldFly) {
            this.player.setAllowFlight(this.couldFly);
            this.player.setFlying(this.wasFlying);
        }
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "FireSki";
    }
    
    public boolean isHiddenAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire.FireSki.Enabled");
    }
}
