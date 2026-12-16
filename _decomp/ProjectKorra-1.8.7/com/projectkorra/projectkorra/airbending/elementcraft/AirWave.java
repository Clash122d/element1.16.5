// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import lombok.Generated;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.AirWaveConfig;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.earthbending.lava.LavaFlow;
import org.bukkit.Material;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Collection;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.entity.Entity;
import java.util.List;
import org.bukkit.util.Vector;
import java.util.Map;
import java.util.Random;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirWave extends AirAbility implements Upgradeable
{
    int level;
    private static final int MAX_AFFECTABLE_ENTITIES = 10;
    private boolean charging;
    private int arc;
    private int particles;
    private int stepSize;
    @Attribute("ChargeTime")
    private long maxChargeTime;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Damage")
    private double damage;
    @Attribute("Power")
    private double pushFactor;
    @Attribute("Speed")
    private double speed;
    @Attribute("Range")
    private double range;
    @Attribute("Radius")
    private double radius;
    private double maxChargeFactor;
    private Location origin;
    private Random random;
    private Map<Vector, Location> elements;
    private List<Entity> affectedEntities;
    Expireable remove;
    
    public AirWave(final Player player) {
        this(player, false);
    }
    
    public AirWave(final Player player, final boolean charging) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.damage = this.getSkillConfig().getDamage(this.level);
        if (CoreAbility.hasAbility(player, AirWave.class)) {
            for (final AirWave ability : CoreAbility.getAbilities(player, AirWave.class)) {
                if (ability.charging) {
                    ability.launch();
                    ability.charging = false;
                    return;
                }
            }
        }
        this.charging = charging;
        this.origin = player.getEyeLocation();
        this.particles = CoreAbility.getConfig().getInt("Abilities.Air.AirWave.Particles", 3);
        this.arc = CoreAbility.getConfig().getInt("Abilities.Air.AirWave.Arc", 22);
        this.stepSize = CoreAbility.getConfig().getInt("Abilities.Air.AirWave.StepSize", 4);
        this.maxChargeTime = CoreAbility.getConfig().getLong("Abilities.Air.AirWave.MaxChargeTime", 2500L);
        this.pushFactor = CoreAbility.getConfig().getDouble("Abilities.Air.AirWave.Push", 0.5);
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air.AirWave.Speed", 15.0) * (ProjectKorra.time_step / 1000.0);
        this.range = CoreAbility.getConfig().getDouble("Abilities.Air.AirWave.Range", 9.0);
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Air.AirWave.Radius", 2.0);
        this.maxChargeFactor = CoreAbility.getConfig().getDouble("Abilities.Air.AirWave.ChargeFactor", 3.0);
        this.random = new Random();
        this.elements = (Map<Vector, Location>)FastMap.newMap();
        this.affectedEntities = new ArrayList<Entity>();
        if (this.bPlayer.isOnCooldown(this) || player.getEyeLocation().getBlock().isLiquid()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBend(this)) {
            this.remove();
            return;
        }
        if (!charging) {
            this.launch();
        }
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Air.AirWave.Cooldown");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirWave.Damage");
            this.pushFactor = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirWave.Push");
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirWave.Range");
            this.radius = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirWave.Radius");
        }
        this.start();
    }
    
    @Deprecated
    public static boolean removeSwipesAroundPoint(final Location loc, final double radius) {
        boolean removed = false;
        for (final AirWave aSwipe : CoreAbility.getAbilities(AirWave.class)) {
            for (final Location vectorLoc : aSwipe.getElements().values()) {
                if (vectorLoc.getWorld() == loc.getWorld() && vectorLoc.distanceSquared(loc) <= radius * radius) {
                    aSwipe.remove();
                    removed = true;
                }
            }
        }
        return removed;
    }
    
    public static int getMaxAffectableEntities() {
        return 10;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.charging) {
            if (this.elements.isEmpty()) {
                this.remove();
                return;
            }
            this.advanceSwipe();
        }
        else if (!this.player.isSneaking()) {
            double factor = 1.0;
            if (System.currentTimeMillis() >= this.getStartTime() + this.maxChargeTime) {
                factor = this.maxChargeFactor;
            }
            else {
                factor = this.maxChargeFactor * (System.currentTimeMillis() - this.getStartTime()) / this.maxChargeTime;
            }
            this.charging = false;
            this.launch();
            factor = Math.max(1.0, factor);
            this.damage *= factor;
            this.pushFactor *= factor;
        }
        else if (System.currentTimeMillis() >= this.getStartTime() + this.maxChargeTime) {
            AirAbility.playAirbendingParticles(this.player.getEyeLocation(), this.particles);
        }
    }
    
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    @Override
    public Location getLocation() {
        return this.elements.isEmpty() ? null : this.elements.values().iterator().next();
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public boolean isCollidable() {
        return this.origin != null;
    }
    
    @Override
    public double getCollisionRadius() {
        return this.getRadius();
    }
    
    @Override
    public List<Location> getLocations() {
        return new ArrayList<Location>(this.elements.values());
    }
    
    private void advanceSwipe() {
        this.affectedEntities.clear();
        if (this.remove != null && this.remove.isExpired()) {
            this.remove();
            return;
        }
        final Iterator<Map.Entry<Vector, Location>> iterator = this.elements.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<Vector, Location> entry = iterator.next();
            final Vector direction = entry.getKey();
            Location location = entry.getValue();
            final Vector newDirection = direction.clone().multiply(this.speed);
            location = location.clone().add(newDirection);
            entry.setValue(location);
            if (location.distanceSquared(this.origin) > this.range * this.range || GeneralMethods.isRegionProtectedFromBuild(this, location)) {
                this.remove();
                return;
            }
            final Block block = location.getBlock();
            if (!ElementalAbility.isTransparent(this.player, block)) {
                this.remove();
                return;
            }
            for (final Block testblock : GeneralMethods.getBlocksAroundPoint(location, this.radius)) {
                if (testblock.getType() == Material.FIRE) {
                    testblock.setType(Material.AIR);
                }
            }
            if (block.getType() != Material.AIR) {
                if (block.getType().equals((Object)Material.SNOW)) {
                    continue;
                }
                iterator.remove();
                if (!ElementalAbility.isLava(block)) {
                    continue;
                }
                if (LavaFlow.isLavaFlowBlock(block)) {
                    LavaFlow.removeBlock(block);
                }
                else if (block.getData() == 0) {
                    TempBlockManager.createTempBlock(block, Material.OBSIDIAN);
                }
                else {
                    TempBlockManager.createTempBlock(block, Material.COBBLESTONE);
                }
            }
            else {
                AirAbility.playAirbendingParticles(location, this.particles, 0.2f, 0.2f, 0.0f);
                if (this.random.nextInt(4) == 0) {
                    AirAbility.playAirbendingSound(location);
                }
                this.affectPeople(location, newDirection);
            }
        }
        if (this.elements.isEmpty()) {
            this.remove();
        }
    }
    
    private void affectPeople(final Location location, final Vector direction) {
        final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(location, this.radius);
        for (int i = 0; i < entities.size(); ++i) {
            final Entity entity = entities.get(i);
            if (GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation())) {
                return;
            }
            if (entity.getEntityId() != this.player.getEntityId() && entity instanceof LivingEntity) {
                if (entity instanceof Player && Commands.invincible.contains(entity.getName())) {
                    return;
                }
                if (entities.size() < 10) {
                    GeneralMethods.setVelocity(entity, direction.multiply(this.pushFactor));
                }
                if (!this.affectedEntities.contains(entity)) {
                    if (this.damage != 0.0) {
                        DamageHandler.damageEntity(entity, this.damage, this);
                    }
                    this.affectedEntities.add(entity);
                }
                if (entity instanceof final Player player) {
                    ProjectKorra.flightHandler.createInstance(player, this.player, 1000L, this.getName());
                }
                AirAbility.breakBreathbendingHold(entity);
            }
            else if (entity.getEntityId() != this.player.getEntityId() && !(entity instanceof LivingEntity)) {
                GeneralMethods.setVelocity(entity, direction.multiply(this.pushFactor));
            }
        }
        if (!this.affectedEntities.isEmpty() && this.remove == null) {
            this.remove = new Expireable(200L, System.currentTimeMillis());
        }
    }
    
    @Override
    public void remove() {
        this.elements.clear();
        super.remove();
    }
    
    private void launch() {
        this.bPlayer.addCooldown(this.getName(), this.cooldown);
        this.origin = this.player.getEyeLocation();
        for (double i = -this.arc; i <= this.arc; i += this.stepSize) {
            final double angle = Math.toRadians(i);
            final Vector direction = this.player.getEyeLocation().getDirection().clone();
            final double x = direction.getX();
            final double z = direction.getZ();
            final double vx = x * Math.cos(angle) - z * Math.sin(angle);
            final double vz = x * Math.sin(angle) + z * Math.cos(angle);
            direction.setX(vx);
            direction.setZ(vz);
            this.elements.put(direction, this.origin);
        }
    }
    
    @Override
    public AirWaveConfig getSkillConfig() {
        return AirWaveConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.G;
    }
    
    @Generated
    public int getLevel() {
        return this.level;
    }
    
    @Generated
    public boolean isCharging() {
        return this.charging;
    }
    
    @Generated
    public int getArc() {
        return this.arc;
    }
    
    @Generated
    public int getParticles() {
        return this.particles;
    }
    
    @Generated
    public int getStepSize() {
        return this.stepSize;
    }
    
    @Generated
    public long getMaxChargeTime() {
        return this.maxChargeTime;
    }
    
    @Generated
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getPushFactor() {
        return this.pushFactor;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getMaxChargeFactor() {
        return this.maxChargeFactor;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public Random getRandom() {
        return this.random;
    }
    
    @Generated
    public Map<Vector, Location> getElements() {
        return this.elements;
    }
    
    @Generated
    public List<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    @Generated
    public Expireable getRemove() {
        return this.remove;
    }
    
    @Generated
    public void setLevel(final int level) {
        this.level = level;
    }
    
    @Generated
    public void setCharging(final boolean charging) {
        this.charging = charging;
    }
    
    @Generated
    public void setArc(final int arc) {
        this.arc = arc;
    }
    
    @Generated
    public void setParticles(final int particles) {
        this.particles = particles;
    }
    
    @Generated
    public void setStepSize(final int stepSize) {
        this.stepSize = stepSize;
    }
    
    @Generated
    public void setMaxChargeTime(final long maxChargeTime) {
        this.maxChargeTime = maxChargeTime;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public void setPushFactor(final double pushFactor) {
        this.pushFactor = pushFactor;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public void setMaxChargeFactor(final double maxChargeFactor) {
        this.maxChargeFactor = maxChargeFactor;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setRandom(final Random random) {
        this.random = random;
    }
    
    @Generated
    public void setElements(final Map<Vector, Location> elements) {
        this.elements = elements;
    }
    
    @Generated
    public void setAffectedEntities(final List<Entity> affectedEntities) {
        this.affectedEntities = affectedEntities;
    }
    
    @Generated
    public void setRemove(final Expireable remove) {
        this.remove = remove;
    }
}
