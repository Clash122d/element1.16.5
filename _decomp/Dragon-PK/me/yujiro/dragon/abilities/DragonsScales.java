// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon.abilities;

import com.projectkorra.projectkorra.util.DamageHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Consumer;
import me.yujiro.dragon.Methods;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.yujiro.dragon.Dragon;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.Map;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.FireAbility;

public class DragonsScales extends FireAbility
{
    private long cooldown;
    private long duration;
    private double clickRadius;
    private double shiftRange;
    private double shiftLength;
    private double shiftGrowSpeed;
    private double shiftHeight;
    private double collisionRadius;
    private long startTime;
    private Location origin;
    private Location loc;
    private Vector dir;
    private boolean hasShifted;
    private double currentShiftRange;
    private List<Location> coneLocs;
    private List<Location> wallLocs;
    private Vector normalisedxzvector;
    private Vector orthagonalLeft;
    private Vector orthagonalRight;
    private int reflectCount;
    private final Map<Entity, Long> reflectEntityCooldown;
    
    public DragonsScales(final Player player) {
        super(player);
        this.reflectCount = 0;
        this.reflectEntityCooldown = (Map<Entity, Long>)FastMap.newMap();
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public void setFields() {
        this.cooldown = Dragon.plugin.getConfig().getLong("Dragon.DragonsScales.Cooldown");
        this.duration = Dragon.plugin.getConfig().getLong("Dragon.DragonsScales.Duration");
        this.clickRadius = Dragon.plugin.getConfig().getDouble("Dragon.DragonsScales.ClickRadius");
        this.shiftRange = Dragon.plugin.getConfig().getDouble("Dragon.DragonsScales.ShiftRange");
        this.shiftLength = Dragon.plugin.getConfig().getDouble("Dragon.DragonsScales.ShiftLength");
        this.shiftGrowSpeed = Dragon.plugin.getConfig().getDouble("Dragon.DragonsScales.ShiftGrowSpeed");
        this.shiftHeight = Dragon.plugin.getConfig().getDouble("Dragon.DragonsScales.ShiftHeight");
        this.collisionRadius = Dragon.plugin.getConfig().getDouble("Dragon.DragonsScales.CollisionRadius");
        this.startTime = System.currentTimeMillis();
        this.origin = this.player.getEyeLocation();
        this.dir = this.origin.getDirection();
        this.loc = this.origin.clone().add(this.dir.clone());
        this.hasShifted = false;
        this.currentShiftRange = 0.0;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public String getName() {
        return "DragonsScales";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.startTime > this.duration) {
            this.remove();
            return;
        }
        this.origin = this.player.getEyeLocation();
        this.dir = this.origin.getDirection();
        this.loc = this.origin.clone().add(this.dir.clone());
        if (!this.hasShifted) {
            this.coneLocs = new ArrayList<Location>();
            final double radius = this.clickRadius * 1.5;
            Methods.affectedEntities(this.loc, radius, this.player, (Consumer<LivingEntity>)(entity -> {
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, entity.getLocation())) {
                    return;
                }
                DamageHandler.damageEntity((Entity)entity, 1.0, (Ability)this);
            }));
            final Set<Entity> reflectedEntities = this.reflectEntities(this.loc, radius, 1.0, false);
            if (!reflectedEntities.isEmpty()) {
                ++this.reflectCount;
            }
            for (final Entity entity : reflectedEntities) {
                this.reflectEntityCooldown.put(entity, System.currentTimeMillis());
            }
            if (this.reflectCount >= 3) {
                this.remove();
                return;
            }
            for (double d = 0.2; d < this.clickRadius; d += 0.5) {
                final Vector orthagonal = GeneralMethods.getOrthogonalVector(this.dir, 90.0, d);
                for (double theta = 0.0; theta < 360.0; theta += 30.0) {
                    final Location temploc = this.loc.clone().add(Methods.rotateAroundAxis(orthagonal.clone(), this.dir, Math.toRadians(theta)).add(this.dir.clone().multiply(d)));
                    this.coneLocs.add(temploc);
                    ParticleEffect.FLAME.display(temploc, 0.1f, 0.1f, 0.1f, 0.0f, 1);
                }
            }
        }
        else {
            this.currentShiftRange += this.shiftGrowSpeed;
            if (this.currentShiftRange > this.shiftRange) {
                this.remove();
                return;
            }
            final double radius = 10.0;
            this.reflectEntities(this.loc, radius, 1.5, true);
            Methods.affectedEntities(this.loc, radius, this.player, (Consumer<LivingEntity>)(entity -> {
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, entity.getLocation())) {
                    return;
                }
                DamageHandler.damageEntity((Entity)entity, 3.0, (Ability)this);
            }));
            this.wallLocs = new ArrayList<Location>();
            for (double d2 = -this.shiftLength / 2.0; d2 < this.shiftLength / 2.0; d2 += 0.4) {
                for (double h = 0.0; h < this.shiftHeight; h += 0.2) {
                    final Location tempLocLeft = this.player.getLocation().add(this.orthagonalLeft.clone().multiply(this.currentShiftRange)).add(new Vector(0.0, h, 0.0)).add(this.normalisedxzvector.clone().multiply(d2));
                    final Location tempLocRight = this.player.getLocation().add(this.orthagonalRight.clone().multiply(this.currentShiftRange)).add(new Vector(0.0, h, 0.0)).add(this.normalisedxzvector.clone().multiply(d2));
                    this.wallLocs.add(tempLocLeft);
                    this.wallLocs.add(tempLocRight);
                    ParticleEffect.FLAME.display(tempLocLeft, 0.1f, 0.1f, 0.1f, 0.0f, 1);
                    ParticleEffect.FLAME.display(tempLocRight, 0.1f, 0.1f, 0.1f, 0.0f, 1);
                }
            }
        }
    }
    
    private Set<Entity> reflectEntities(final Location origin, final double radius, final double reflectStrength, final boolean ignoreReflectCooldown) {
        final Set<Entity> entities = new HashSet<Entity>();
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(origin, radius)) {
            if (entity == this.player) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, entity.getLocation())) {
                continue;
            }
            if (!ignoreReflectCooldown) {
                final Long cooldown = this.reflectEntityCooldown.get(entity);
                if (cooldown != null && System.currentTimeMillis() - cooldown <= 250L) {
                    continue;
                }
            }
            final Vector velocity = entity.getVelocity().clone();
            velocity.setX(entity.getLocation().getX() - origin.getX());
            velocity.setZ(entity.getLocation().getZ() - origin.getZ());
            velocity.normalize();
            velocity.multiply(reflectStrength);
            GeneralMethods.setVelocity(entity, velocity);
            entity.setFallDistance(0.0f);
            entities.add(entity);
        }
        return entities;
    }
    
    public double getCollisionRadius() {
        return this.collisionRadius;
    }
    
    public boolean isCollidable() {
        return true;
    }
    
    public List<Location> getLocations() {
        if (!this.hasShifted) {
            return this.coneLocs;
        }
        return this.wallLocs;
    }
    
    public void onClick() {
        this.remove();
    }
    
    public void onShift() {
        if (!this.hasShifted) {
            this.hasShifted = true;
            final double pitch = Math.toRadians(this.player.getLocation().getPitch());
            final double yaw = Math.toRadians(this.player.getLocation().getYaw());
            this.normalisedxzvector = new Vector(-Math.cos(pitch) * Math.sin(yaw), 0.0, Math.cos(pitch) * Math.cos(yaw));
            this.orthagonalLeft = Methods.rotateAroundY(this.normalisedxzvector.clone(), Math.toRadians(90.0));
            this.orthagonalRight = Methods.rotateAroundY(this.normalisedxzvector.clone(), Math.toRadians(270.0));
        }
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Yujiro\nPrince Zuko used this to easily counter Princess Azula's deadly strike in an Agni Kai.";
    }
    
    public String getInstructions() {
        return "Left click to enable, click again to disable. Alternatively tap shift to protect your sides.";
    }
}
