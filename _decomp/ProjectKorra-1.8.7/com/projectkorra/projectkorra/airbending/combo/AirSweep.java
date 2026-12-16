// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.combo;

import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.time.Duration;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Arrow;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import com.projectkorra.projectkorra.firebending.combo.FireComboStream;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirSweep extends AirAbility implements ComboAbility
{
    private final ArrayList<Entity> affectedEntities;
    private int progressCounter;
    private long cooldown;
    @Attribute("Damage")
    private double damage;
    @Attribute("Speed")
    private double speed;
    @Attribute("Range")
    private double range;
    @Attribute("Power")
    private double knockback;
    private Location origin;
    private Location currentLoc;
    private Location destination;
    private Vector direction;
    private List<BukkitRunnable> tasks;
    
    public AirSweep(final Player player) {
        super(player);
        this.affectedEntities = new ArrayList<Entity>();
        this.tasks = new ArrayList<BukkitRunnable>();
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Air.AirSweep.Damage");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Air.AirSweep.Range");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air.AirSweep.Speed");
        this.knockback = CoreAbility.getConfig().getDouble("Abilities.Air.AirSweep.Knockback");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air.AirSweep.Cooldown");
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirSweep.Damage");
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirSweep.Range");
            this.knockback = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirSweep.Knockback");
        }
        this.bPlayer.addCooldown(this);
        this.start();
    }
    
    @Override
    public String getName() {
        return "AirSweep";
    }
    
    @Override
    public boolean isCollidable() {
        return true;
    }
    
    @Override
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            final ArrayList<BukkitRunnable> newTasks = new ArrayList<BukkitRunnable>();
            final double collisionDistanceSquared = Math.pow(this.getCollisionRadius() + collision.getAbilitySecond().getCollisionRadius(), 2.0);
            for (final BukkitRunnable task : this.getTasks()) {
                if (task instanceof final FireComboStream stream) {
                    if (stream.getLocation().distanceSquared(collision.getLocationSecond()) > collisionDistanceSquared) {
                        newTasks.add(stream);
                    }
                    else {
                        stream.cancel();
                    }
                }
                else {
                    newTasks.add(task);
                }
            }
            this.setTasks(newTasks);
        }
    }
    
    @Override
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final BukkitRunnable task : this.getTasks()) {
            if (task instanceof final FireComboStream stream) {
                locations.add(stream.getLocation());
            }
        }
        return locations;
    }
    
    @Override
    public void progress() {
        ++this.progressCounter;
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.currentLoc != null && GeneralMethods.isRegionProtectedFromBuild(this, this.currentLoc)) {
            this.remove();
            return;
        }
        if (this.origin == null) {
            this.direction = this.player.getEyeLocation().getDirection().normalize();
            this.origin = this.player.getLocation().add(this.direction.clone().multiply(10));
        }
        if (this.progressCounter < 8) {
            return;
        }
        if (this.destination == null) {
            this.destination = this.player.getLocation().add(this.player.getEyeLocation().getDirection().normalize().multiply(10));
            final Vector origToDest = GeneralMethods.getDirection(this.origin, this.destination);
            for (double i = 0.0; i < 30.0; ++i) {
                final Vector vec = GeneralMethods.getDirection(this.player.getLocation(), this.origin.clone().add(origToDest.clone().multiply(i / 30.0)));
                final FireComboStream fs = new FireComboStream(this.player, this, vec, this.player.getLocation(), this.range, this.speed);
                fs.setDensity(1);
                fs.setSpread(0.0f);
                fs.setUseNewParticles(true);
                fs.setParticleEffect(AirAbility.getAirbendingParticles());
                fs.setCollides(false);
                fs.runTaskTimer((Plugin)ProjectKorra.plugin, (long)(i / 2.5), 1L);
                this.tasks.add(fs);
            }
        }
        this.manageAirVectors();
    }
    
    public void manageAirVectors() {
        for (int i = 0; i < this.tasks.size(); ++i) {
            if (this.tasks.get(i).isCancelled()) {
                this.tasks.remove(i);
                --i;
            }
        }
        if (this.tasks.size() == 0) {
            this.remove();
            return;
        }
        for (int i = 0; i < this.tasks.size(); ++i) {
            final FireComboStream fStream = this.tasks.get(i);
            final Location loc = fStream.getLocation();
            if (GeneralMethods.isRegionProtectedFromBuild(this, loc)) {
                fStream.remove();
                return;
            }
            if (!this.isTransparent(loc.getBlock()) && !this.isTransparent(loc.clone().add(0.0, 0.2, 0.0).getBlock())) {
                fStream.remove();
                return;
            }
            if (i % 3 == 0) {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(loc, 2.5)) {
                    if (GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation())) {
                        this.remove();
                        return;
                    }
                    if (entity.equals(this.player) || this.affectedEntities.contains(entity)) {
                        continue;
                    }
                    this.affectedEntities.add(entity);
                    if (this.knockback != 0.0 && !(entity instanceof Arrow)) {
                        final Vector force = fStream.getDirection();
                        entity.setVelocity(force.multiply(this.knockback));
                        this.bypassAntiCheat(entity);
                    }
                    if (this.damage == 0.0 || !(entity instanceof LivingEntity)) {
                        continue;
                    }
                    if (fStream.getAbility().getName().equalsIgnoreCase("AirSweep")) {
                        DamageHandler.damageEntity(entity, this.damage, this);
                    }
                    else {
                        DamageHandler.damageEntity(entity, this.damage, this);
                    }
                }
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        for (final BukkitRunnable task : this.tasks) {
            task.cancel();
        }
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
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public Location getLocation() {
        return this.origin;
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new AirSweep(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> airSweep = new ArrayList<ComboManager.AbilityInformation>();
        airSweep.add(new ComboManager.AbilityInformation("AirSwipe", ClickType.LEFT_CLICK));
        airSweep.add(new ComboManager.AbilityInformation("AirSwipe", ClickType.LEFT_CLICK));
        airSweep.add(new ComboManager.AbilityInformation("AirBurst", ClickType.SHIFT_DOWN));
        airSweep.add(new ComboManager.AbilityInformation("AirBurst", ClickType.LEFT_CLICK));
        return airSweep;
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
    
    public int getProgressCounter() {
        return this.progressCounter;
    }
    
    public void setProgressCounter(final int progressCounter) {
        this.progressCounter = progressCounter;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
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
    
    public double getKnockback() {
        return this.knockback;
    }
    
    public void setKnockback(final double knockback) {
        this.knockback = knockback;
    }
    
    public List<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    public List<BukkitRunnable> getTasks() {
        return this.tasks;
    }
    
    public void setTasks(final List<BukkitRunnable> tasks) {
        this.tasks = tasks;
    }
    
    @Override
    public String getInstructions() {
        return "AirSwipe (Left Click) > AirSwipe (Left Click) > AirBurst (Hold Shift) > AirBurst (Left Click)";
    }
    
    private void bypassAntiCheat(final Entity entity) {
        if (entity instanceof final Player player) {
            ProjectKorra.vulcanBypassManager.applyTempBypass(Duration.ofSeconds(5L), event -> {
                if (!event.getPlayer().equals(player)) {
                    return false;
                }
                else {
                    final String check = event.getCheck().getName();
                    return check.equals("jump") || check.equals("flight");
                }
            });
        }
    }
}
