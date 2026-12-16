// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.combo;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.command.Commands;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.HashSet;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.entity.Player;
import java.util.Set;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirStream extends AirAbility implements ComboAbility
{
    private final ArrayList<Entity> affectedEntities;
    private final Set<Player> flights;
    private long cooldown;
    private long time;
    @Attribute("Speed")
    private double speed;
    @Attribute("Range")
    private double range;
    private double airStreamMaxEntityHeight;
    private double airStreamEntityCarryDuration;
    private Location origin;
    private Location currentLoc;
    private Location destination;
    private Vector direction;
    private ArrayList<BukkitRunnable> tasks;
    
    public AirStream(final Player player) {
        super(player);
        this.affectedEntities = new ArrayList<Entity>();
        this.tasks = new ArrayList<BukkitRunnable>();
        this.flights = new HashSet<Player>();
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.range = CoreAbility.getConfig().getDouble("Abilities.Air.AirStream.Range");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air.AirStream.Speed");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air.AirStream.Cooldown");
        this.airStreamMaxEntityHeight = CoreAbility.getConfig().getDouble("Abilities.Air.AirStream.EntityHeight");
        this.airStreamEntityCarryDuration = (double)CoreAbility.getConfig().getLong("Abilities.Air.AirStream.EntityDuration");
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirStream.Range");
            this.airStreamMaxEntityHeight = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirStream.EntityHeight");
            this.airStreamEntityCarryDuration = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirStream.EntityDuration");
        }
        this.bPlayer.addCooldown(this);
        this.start();
    }
    
    @Override
    public String getName() {
        return "AirStream";
    }
    
    @Override
    public boolean isCollidable() {
        return true;
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.currentLoc != null && GeneralMethods.isRegionProtectedFromBuild(this, this.currentLoc)) {
            this.remove();
            return;
        }
        if (this.destination == null) {
            this.origin = this.player.getEyeLocation();
            this.currentLoc = this.origin.clone();
        }
        final Entity target = GeneralMethods.getTargetedEntity(this.player, this.range);
        if (target instanceof Player && Commands.invincible.contains(target.getName())) {
            return;
        }
        if (target != null && target.getLocation().distanceSquared(this.currentLoc) > 49.0) {
            this.destination = target.getLocation();
        }
        else {
            this.destination = GeneralMethods.getTargetedLocation(this.player, this.range, ElementalAbility.getTransparentMaterials());
        }
        this.direction = GeneralMethods.getDirection(this.currentLoc, this.destination).normalize();
        this.currentLoc.add(this.direction.clone().multiply(this.speed));
        if (this.player.getWorld() != this.currentLoc.getWorld()) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (this.player.getWorld().equals(this.currentLoc.getWorld()) && Math.abs(this.player.getLocation().distanceSquared(this.currentLoc)) > this.range * this.range) {
            this.remove();
            return;
        }
        if (this.affectedEntities.size() > 0 && System.currentTimeMillis() - this.time >= this.airStreamEntityCarryDuration) {
            this.remove();
            return;
        }
        if (!this.isTransparent(this.currentLoc.getBlock())) {
            this.remove();
            return;
        }
        if (this.currentLoc.getY() - this.origin.getY() > this.airStreamMaxEntityHeight) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, this.currentLoc)) {
            this.remove();
            return;
        }
        if (!this.isTransparent(this.currentLoc.getBlock())) {
            this.currentLoc.subtract(this.direction.clone().multiply(this.speed));
        }
        for (int i = 0; i < 10; ++i) {
            final BukkitRunnable br = new BukkitRunnable() {
                final Location loc = AirStream.this.currentLoc.clone();
                final Vector dir = AirStream.this.direction.clone();
                
                public void run() {
                    for (int angle = -180; angle <= 180; angle += 45) {
                        final Vector orthog = GeneralMethods.getOrthogonalVector(this.dir.clone(), angle, 0.5);
                        AirAbility.playAirbendingParticles(this.loc.clone().add(orthog), 1, 0.0f, 0.0f, 0.0f);
                    }
                }
            };
            br.runTaskLater((Plugin)ProjectKorra.plugin, (long)(i * 2));
            this.tasks.add(br);
        }
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.currentLoc, 2.8)) {
            if (this.affectedEntities.size() == 0) {
                this.time = System.currentTimeMillis();
            }
            if (!entity.equals(this.player) && !this.affectedEntities.contains(entity)) {
                this.affectedEntities.add(entity);
                if (!(entity instanceof Player)) {
                    continue;
                }
                final Player ep = (Player)entity;
                ProjectKorra.flightHandler.createInstance(ep, this.player, this.getName());
                this.flights.add(ep);
            }
        }
        for (final Entity entity : this.affectedEntities) {
            final Vector force = GeneralMethods.getDirection(entity.getLocation(), this.currentLoc);
            entity.setVelocity(force.clone().normalize().multiply(this.speed));
            entity.setFallDistance(0.0f);
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        for (final BukkitRunnable task : this.tasks) {
            task.cancel();
        }
        for (final Player flyer : this.flights) {
            ProjectKorra.flightHandler.removeInstance(flyer, this.getName());
        }
        this.flights.clear();
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public Location getLocation() {
        return this.currentLoc;
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new AirStream(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> airStream = new ArrayList<ComboManager.AbilityInformation>();
        airStream.add(new ComboManager.AbilityInformation("AirShield", ClickType.SHIFT_DOWN));
        airStream.add(new ComboManager.AbilityInformation("AirSuction", ClickType.LEFT_CLICK));
        airStream.add(new ComboManager.AbilityInformation("AirBlast", ClickType.LEFT_CLICK));
        return airStream;
    }
    
    public Location getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    public Location getCurrentLoc() {
        return this.currentLoc;
    }
    
    public void setCurrentLoc(final Location currentLoc) {
        this.currentLoc = currentLoc;
    }
    
    public Location getDestination() {
        return this.destination;
    }
    
    public void setDestination(final Location destination) {
        this.destination = destination;
    }
    
    public Vector getDirection() {
        return this.direction;
    }
    
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public double getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public double getAirStreamMaxEntityHeight() {
        return this.airStreamMaxEntityHeight;
    }
    
    public void setAirStreamMaxEntityHeight(final double airStreamMaxEntityHeight) {
        this.airStreamMaxEntityHeight = airStreamMaxEntityHeight;
    }
    
    public double getAirStreamEntityCarryDuration() {
        return this.airStreamEntityCarryDuration;
    }
    
    public void setAirStreamEntityCarryDuration(final double airStreamEntityCarryDuration) {
        this.airStreamEntityCarryDuration = airStreamEntityCarryDuration;
    }
    
    public ArrayList<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    public ArrayList<BukkitRunnable> getTasks() {
        return this.tasks;
    }
    
    public void setTasks(final ArrayList<BukkitRunnable> tasks) {
        this.tasks = tasks;
    }
    
    public Set<Player> getFlights() {
        return this.flights;
    }
    
    @Override
    public String getInstructions() {
        return "AirShield (Hold Shift) > AirSuction (Left Click) > AirBlast (Left Click)";
    }
}
