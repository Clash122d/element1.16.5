// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.blood;

import java.util.concurrent.ConcurrentHashMap;
import me.frep.vulcan.api.event.VulcanFlagEvent;
import lombok.Generated;
import java.util.Collection;
import java.time.Duration;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Map;
import org.bukkit.entity.Creature;
import com.projectkorra.projectkorra.util.TempPotionEffect;
import java.util.function.Predicate;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.List;
import java.util.Iterator;
import com.projectkorra.projectkorra.object.HorizontalVelocityTracker;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.avatar.AvatarState;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.util.Vector;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.concurrent.ConcurrentMap;
import com.projectkorra.projectkorra.ability.TargetableAbility;
import com.projectkorra.projectkorra.ability.BloodAbility;

public class Bloodbending extends BloodAbility implements TargetableAbility
{
    private static final ConcurrentMap<Entity, Player> TARGETED_ENTITIES;
    private boolean canOnlyBeUsedAtNight;
    private boolean canBeUsedOnUndeadMobs;
    private boolean onlyUsableDuringMoon;
    private boolean canBloodbendOtherBloodbenders;
    private double range;
    private long time;
    private long holdTime;
    private long cooldown;
    private double throwFactor;
    private LivingEntity entityTarget;
    private Vector vector;
    
    public Bloodbending(final Player player) {
        super(player);
        final Bloodbending ability = CoreAbility.getAbility(player, Bloodbending.class);
        if (ability != null) {
            ability.remove();
            return;
        }
        this.canOnlyBeUsedAtNight = CoreAbility.getConfig().getBoolean("Abilities.Water.Bloodbending.CanOnlyBeUsedAtNight");
        this.canBeUsedOnUndeadMobs = CoreAbility.getConfig().getBoolean("Abilities.Water.Bloodbending.CanBeUsedOnUndeadMobs");
        this.onlyUsableDuringMoon = CoreAbility.getConfig().getBoolean("Abilities.Water.Bloodbending.CanOnlyBeUsedDuringFullMoon");
        this.canBloodbendOtherBloodbenders = CoreAbility.getConfig().getBoolean("Abilities.Water.Bloodbending.CanBloodbendOtherBloodbenders");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water.Bloodbending.Range");
        this.holdTime = CoreAbility.getConfig().getInt("Abilities.Water.Bloodbending.HoldTime");
        this.cooldown = CoreAbility.getConfig().getInt("Abilities.Water.Bloodbending.Cooldown");
        this.throwFactor = CoreAbility.getConfig().getDouble("Abilities.Water.Bloodbending.ThrowFactor");
        this.vector = new Vector(0, 0, 0);
        if (this.canOnlyBeUsedAtNight && !ElementalAbility.isNight(player.getWorld()) && !this.bPlayer.canBloodbendAtAnytime()) {
            return;
        }
        if (this.onlyUsableDuringMoon && !ElementalAbility.isFullMoon(player.getWorld()) && !this.bPlayer.canBloodbendAtAnytime()) {
            return;
        }
        if (!this.bPlayer.canBend(this) && !this.bPlayer.isAvatarState()) {
            return;
        }
        this.range = (int)WaterAbility.getNightFactor(this.range, player.getWorld());
        if (this.bPlayer.isAvatarState()) {
            this.range += AvatarState.getValue(1.5);
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(player.getLocation(), this.range)) {
                if (entity instanceof LivingEntity) {
                    if (entity instanceof final Player enemyPlayer) {
                        final BendingPlayer enemyBPlayer = BendingPlayer.getBendingPlayer(enemyPlayer);
                        if (enemyBPlayer == null || GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation()) || enemyBPlayer.isAvatarState() || entity.getEntityId() == player.getEntityId()) {
                            continue;
                        }
                        if (enemyBPlayer.canBendIgnoreBindsCooldowns(this)) {
                            continue;
                        }
                    }
                    DamageHandler.damageEntity(entity, 0.0, this);
                    AirAbility.breakBreathbendingHold(entity);
                    Bloodbending.TARGETED_ENTITIES.put(entity, player);
                }
            }
        }
        else {
            List<LivingEntity> entities = new ArrayList<LivingEntity>();
            for (int i = 0; i < this.range; ++i) {
                final Location location = GeneralMethods.getTargetedLocation(player, i, ElementalAbility.getTransparentMaterials());
                final List<LivingEntity> tmp = new ArrayList<LivingEntity>();
                for (final Entity entity2 : GeneralMethods.getEntitiesAroundPoint(location, 1.7)) {
                    if (entity2 instanceof final LivingEntity livingEntity) {
                        tmp.add(livingEntity);
                    }
                }
                entities = tmp;
                entities.remove(player);
                if (!entities.isEmpty() && !entities.contains(player)) {
                    break;
                }
            }
            if (entities.isEmpty()) {
                return;
            }
            this.entityTarget = entities.get(0);
            if (this.entityTarget == null || GeneralMethods.isRegionProtectedFromBuild(this, this.entityTarget.getLocation()) || this.entityTarget.getEntityId() == player.getEntityId()) {
                return;
            }
            final LivingEntity entityTarget = this.entityTarget;
            if (entityTarget instanceof final Player targetPlayer) {
                final BendingPlayer targetBPlayer = BendingPlayer.getBendingPlayer(targetPlayer);
                if (targetBPlayer != null) {
                    if (targetBPlayer.isUnderControlImmunity()) {
                        return;
                    }
                    if (targetBPlayer.canBloodbend() && !this.canBloodbendOtherBloodbenders) {
                        return;
                    }
                    if (targetBPlayer.isAvatarState()) {
                        return;
                    }
                    if (targetBPlayer.canBloodbendAtAnytime() && !this.canBloodbendOtherBloodbenders) {
                        return;
                    }
                }
            }
            else if (!this.canBeUsedOnUndeadMobs && ElementalAbility.isUndead((Entity)this.entityTarget)) {
                return;
            }
            DamageHandler.damageEntity((Entity)this.entityTarget, 0.0, this);
            HorizontalVelocityTracker.remove((Entity)this.entityTarget);
            AirAbility.breakBreathbendingHold((Entity)this.entityTarget);
            Bloodbending.TARGETED_ENTITIES.put((Entity)this.entityTarget, player);
        }
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    public static void launch(final Player player) {
        final Bloodbending bloodbending = CoreAbility.getAbility(player, Bloodbending.class);
        if (bloodbending != null) {
            bloodbending.launch();
        }
    }
    
    public static boolean isBloodbent(final Entity entity) {
        return entity != null && Bloodbending.TARGETED_ENTITIES.containsKey(entity);
    }
    
    public static void removeBloodbent(final Entity entity) {
        if (entity == null) {
            return;
        }
        Bloodbending.TARGETED_ENTITIES.remove(entity);
    }
    
    public static Location getBloodbendingLocation(final Entity entity) {
        if (entity == null) {
            return null;
        }
        final Player target = Bloodbending.TARGETED_ENTITIES.get(entity);
        if (target != null) {
            return target.getLocation();
        }
        return null;
    }
    
    public static Vector getBloodbendingVector(final Entity entity) {
        if (entity == null) {
            return null;
        }
        final Player target = Bloodbending.TARGETED_ENTITIES.get(entity);
        if (target == null) {
            return null;
        }
        final Bloodbending bb = CoreAbility.getAbility(target, Bloodbending.class);
        if (bb == null) {
            return null;
        }
        return bb.vector;
    }
    
    public static BendingPlayer getBloodbender(final Entity entity) {
        if (entity == null) {
            return null;
        }
        final Player target = Bloodbending.TARGETED_ENTITIES.get(entity);
        if (target == null) {
            return null;
        }
        final Bloodbending bb = CoreAbility.getAbility(target, Bloodbending.class);
        if (bb == null) {
            return null;
        }
        return bb.getBendingPlayer();
    }
    
    private void launch() {
        final Location location = this.player.getLocation();
        for (final Entity entity : Bloodbending.TARGETED_ENTITIES.keySet()) {
            this.bypassAntiCheat(entity);
            final Location target = entity.getLocation().clone();
            Vector vector = new Vector(0, 0, 0);
            if (location.getWorld().equals(target.getWorld())) {
                vector = GeneralMethods.getDirection(location, GeneralMethods.getTargetedLocation(this.player, location.distance(target), new Material[0]));
            }
            vector.normalize();
            entity.setVelocity(vector.multiply(this.throwFactor));
            new HorizontalVelocityTracker(entity, this.player, 200L, this);
        }
        this.remove();
        this.bPlayer.addCooldown(this);
    }
    
    @Override
    public void progress() {
        final PotionEffect effect = new PotionEffect(PotionEffectType.SLOW, 60, 1);
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (this.holdTime > 0L && System.currentTimeMillis() - this.time > this.holdTime) {
            this.remove();
            this.bPlayer.addCooldown(this);
            return;
        }
        if (!this.canBeUsedOnUndeadMobs) {
            Bloodbending.TARGETED_ENTITIES.keySet().removeIf((Predicate<? super Object>)ElementalAbility::isUndead);
        }
        if (this.onlyUsableDuringMoon && !ElementalAbility.isFullMoon(this.player.getWorld()) && !this.bPlayer.canBloodbendAtAnytime()) {
            this.remove();
            return;
        }
        if (this.canOnlyBeUsedAtNight && !ElementalAbility.isNight(this.player.getWorld()) && !this.bPlayer.canBloodbendAtAnytime()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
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
        if (this.bPlayer.isAvatarState()) {
            final List<Entity> entities = new ArrayList<Entity>();
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.range)) {
                if (GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation())) {
                    continue;
                }
                if (!(entity instanceof LivingEntity)) {
                    continue;
                }
                if (entity instanceof final Player player) {
                    final BendingPlayer targetBPlayer = BendingPlayer.getBendingPlayer(player);
                    if (targetBPlayer != null) {
                        if (!targetBPlayer.canBeBloodbent()) {
                            continue;
                        }
                        if (entity.getEntityId() == this.player.getEntityId()) {
                            continue;
                        }
                    }
                }
                entities.add(entity);
                if (!Bloodbending.TARGETED_ENTITIES.containsKey(entity)) {
                    DamageHandler.damageEntity(entity, 0.0, this);
                    Bloodbending.TARGETED_ENTITIES.put(entity, this.player);
                }
                if (this.player.getWorld() != entity.getLocation().getWorld()) {
                    Bloodbending.TARGETED_ENTITIES.remove(entity);
                }
                else {
                    if (!(entity instanceof Player)) {
                        continue;
                    }
                    final Player targetPlayer = (Player)entity;
                    entity.setVelocity(this.vector);
                    new TempPotionEffect((LivingEntity)targetPlayer, effect);
                    entity.setFallDistance(0.0f);
                    if (entity instanceof final Creature creature) {
                        creature.setTarget((LivingEntity)null);
                    }
                    AirAbility.breakBreathbendingHold(entity);
                }
            }
            final Iterator<Map.Entry<Entity, Player>> iterator = (Iterator<Map.Entry<Entity, Player>>)Bloodbending.TARGETED_ENTITIES.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<Entity, Player> entry = iterator.next();
                final Entity entity2 = entry.getKey();
                final Player pl = entry.getValue();
                if (!entities.contains(entity2) && pl == this.player) {
                    iterator.remove();
                }
            }
        }
        else {
            final Iterator<Entity> iterator2 = Bloodbending.TARGETED_ENTITIES.keySet().iterator();
            while (iterator2.hasNext()) {
                final Entity entity3 = iterator2.next();
                if (entity3 instanceof final Player pl2) {
                    final BendingPlayer targetBPlayer = BendingPlayer.getBendingPlayer(pl2);
                    if (targetBPlayer != null) {
                        if (!targetBPlayer.canBeBloodbent()) {
                            iterator2.remove();
                            continue;
                        }
                        if (targetBPlayer.isAvatarState()) {
                            iterator2.remove();
                            continue;
                        }
                    }
                }
                final Location newLocation = entity3.getLocation();
                if (this.player.getWorld() != newLocation.getWorld()) {
                    iterator2.remove();
                }
            }
            final Player pl3 = Bloodbending.TARGETED_ENTITIES.get(this.entityTarget);
            if (pl3 == null) {
                this.remove();
                return;
            }
            if (pl3 != this.player) {
                this.remove();
                return;
            }
            this.bypassAntiCheat((Entity)this.entityTarget);
            final Location location = GeneralMethods.getTargetedLocation(this.player, 6.0, ElementalAbility.getTransparentMaterials());
            double distance = 0.0;
            if (location.getWorld().equals(this.entityTarget.getWorld())) {
                distance = location.distance(this.entityTarget.getLocation());
            }
            final double dx = location.getX() - this.entityTarget.getLocation().getX();
            final double dy = location.getY() - this.entityTarget.getLocation().getY();
            final double dz = location.getZ() - this.entityTarget.getLocation().getZ();
            this.vector = new Vector(dx, dy, dz);
            this.vector.normalize().multiply(0.5);
            if (distance < 0.6) {
                this.vector = new Vector(0, 0, 0);
            }
            this.entityTarget.setVelocity(this.vector);
            new TempPotionEffect(this.entityTarget, effect);
            this.entityTarget.setFallDistance(0.0f);
            final LivingEntity entityTarget = this.entityTarget;
            if (entityTarget instanceof final Creature creature2) {
                creature2.setTarget((LivingEntity)null);
            }
            AirAbility.breakBreathbendingHold((Entity)this.entityTarget);
        }
    }
    
    @Override
    public void remove() {
        if (!this.bPlayer.isAvatarState() && this.entityTarget != null && System.currentTimeMillis() < this.getStartTime() + 1200L) {
            this.bPlayer.addCooldown(this);
        }
        Bloodbending.TARGETED_ENTITIES.entrySet().removeIf(entityPlayerEntry -> entityPlayerEntry.getValue() == this.player);
        super.remove();
    }
    
    @Override
    public String getName() {
        return "Bloodbending";
    }
    
    @Override
    public Location getLocation() {
        if (this.entityTarget != null) {
            return this.entityTarget.getLocation();
        }
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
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
    public List<Location> getLocations() {
        final List<Location> locations = new ArrayList<Location>();
        if (this.player != null) {
            locations.add(this.player.getLocation());
        }
        return locations;
    }
    
    private void bypassAntiCheat(final Entity entity) {
        if (entity instanceof final Player victimPlayer) {
            ProjectKorra.vulcanBypassManager.applyTempBypass(Duration.ofSeconds(5L), event -> {
                if (!event.getPlayer().equals(victimPlayer)) {
                    return false;
                }
                else {
                    final String check = event.getCheck().getName();
                    return check.equals("jump") || check.equals("flight");
                }
            });
        }
    }
    
    @Override
    public Collection<LivingEntity> getTargetedEntities() {
        return List.of(this.entityTarget);
    }
    
    @Generated
    public boolean isCanOnlyBeUsedAtNight() {
        return this.canOnlyBeUsedAtNight;
    }
    
    @Generated
    public boolean isCanBeUsedOnUndeadMobs() {
        return this.canBeUsedOnUndeadMobs;
    }
    
    @Generated
    public boolean isOnlyUsableDuringMoon() {
        return this.onlyUsableDuringMoon;
    }
    
    @Generated
    public boolean isCanBloodbendOtherBloodbenders() {
        return this.canBloodbendOtherBloodbenders;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public long getHoldTime() {
        return this.holdTime;
    }
    
    @Generated
    public double getThrowFactor() {
        return this.throwFactor;
    }
    
    @Generated
    public LivingEntity getEntityTarget() {
        return this.entityTarget;
    }
    
    @Generated
    public Vector getVector() {
        return this.vector;
    }
    
    @Generated
    public void setCanOnlyBeUsedAtNight(final boolean canOnlyBeUsedAtNight) {
        this.canOnlyBeUsedAtNight = canOnlyBeUsedAtNight;
    }
    
    @Generated
    public void setCanBeUsedOnUndeadMobs(final boolean canBeUsedOnUndeadMobs) {
        this.canBeUsedOnUndeadMobs = canBeUsedOnUndeadMobs;
    }
    
    @Generated
    public void setOnlyUsableDuringMoon(final boolean onlyUsableDuringMoon) {
        this.onlyUsableDuringMoon = onlyUsableDuringMoon;
    }
    
    @Generated
    public void setCanBloodbendOtherBloodbenders(final boolean canBloodbendOtherBloodbenders) {
        this.canBloodbendOtherBloodbenders = canBloodbendOtherBloodbenders;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setHoldTime(final long holdTime) {
        this.holdTime = holdTime;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setThrowFactor(final double throwFactor) {
        this.throwFactor = throwFactor;
    }
    
    @Generated
    public void setEntityTarget(final LivingEntity entityTarget) {
        this.entityTarget = entityTarget;
    }
    
    @Generated
    public void setVector(final Vector vector) {
        this.vector = vector;
    }
    
    static {
        TARGETED_ENTITIES = new ConcurrentHashMap<Entity, Player>();
    }
}
