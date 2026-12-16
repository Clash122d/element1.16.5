// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import me.frep.vulcan.api.event.VulcanFlagEvent;
import lombok.Generated;
import java.util.Collection;
import java.time.Duration;
import com.projectkorra.projectkorra.ProjectKorra;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.command.Commands;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.List;
import org.bukkit.entity.Creature;
import com.projectkorra.projectkorra.util.DamageHandler;
import java.util.Set;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import com.jedk1.jedcore.util.ThrownEntityTracker;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.object.HorizontalVelocityTracker;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.TargetableAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.BloodAbility;

public class Bloodbending extends BloodAbility implements AddonAbility, TargetableAbility
{
    private LivingEntity entityTarget;
    private boolean nightOnly;
    private boolean fullMoonOnly;
    private boolean undeadMobs;
    private boolean bloodbendingThroughBlocks;
    private int distance;
    private long holdtime;
    private long cooldown;
    private long time;
    private BendingPlayer victimBPlayer;
    private boolean grabbed;
    
    public Bloodbending(final Player player) {
        super(player);
        if (this.player == null || !this.isEligible(player, true)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis() + this.holdtime;
        if (this.grab()) {
            this.start();
        }
    }
    
    public static void launch(final Player player) {
        final Bloodbending bloodbending = (Bloodbending)getAbility(player, (Class)Bloodbending.class);
        if (bloodbending != null) {
            bloodbending.launch();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.nightOnly = config.getBoolean("Abilities.Water.Bloodbending.NightOnly");
        this.fullMoonOnly = config.getBoolean("Abilities.Water.Bloodbending.FullMoonOnly");
        this.undeadMobs = config.getBoolean("Abilities.Water.Bloodbending.UndeadMobs");
        this.bloodbendingThroughBlocks = config.getBoolean("Abilities.Water.Bloodbending.IgnoreWalls");
        this.distance = config.getInt("Abilities.Water.Bloodbending.Distance");
        this.holdtime = config.getLong("Abilities.Water.Bloodbending.HoldTime");
        this.cooldown = config.getLong("Abilities.Water.Bloodbending.Cooldown");
    }
    
    public boolean isEligible(final Player player, final boolean hasAbility) {
        return this.bPlayer.canBend((CoreAbility)this) && this.bPlayer.canBloodbend() && (!hasAbility || !hasAbility(player, (Class)Bloodbending.class)) && (!this.nightOnly || isNight(player.getWorld()) || this.bPlayer.canBloodbendAtAnytime()) && (!this.fullMoonOnly || isFullMoon(player.getWorld()) || this.bPlayer.canBloodbendAtAnytime());
    }
    
    private void launch() {
        Vector direction = GeneralMethods.getDirection(this.player.getEyeLocation(), VersionUtil.getTargetedLocation(this.player, 20.0, new Material[0]));
        direction = direction.normalize();
        direction.multiply(3);
        this.bypassAntiCheat((Entity)this.entityTarget);
        this.entityTarget.setVelocity(direction);
        new HorizontalVelocityTracker((Entity)this.entityTarget, this.player, 200L, (Ability)this);
        new ThrownEntityTracker((Ability)this, (Entity)this.entityTarget, this.player, 200L);
        this.remove();
    }
    
    private boolean grab() {
        List<LivingEntity> entities = new ArrayList<LivingEntity>();
        for (int i = 0; i < this.distance; ++i) {
            Location location;
            if (this.bloodbendingThroughBlocks) {
                location = this.player.getTargetBlock((Set)null, i).getLocation();
            }
            else {
                location = VersionUtil.getTargetedLocationTransparent(this.player, i);
            }
            final List<LivingEntity> tmp = new ArrayList<LivingEntity>();
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(location, 1.7)) {
                if (entity instanceof final LivingEntity livingEntity) {
                    tmp.add(livingEntity);
                }
            }
            entities = tmp;
            entities.remove(this.player);
            if (!entities.isEmpty() && !entities.contains(this.player)) {
                break;
            }
        }
        if (entities.isEmpty()) {
            return false;
        }
        final LivingEntity livingEntity2 = entities.get(0);
        if (livingEntity2 == null) {
            return false;
        }
        if (!this.undeadMobs && com.projectkorra.projectkorra.waterbending.blood.Bloodbending.isUndead((Entity)livingEntity2)) {
            return false;
        }
        if (livingEntity2 instanceof final Player targetPlayer) {
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(targetPlayer.getUniqueId());
            if (bendingPlayer != null && bendingPlayer.isUnderControlImmunity()) {
                return false;
            }
            if (!this.canBeBloodbent(targetPlayer)) {
                return false;
            }
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "Bloodbending", livingEntity2.getLocation())) {
            return false;
        }
        for (final Bloodbending bb : getAbilities((Class)Bloodbending.class)) {
            if (bb.entityTarget.getEntityId() == livingEntity2.getEntityId()) {
                return false;
            }
        }
        DamageHandler.damageEntity((Entity)(this.entityTarget = livingEntity2), 0.0, (Ability)this);
        HorizontalVelocityTracker.remove((Entity)this.entityTarget);
        final LivingEntity entityTarget = this.entityTarget;
        if (entityTarget instanceof final Creature creature) {
            creature.setTarget((LivingEntity)null);
        }
        if (livingEntity2 instanceof final Player victimPlayer) {
            if (BendingPlayer.getBendingPlayer(victimPlayer) != null) {
                this.victimBPlayer = BendingPlayer.getBendingPlayer(victimPlayer);
            }
        }
        return true;
    }
    
    private boolean canBeBloodbent(final Player player) {
        return !Commands.invincible.contains(player.getName());
    }
    
    public void progress() {
        if (!this.isEligible(this.player, false)) {
            this.remove();
            return;
        }
        if (!this.grabbed && this.entityTarget instanceof Player && this.victimBPlayer != null) {
            this.victimBPlayer.blockChi();
            this.grabbed = true;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time) {
            this.remove();
            return;
        }
        final Location playerLocation = this.player.getLocation();
        if (playerLocation.getWorld() != this.entityTarget.getWorld()) {
            this.remove();
            return;
        }
        if (playerLocation.distanceSquared(this.entityTarget.getLocation()) > 1024.0) {
            this.remove();
            return;
        }
        final LivingEntity entityTarget = this.entityTarget;
        Label_0209: {
            if (entityTarget instanceof final Player victimPlayer) {
                if (!victimPlayer.isOnline()) {
                    break Label_0209;
                }
            }
            if (!this.entityTarget.isDead()) {
                final Location oldLocation = this.entityTarget.getLocation();
                final Location loc = VersionUtil.getTargetedLocation(this.player, (int)this.player.getLocation().distance(oldLocation), new Material[0]);
                final double distance = loc.distance(oldLocation);
                final Vector v = GeneralMethods.getDirection(oldLocation, VersionUtil.getTargetedLocation(this.player, 10.0, new Material[0]));
                if (distance > 1.2) {
                    this.entityTarget.setVelocity(v.normalize().multiply(0.8));
                }
                else {
                    this.entityTarget.setVelocity(new Vector(0, 0, 0));
                }
                this.entityTarget.setFallDistance(0.0f);
                final LivingEntity entityTarget2 = this.entityTarget;
                if (entityTarget2 instanceof final Creature creature) {
                    creature.setTarget((LivingEntity)null);
                }
                AirAbility.breakBreathbendingHold((Entity)this.entityTarget);
                return;
            }
        }
        this.remove();
    }
    
    public void remove() {
        if (this.player.isOnline()) {
            this.bPlayer.addCooldown((Ability)this);
        }
        final LivingEntity entityTarget = this.entityTarget;
        if (entityTarget instanceof final Player targetPlayer) {
            if (this.victimBPlayer != null) {
                targetPlayer.setSneaking(false);
                this.victimBPlayer.unblockChi();
            }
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
        return "Bloodbending";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.Bloodbending.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.Bloodbending.Enabled");
    }
    
    private void bypassAntiCheat(final Entity entity) {
        if (entity instanceof final Player targetPlayer) {
            ProjectKorra.vulcanBypassManager.applyTempBypass(Duration.ofSeconds(5L), event -> {
                if (!event.getPlayer().equals(targetPlayer)) {
                    return false;
                }
                else {
                    final String check = event.getCheck().getName();
                    return check.equals("jump") || check.equals("flight");
                }
            });
        }
    }
    
    public Collection<LivingEntity> getTargetedEntities() {
        return List.of(this.entityTarget);
    }
    
    @Generated
    public LivingEntity getEntityTarget() {
        return this.entityTarget;
    }
    
    @Generated
    public boolean isNightOnly() {
        return this.nightOnly;
    }
    
    @Generated
    public boolean isFullMoonOnly() {
        return this.fullMoonOnly;
    }
    
    @Generated
    public boolean isUndeadMobs() {
        return this.undeadMobs;
    }
    
    @Generated
    public boolean isBloodbendingThroughBlocks() {
        return this.bloodbendingThroughBlocks;
    }
    
    @Generated
    public int getDistance() {
        return this.distance;
    }
    
    @Generated
    public long getHoldtime() {
        return this.holdtime;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public BendingPlayer getVictimBPlayer() {
        return this.victimBPlayer;
    }
    
    @Generated
    public boolean isGrabbed() {
        return this.grabbed;
    }
    
    @Generated
    public void setEntityTarget(final LivingEntity entityTarget) {
        this.entityTarget = entityTarget;
    }
    
    @Generated
    public void setNightOnly(final boolean nightOnly) {
        this.nightOnly = nightOnly;
    }
    
    @Generated
    public void setFullMoonOnly(final boolean fullMoonOnly) {
        this.fullMoonOnly = fullMoonOnly;
    }
    
    @Generated
    public void setUndeadMobs(final boolean undeadMobs) {
        this.undeadMobs = undeadMobs;
    }
    
    @Generated
    public void setBloodbendingThroughBlocks(final boolean bloodbendingThroughBlocks) {
        this.bloodbendingThroughBlocks = bloodbendingThroughBlocks;
    }
    
    @Generated
    public void setDistance(final int distance) {
        this.distance = distance;
    }
    
    @Generated
    public void setHoldtime(final long holdtime) {
        this.holdtime = holdtime;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setVictimBPlayer(final BendingPlayer victimBPlayer) {
        this.victimBPlayer = victimBPlayer;
    }
    
    @Generated
    public void setGrabbed(final boolean grabbed) {
        this.grabbed = grabbed;
    }
}
