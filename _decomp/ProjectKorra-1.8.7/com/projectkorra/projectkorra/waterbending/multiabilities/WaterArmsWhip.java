// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.multiabilities;

import java.util.HashMap;
import lombok.Generated;
import org.bukkit.entity.Creature;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import org.bukkit.World;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import java.util.Map;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterArmsWhip extends WaterAbility
{
    private static final Map<LivingEntity, WaterArmsWhip> GRABBED_ENTITIES;
    private boolean reverting;
    private boolean hasDamaged;
    private boolean catched;
    private boolean grabbed;
    private boolean catchRespectRegions;
    private boolean usageCooldownEnabled;
    private int whipLength;
    private int whipLengthWeak;
    private int whipLengthNight;
    private int whipLengthFullMoon;
    private int initLength;
    private int punchLength;
    private int punchLengthNight;
    private int punchLengthFullMoon;
    private int activeLength;
    private int whipSpeed;
    private long holdTime;
    private long usageCooldown;
    private long time;
    private double pullMultiplier;
    private double punchDamage;
    private double playerHealth;
    private WaterArms.Arm arm;
    private Whip ability;
    private LivingEntity grabbedEntity;
    private Location end;
    private WaterArms waterArms;
    
    public WaterArmsWhip(final Player player, final Whip ability) {
        super(player);
        this.ability = ability;
        this.reverting = false;
        this.hasDamaged = false;
        this.catched = false;
        this.grabbed = false;
        this.catchRespectRegions = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterArms.Whip.Catch.RespectRegions");
        this.usageCooldownEnabled = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Enabled");
        this.whipLength = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Whip.MaxLength");
        this.whipLengthWeak = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Whip.MaxLengthWeak");
        this.whipLengthNight = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Whip.NightAugments.MaxLength.Normal");
        this.whipLengthFullMoon = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Whip.NightAugments.MaxLength.FullMoon");
        this.initLength = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Arms.InitialLength");
        this.punchLength = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Whip.Punch.MaxLength");
        this.punchLengthNight = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Whip.Punch.NightAugments.MaxLength.Normal");
        this.punchLengthFullMoon = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Whip.Punch.NightAugments.MaxLength.FullMoon");
        this.activeLength = this.initLength;
        this.whipSpeed = 1;
        this.holdTime = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Whip.Grab.HoldTime");
        this.pullMultiplier = CoreAbility.getConfig().getDouble("Abilities.Water.WaterArms.Whip.Pull.Multiplier");
        this.punchDamage = CoreAbility.getConfig().getDouble("Abilities.Water.WaterArms.Whip.Punch.PunchDamage");
        switch (ability) {
            case PULL: {
                this.usageCooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Pull");
                break;
            }
            case PUNCH: {
                this.usageCooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Punch");
                break;
            }
            case CATCH: {
                this.usageCooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Catch");
                break;
            }
            case GRAB: {
                this.usageCooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Grab");
                break;
            }
            default: {
                this.usageCooldown = 200L;
                break;
            }
        }
        final WaterArmsWhip waw = CoreAbility.getAbility(player, WaterArmsWhip.class);
        if (waw != null) {
            if (waw.grabbed) {
                waw.grabbed = false;
                if (waw.grabbedEntity != null) {
                    WaterArmsWhip.GRABBED_ENTITIES.remove(waw.grabbedEntity);
                    waw.grabbedEntity.setVelocity(waw.grabbedEntity.getVelocity().multiply(2.5));
                }
                return;
            }
            if (!waw.arm.equals(CoreAbility.getAbility(player, WaterArms.class).getActiveArm())) {
                return;
            }
        }
        this.getAugments();
        this.createInstance();
    }
    
    public static void checkValidEntities() {
        for (final LivingEntity livingEnt : WaterArmsWhip.GRABBED_ENTITIES.keySet()) {
            final WaterArmsWhip whip = WaterArmsWhip.GRABBED_ENTITIES.get(livingEnt);
            if (!whip.isRemoved()) {
                if (whip.grabbedEntity != null) {
                    continue;
                }
                WaterArmsWhip.GRABBED_ENTITIES.remove(livingEnt);
            }
            else {
                WaterArmsWhip.GRABBED_ENTITIES.remove(livingEnt);
            }
        }
    }
    
    public static void progressAllCleanup() {
        checkValidEntities();
    }
    
    public static void removeAllCleanup() {
        WaterArmsWhip.GRABBED_ENTITIES.clear();
    }
    
    public static Map<LivingEntity, WaterArmsWhip> getGrabbedEntities() {
        return WaterArmsWhip.GRABBED_ENTITIES;
    }
    
    private void getAugments() {
        if (this.ability.equals(Whip.PUNCH)) {
            this.whipLength = this.punchLength;
        }
        final World world = this.player.getWorld();
        if (ElementalAbility.isNight(world)) {
            if (GeneralMethods.hasRPG()) {
                if (ElementalAbility.isLunarEclipse(world)) {
                    if (this.ability.equals(Whip.PUNCH)) {
                        this.whipLength = this.punchLengthFullMoon;
                    }
                    else {
                        this.whipLength = this.whipLengthFullMoon;
                    }
                }
                else if (ElementalAbility.isFullMoon(world)) {
                    if (this.ability.equals(Whip.PUNCH)) {
                        this.whipLength = this.punchLengthFullMoon;
                    }
                    else {
                        this.whipLength = this.whipLengthFullMoon;
                    }
                }
                else if (this.ability.equals(Whip.PUNCH)) {
                    this.whipLength = this.punchLengthNight;
                }
                else {
                    this.whipLength = this.whipLengthNight;
                }
            }
            else if (ElementalAbility.isFullMoon(world)) {
                if (this.ability.equals(Whip.PUNCH)) {
                    this.whipLength = this.punchLengthFullMoon;
                }
                else {
                    this.whipLength = this.whipLengthFullMoon;
                }
            }
            else if (this.ability.equals(Whip.PUNCH)) {
                this.whipLength = this.punchLengthNight;
            }
            else {
                this.whipLength = this.whipLengthNight;
            }
        }
    }
    
    private void createInstance() {
        this.waterArms = CoreAbility.getAbility(this.player, WaterArms.class);
        if (this.waterArms != null) {
            this.waterArms.switchPreferredArm();
            this.arm = this.waterArms.getActiveArm();
            this.time = System.currentTimeMillis() + this.holdTime;
            this.playerHealth = this.player.getHealth();
            if (this.arm.equals(WaterArms.Arm.LEFT)) {
                if (this.waterArms.isLeftArmCooldown() || this.bPlayer.isOnCooldown("WaterArms_LEFT")) {
                    return;
                }
                if (this.usageCooldownEnabled) {
                    this.bPlayer.addCooldown("WaterArms_LEFT", this.usageCooldown);
                }
                this.waterArms.setLeftArmCooldown(true);
            }
            if (this.arm.equals(WaterArms.Arm.RIGHT)) {
                if (this.waterArms.isRightArmCooldown() || this.bPlayer.isOnCooldown("WaterArms_RIGHT")) {
                    return;
                }
                if (this.usageCooldownEnabled) {
                    this.bPlayer.addCooldown("WaterArms_RIGHT", this.usageCooldown);
                }
                this.waterArms.setRightArmCooldown(true);
            }
            if (!this.waterArms.isFullSource()) {
                this.whipLength = this.whipLengthWeak;
            }
            this.start();
        }
    }
    
    @Override
    public void progress() {
        if (!CoreAbility.hasAbility(this.player, WaterArms.class)) {
            this.remove();
            return;
        }
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!MultiAbilityManager.hasMultiAbilityBound(this.player, "WaterArms")) {
            this.remove();
            return;
        }
        if (this.activeLength < this.whipLength && !this.reverting) {
            this.activeLength += this.whipSpeed;
        }
        else {
            if (this.activeLength <= this.initLength) {
                this.remove();
                return;
            }
            if (!this.grabbed) {
                this.activeLength -= this.whipSpeed;
            }
        }
        if (this.activeLength >= this.whipLength && !this.grabbed) {
            this.reverting = true;
        }
        if (this.grabbed && (System.currentTimeMillis() > this.time || this.playerHealth > this.player.getHealth())) {
            this.grabbed = false;
            this.reverting = true;
        }
        this.useArm();
        if (this.end == null) {
            this.remove();
            return;
        }
        this.dragEntity(this.end);
    }
    
    private boolean canPlaceBlock(final Block block) {
        return (ElementalAbility.isTransparent(this.player, block) || (ElementalAbility.isWater(block) && TempBlockManager.isTempBlock(block))) && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation());
    }
    
    private void useArm() {
        if (this.waterArms.canDisplayActiveArm()) {
            Location l1;
            if (this.arm.equals(WaterArms.Arm.LEFT)) {
                l1 = this.waterArms.getLeftArmEnd().clone();
            }
            else {
                l1 = this.waterArms.getRightArmEnd().clone();
            }
            final Vector dir = this.player.getLocation().getDirection().clone();
            for (int i = 1; i <= this.activeLength; ++i) {
                final Location l2 = l1.clone().add(dir.normalize().multiply(i));
                if (!this.canPlaceBlock(l2.getBlock())) {
                    if (l2.getBlock().getType() != Material.BARRIER) {
                        this.catched = true;
                    }
                    this.reverting = true;
                    this.performAction(l2);
                    break;
                }
                final int b = (int)Math.ceil(8.0 / Math.pow(i, 0.3333333333333333));
                this.waterArms.addToArm(l2.getBlock(), this.arm);
                this.waterArms.addBlock(l2.getBlock(), Material.WATER, 0, 40);
                if (i == this.activeLength) {
                    this.end = l2.clone();
                    if (this.arm == WaterArms.Arm.LEFT) {
                        this.end = GeneralMethods.getRightSide(this.end, 1.0);
                    }
                    else {
                        this.end = GeneralMethods.getLeftSide(this.end, 1.0);
                    }
                    if (!this.canPlaceBlock(this.end.getBlock())) {
                        if (this.end.getBlock().getType() != Material.BARRIER) {
                            this.catched = true;
                        }
                        this.reverting = true;
                        this.performAction(this.end);
                        break;
                    }
                    this.waterArms.addToArm(this.end.getBlock(), this.arm);
                    this.waterArms.addBlock(this.end.getBlock(), Material.WATER, 0, 40);
                    this.performAction(this.end);
                }
                else {
                    this.performAction(l2);
                }
            }
        }
    }
    
    private void performAction(final Location location) {
        final Location endOfArm = this.waterArms.getActiveArmEnd().clone();
        switch (this.ability) {
            case PULL: {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(location, 2.0)) {
                    if (entity instanceof Player && Commands.invincible.contains(entity.getName())) {
                        continue;
                    }
                    final Vector vector = endOfArm.toVector().subtract(entity.getLocation().toVector());
                    entity.setVelocity(vector.multiply(this.pullMultiplier));
                }
                break;
            }
            case PUNCH: {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(location, 2.0)) {
                    if (entity instanceof Player && Commands.invincible.contains(entity.getName())) {
                        continue;
                    }
                    final Vector vector = entity.getLocation().toVector().subtract(endOfArm.toVector());
                    entity.setVelocity(vector.multiply(0.15));
                    if (!(entity instanceof LivingEntity) || entity.getEntityId() == this.player.getEntityId()) {
                        continue;
                    }
                    this.hasDamaged = true;
                    DamageHandler.damageEntity(entity, this.punchDamage, this);
                }
                break;
            }
            case CATCH: {
                this.catchPlayer(location);
                break;
            }
            case GRAB: {
                if (this.grabbedEntity == null) {
                    for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(location, 2.0)) {
                        if (entity instanceof final LivingEntity livingEntity) {
                            if (entity.getEntityId() != this.player.getEntityId() && !WaterArmsWhip.GRABBED_ENTITIES.containsKey(entity)) {
                                WaterArmsWhip.GRABBED_ENTITIES.put(livingEntity, this);
                                this.grabbedEntity = livingEntity;
                                this.grabbed = true;
                                this.reverting = true;
                                this.waterArms.setActiveArmCooldown(true);
                                break;
                            }
                            continue;
                        }
                    }
                    break;
                }
                break;
            }
        }
    }
    
    private void dragEntity(final Location location) {
        if (this.grabbedEntity != null && this.grabbed) {
            if (!this.waterArms.canDisplayActiveArm() || this.grabbedEntity.isDead()) {
                this.grabbed = false;
                WaterArmsWhip.GRABBED_ENTITIES.remove(this.grabbedEntity);
                return;
            }
            final LivingEntity grabbedEntity = this.grabbedEntity;
            if (grabbedEntity instanceof final Player targetPlayer) {
                final WaterArmsWhip waw = CoreAbility.getAbility(targetPlayer, WaterArmsWhip.class);
                if (waw != null && waw.getAbility() == Whip.GRAB) {
                    this.grabbed = false;
                    WaterArmsWhip.GRABBED_ENTITIES.remove(this.grabbedEntity);
                    return;
                }
            }
            final Location newLocation = this.grabbedEntity.getLocation();
            double distance = 0.0;
            if (location.getWorld().equals(newLocation.getWorld())) {
                distance = location.distance(newLocation);
            }
            final double dx = location.getX() - newLocation.getX();
            final double dy = location.getY() - newLocation.getY();
            final double dz = location.getZ() - newLocation.getZ();
            final Vector vector = new Vector(dx, dy, dz);
            if (distance > 0.5) {
                this.grabbedEntity.setVelocity(vector.normalize().multiply(0.65));
            }
            else {
                this.grabbedEntity.setVelocity(new Vector(0, 0, 0));
            }
            this.grabbedEntity.setFallDistance(0.0f);
            final LivingEntity grabbedEntity2 = this.grabbedEntity;
            if (grabbedEntity2 instanceof final Creature creature) {
                creature.setTarget((LivingEntity)null);
            }
        }
    }
    
    private void catchPlayer(final Location location) {
        if (this.reverting && this.catched && this.player != null && this.end != null && this.ability.equals(Whip.CATCH)) {
            if (GeneralMethods.isRegionProtectedFromBuild(this, location) && this.catchRespectRegions) {
                return;
            }
            final Vector vector = this.player.getLocation().toVector().subtract(location.toVector());
            this.player.setVelocity(vector.multiply(-0.25));
            this.player.setFallDistance(0.0f);
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (CoreAbility.hasAbility(this.player, WaterArms.class)) {
            if (this.arm.equals(WaterArms.Arm.LEFT)) {
                this.waterArms.setLeftArmCooldown(false);
            }
            else {
                this.waterArms.setRightArmCooldown(false);
            }
            if (this.hasDamaged) {
                this.waterArms.setMaxPunches(this.waterArms.getMaxPunches() - 1);
            }
            this.waterArms.setMaxUses(this.waterArms.getMaxUses() - 1);
        }
    }
    
    @Override
    public String getName() {
        return "WaterArmsWhip";
    }
    
    @Override
    public Location getLocation() {
        return this.end;
    }
    
    @Override
    public long getCooldown() {
        return this.usageCooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Generated
    public boolean isReverting() {
        return this.reverting;
    }
    
    @Generated
    public boolean isHasDamaged() {
        return this.hasDamaged;
    }
    
    @Generated
    public boolean isCatched() {
        return this.catched;
    }
    
    @Generated
    public boolean isGrabbed() {
        return this.grabbed;
    }
    
    @Generated
    public boolean isCatchRespectRegions() {
        return this.catchRespectRegions;
    }
    
    @Generated
    public boolean isUsageCooldownEnabled() {
        return this.usageCooldownEnabled;
    }
    
    @Generated
    public int getWhipLength() {
        return this.whipLength;
    }
    
    @Generated
    public int getWhipLengthWeak() {
        return this.whipLengthWeak;
    }
    
    @Generated
    public int getWhipLengthNight() {
        return this.whipLengthNight;
    }
    
    @Generated
    public int getWhipLengthFullMoon() {
        return this.whipLengthFullMoon;
    }
    
    @Generated
    public int getInitLength() {
        return this.initLength;
    }
    
    @Generated
    public int getPunchLength() {
        return this.punchLength;
    }
    
    @Generated
    public int getPunchLengthNight() {
        return this.punchLengthNight;
    }
    
    @Generated
    public int getPunchLengthFullMoon() {
        return this.punchLengthFullMoon;
    }
    
    @Generated
    public int getActiveLength() {
        return this.activeLength;
    }
    
    @Generated
    public int getWhipSpeed() {
        return this.whipSpeed;
    }
    
    @Generated
    public long getHoldTime() {
        return this.holdTime;
    }
    
    @Generated
    public long getUsageCooldown() {
        return this.usageCooldown;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public double getPullMultiplier() {
        return this.pullMultiplier;
    }
    
    @Generated
    public double getPunchDamage() {
        return this.punchDamage;
    }
    
    @Generated
    public double getPlayerHealth() {
        return this.playerHealth;
    }
    
    @Generated
    public WaterArms.Arm getArm() {
        return this.arm;
    }
    
    @Generated
    public Whip getAbility() {
        return this.ability;
    }
    
    @Generated
    public LivingEntity getGrabbedEntity() {
        return this.grabbedEntity;
    }
    
    @Generated
    public Location getEnd() {
        return this.end;
    }
    
    @Generated
    public WaterArms getWaterArms() {
        return this.waterArms;
    }
    
    @Generated
    public void setReverting(final boolean reverting) {
        this.reverting = reverting;
    }
    
    @Generated
    public void setHasDamaged(final boolean hasDamaged) {
        this.hasDamaged = hasDamaged;
    }
    
    @Generated
    public void setCatched(final boolean catched) {
        this.catched = catched;
    }
    
    @Generated
    public void setGrabbed(final boolean grabbed) {
        this.grabbed = grabbed;
    }
    
    @Generated
    public void setCatchRespectRegions(final boolean catchRespectRegions) {
        this.catchRespectRegions = catchRespectRegions;
    }
    
    @Generated
    public void setUsageCooldownEnabled(final boolean usageCooldownEnabled) {
        this.usageCooldownEnabled = usageCooldownEnabled;
    }
    
    @Generated
    public void setWhipLength(final int whipLength) {
        this.whipLength = whipLength;
    }
    
    @Generated
    public void setWhipLengthWeak(final int whipLengthWeak) {
        this.whipLengthWeak = whipLengthWeak;
    }
    
    @Generated
    public void setWhipLengthNight(final int whipLengthNight) {
        this.whipLengthNight = whipLengthNight;
    }
    
    @Generated
    public void setWhipLengthFullMoon(final int whipLengthFullMoon) {
        this.whipLengthFullMoon = whipLengthFullMoon;
    }
    
    @Generated
    public void setInitLength(final int initLength) {
        this.initLength = initLength;
    }
    
    @Generated
    public void setPunchLength(final int punchLength) {
        this.punchLength = punchLength;
    }
    
    @Generated
    public void setPunchLengthNight(final int punchLengthNight) {
        this.punchLengthNight = punchLengthNight;
    }
    
    @Generated
    public void setPunchLengthFullMoon(final int punchLengthFullMoon) {
        this.punchLengthFullMoon = punchLengthFullMoon;
    }
    
    @Generated
    public void setActiveLength(final int activeLength) {
        this.activeLength = activeLength;
    }
    
    @Generated
    public void setWhipSpeed(final int whipSpeed) {
        this.whipSpeed = whipSpeed;
    }
    
    @Generated
    public void setHoldTime(final long holdTime) {
        this.holdTime = holdTime;
    }
    
    @Generated
    public void setUsageCooldown(final long usageCooldown) {
        this.usageCooldown = usageCooldown;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setPullMultiplier(final double pullMultiplier) {
        this.pullMultiplier = pullMultiplier;
    }
    
    @Generated
    public void setPunchDamage(final double punchDamage) {
        this.punchDamage = punchDamage;
    }
    
    @Generated
    public void setPlayerHealth(final double playerHealth) {
        this.playerHealth = playerHealth;
    }
    
    @Generated
    public void setArm(final WaterArms.Arm arm) {
        this.arm = arm;
    }
    
    @Generated
    public void setAbility(final Whip ability) {
        this.ability = ability;
    }
    
    @Generated
    public void setGrabbedEntity(final LivingEntity grabbedEntity) {
        this.grabbedEntity = grabbedEntity;
    }
    
    @Generated
    public void setEnd(final Location end) {
        this.end = end;
    }
    
    @Generated
    public void setWaterArms(final WaterArms waterArms) {
        this.waterArms = waterArms;
    }
    
    static {
        GRABBED_ENTITIES = new HashMap<LivingEntity, WaterArmsWhip>();
    }
    
    public enum Whip
    {
        PULL, 
        PUNCH, 
        CATCH, 
        GRAB;
    }
}
