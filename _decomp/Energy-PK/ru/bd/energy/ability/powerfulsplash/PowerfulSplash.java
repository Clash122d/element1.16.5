// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.powerfulsplash;

import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import java.util.Collection;
import java.util.Random;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Sound;
import java.util.function.Consumer;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import ru.bd.energy.Methods;
import org.bukkit.Particle;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import ru.bd.energy.EnergyAbility;

public class PowerfulSplash extends EnergyAbility
{
    private double range;
    private double damageRadius;
    private double damage;
    private double pointsInterval;
    private int lineLength;
    private long prepareTime;
    private long actionTime;
    private long startPrepareTime;
    private long startActionTime;
    private boolean isStarted;
    
    public PowerfulSplash(final Player player) {
        super(player);
        this.isStarted = false;
        if (!this.bPlayer.canBend((CoreAbility)this) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation()) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = this.config.getLong("Cooldown");
        this.range = this.config.getDouble("Range");
        this.damageRadius = this.config.getDouble("DamageRadius");
        this.damage = this.config.getDouble("Damage");
        this.pointsInterval = this.config.getDouble("PointsInterval");
        this.lineLength = this.config.getInt("LineLength");
        this.prepareTime = this.config.getLong("PrepareTime");
        this.actionTime = this.config.getLong("ActionTime");
        this.startPrepareTime = System.currentTimeMillis();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
        }
        if (System.currentTimeMillis() - this.startPrepareTime < this.prepareTime) {
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            final Location location = this.player.getEyeLocation();
            location.getWorld().spawnParticle(Particle.PORTAL, location, 5);
        }
        else {
            if (this.player.isSneaking() && !this.isStarted) {
                final Vector direction = this.player.getEyeLocation().getDirection();
                final Location location2 = this.player.getEyeLocation().add(direction);
                Methods.spawnDarkPurpleParticles(location2);
                this.spawnLightPurpleParticles(location2);
                this.spawnPurpleParticles(location2);
                return;
            }
            if (!this.isStarted) {
                this.isStarted = true;
                this.startActionTime = System.currentTimeMillis();
            }
            if (System.currentTimeMillis() - this.startActionTime < this.actionTime) {
                this.createSplash();
                return;
            }
            this.remove();
            this.bPlayer.addCooldown((Ability)this);
        }
    }
    
    private void createSplash() {
        final Vector direction = this.player.getEyeLocation().getDirection();
        final List<Location> startPoints = this.getStartPoints();
        final List<Location> splash = new ArrayList<Location>();
        for (double i = 0.0; i < this.range; i += this.pointsInterval) {
            for (final Location loc : startPoints) {
                if (GeneralMethods.isSolid(loc.getBlock())) {
                    continue;
                }
                loc.add(direction.clone().multiply(this.pointsInterval));
                splash.add(loc.clone());
                this.damageEntities(loc);
            }
        }
        splash.forEach(this::spawnParticles);
        Methods.playSound(Sound.ENTITY_WITHER_SHOOT, this.player.getLocation());
    }
    
    private void spawnParticles(final Location location) {
        final int rnd = new Random().nextInt(6);
        if (rnd == 1) {
            Methods.spawnDarkPurpleParticles(location);
        }
        else if (rnd == 2) {
            this.spawnPurpleParticles(location);
        }
        else if (rnd == 3) {
            this.spawnLightPurpleParticles(location);
        }
    }
    
    private List<Location> getStartPoints() {
        final Location center = this.player.getEyeLocation().clone();
        final List<Location> locations = new ArrayList<Location>();
        locations.add(center);
        locations.addAll(this.getLineByPith(center, 90));
        locations.addAll(this.getLineByPith(center, -90));
        return locations;
    }
    
    private List<Location> getLineByPith(final Location center, final int pitch) {
        final List<Location> result = new ArrayList<Location>();
        final Location startLoc = center.clone();
        startLoc.setPitch(center.getPitch() + pitch);
        for (int i = 0; i < this.lineLength; ++i) {
            startLoc.add(startLoc.getDirection().multiply(this.pointsInterval));
            result.add(startLoc.clone());
        }
        return result;
    }
    
    private void damageEntities(final Location location) {
        location.getWorld().getNearbyEntities(location, this.damageRadius, this.damageRadius, this.damageRadius).stream().filter(entity -> entity instanceof LivingEntity && !entity.equals(this.player)).forEach(entity -> DamageHandler.damageEntity(entity, this.damage, (Ability)this));
    }
    
    private void spawnPurpleParticles(final Location location) {
        Methods.displayParticle(location, 0.73, 0.13, 0.79);
    }
    
    private void spawnLightPurpleParticles(final Location location) {
        Methods.displayParticle(location, 0.94, 0.26, 1.0);
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0436\u0430\u0442\u044c Shift";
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
        return "PowerfulSplash";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
}
