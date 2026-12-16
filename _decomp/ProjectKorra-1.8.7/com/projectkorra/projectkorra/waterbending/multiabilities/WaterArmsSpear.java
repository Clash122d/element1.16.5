// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.multiabilities;

import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import org.bukkit.World;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.List;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterArmsSpear extends WaterAbility
{
    private static final Map<Block, Long> ICE_BLOCKS;
    private final List<Location> spearLocations;
    private boolean hitEntity;
    private boolean canFreeze;
    private boolean usageCooldownEnabled;
    private boolean spearDamageEnabled;
    private int spearLength;
    private int spearRange;
    private int spearRangeNight;
    private int spearRangeFullMoon;
    private int spearSphere;
    private int spearSphereNight;
    private int spearSphereFullMoon;
    private int distanceTravelled;
    private long spearDuration;
    private long spearDurationNight;
    private long spearDurationFullMoon;
    private long usageCooldown;
    private double spearDamage;
    private WaterArms.Arm arm;
    private Location location;
    private Location initLocation;
    private WaterArms waterArms;
    
    public WaterArmsSpear(final Player player, final boolean freeze) {
        super(player);
        this.canFreeze = freeze;
        this.usageCooldownEnabled = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Enabled");
        this.spearDamageEnabled = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterArms.Spear.DamageEnabled");
        this.spearLength = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Spear.Length");
        this.spearRange = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Spear.Range");
        this.spearRangeNight = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Spear.NightAugments.Range.Normal");
        this.spearRangeFullMoon = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Spear.NightAugments.Range.FullMoon");
        this.spearSphere = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Spear.Sphere");
        this.spearSphereNight = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Spear.NightAugments.Sphere.Normal");
        this.spearSphereFullMoon = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Spear.NightAugments.Sphere.FullMoon");
        this.spearDuration = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Spear.Duration");
        this.spearDurationNight = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Spear.NightAugments.Duration.Normal");
        this.spearDurationFullMoon = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Spear.NightAugments.Duration.FullMoon");
        this.usageCooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Arms.Cooldowns.UsageCooldown.Spear");
        this.spearDamage = CoreAbility.getConfig().getDouble("Abilities.Water.WaterArms.Spear.Damage");
        this.spearLocations = new ArrayList<Location>();
        this.getNightAugments();
        this.createInstance();
    }
    
    public static boolean canThaw(final Block block) {
        return getIceBlocks().containsKey(block) && block.getType() == Material.ICE;
    }
    
    public static void thaw(final Block block) {
        if (canThaw(block)) {
            getIceBlocks().remove(block);
            if (TempBlockManager.isTempBlock(block)) {
                TempBlockManager.getTempBlock(block).revertBlock();
            }
            else {
                block.setType(Material.AIR);
            }
        }
    }
    
    public static Map<Block, Long> getIceBlocks() {
        return WaterArmsSpear.ICE_BLOCKS;
    }
    
    private void getNightAugments() {
        final World world = this.player.getWorld();
        if (ElementalAbility.isNight(world)) {
            if (GeneralMethods.hasRPG()) {
                if (ElementalAbility.isLunarEclipse(world)) {
                    this.spearRange = this.spearRangeFullMoon;
                    this.spearSphere = this.spearSphereFullMoon;
                    this.spearDuration = this.spearDurationFullMoon;
                }
                else if (ElementalAbility.isFullMoon(world)) {
                    this.spearRange = this.spearRangeFullMoon;
                    this.spearSphere = this.spearSphereFullMoon;
                    this.spearDuration = this.spearDurationFullMoon;
                }
                else {
                    this.spearRange = this.spearRangeNight;
                    this.spearSphere = this.spearSphereNight;
                    this.spearDuration = this.spearDurationNight;
                }
            }
            else if (ElementalAbility.isFullMoon(world)) {
                this.spearRange = this.spearRangeFullMoon;
                this.spearSphere = this.spearSphereFullMoon;
                this.spearDuration = this.spearDurationFullMoon;
            }
            else {
                this.spearRange = this.spearRangeNight;
                this.spearSphere = this.spearSphereNight;
                this.spearDuration = this.spearDurationNight;
            }
        }
    }
    
    private void createInstance() {
        this.waterArms = CoreAbility.getAbility(this.player, WaterArms.class);
        if (this.waterArms != null) {
            this.waterArms.switchPreferredArm();
            this.arm = this.waterArms.getActiveArm();
            if (this.arm.equals(WaterArms.Arm.LEFT)) {
                if (this.waterArms.isLeftArmCooldown() || this.bPlayer.isOnCooldown("WaterArms_LEFT") || !this.waterArms.displayLeftArm()) {
                    return;
                }
                if (this.usageCooldownEnabled) {
                    this.bPlayer.addCooldown("WaterArms_LEFT", this.usageCooldown);
                }
                this.waterArms.setLeftArmConsumed(true);
                this.waterArms.setLeftArmCooldown(true);
            }
            if (this.arm.equals(WaterArms.Arm.RIGHT)) {
                if (this.waterArms.isRightArmCooldown() || this.bPlayer.isOnCooldown("WaterArms_RIGHT") || !this.waterArms.displayRightArm()) {
                    return;
                }
                if (this.usageCooldownEnabled) {
                    this.bPlayer.addCooldown("WaterArms_RIGHT", this.usageCooldown);
                }
                this.waterArms.setRightArmConsumed(true);
                this.waterArms.setRightArmCooldown(true);
            }
            final Vector dir = this.player.getLocation().getDirection();
            this.location = this.waterArms.getActiveArmEnd().add(dir.normalize().multiply(1));
            this.initLocation = this.location.clone();
            this.start();
        }
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.distanceTravelled > this.spearRange) {
            this.remove();
            return;
        }
        if (!this.hitEntity) {
            this.progressSpear();
        }
        else {
            this.createIceBall();
            this.remove();
        }
        if (!this.canPlaceBlock(this.location.getBlock())) {
            if (this.canFreeze) {
                this.createSpear();
            }
            this.remove();
        }
    }
    
    private void progressSpear() {
        for (int i = 0; i < 2; ++i) {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.0)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                    this.hitEntity = true;
                    this.location = entity.getLocation();
                    if (this.spearDamageEnabled) {
                        DamageHandler.damageEntity(entity, this.spearDamage, this);
                    }
                    return;
                }
            }
            if (!this.canPlaceBlock(this.location.getBlock())) {
                return;
            }
            GeneralMethods.createStaticLiquidBlock(this.location.getBlock(), Material.WATER, 0, 0);
            getIceBlocks().put(this.location.getBlock(), System.currentTimeMillis() + 600L);
            final Vector direction = GeneralMethods.getDirection(this.initLocation, GeneralMethods.getTargetedLocation(this.player, this.spearRange, ElementalAbility.getTransparentMaterials())).normalize();
            this.location = this.location.add(direction.clone().multiply(1));
            this.spearLocations.add(this.location.clone());
            ++this.distanceTravelled;
        }
    }
    
    private void createSpear() {
        for (int i = this.spearLocations.size() - this.spearLength; i < this.spearLocations.size(); ++i) {
            if (i >= 0) {
                final Block block = this.spearLocations.get(i).getBlock();
                if (this.canPlaceBlock(block)) {
                    WaterAbility.playIcebendingSound(block.getLocation());
                    getIceBlocks().remove(block);
                    final TempBlock tempBlock = TempBlockManager.createTempBlock(block, Material.AIR);
                    tempBlock.setType(Material.ICE);
                    getIceBlocks().put(block, System.currentTimeMillis() + this.spearDuration + (long)(Math.random() * 500.0));
                }
            }
        }
    }
    
    private void createIceBall() {
        if (this.spearSphere <= 0) {
            if (this.canFreeze) {
                this.createSpear();
            }
            return;
        }
        for (final Block block : GeneralMethods.getBlocksAroundPoint(this.location, this.spearSphere)) {
            if (ElementalAbility.isTransparent(this.player, block) && block.getType() != Material.ICE && !WaterArms.isUnbreakable(block)) {
                WaterAbility.playIcebendingSound(block.getLocation());
                TempBlockManager.createTempBlock(block, Material.ICE);
                getIceBlocks().put(block, System.currentTimeMillis() + this.spearDuration + (long)(Math.random() * 500.0));
            }
        }
    }
    
    private boolean canPlaceBlock(final Block block) {
        return (ElementalAbility.isTransparent(this.player, block) || ((ElementalAbility.isWater(block) || this.isIcebendable(block)) && TempBlockManager.isTempBlock(block) && !getIceBlocks().containsKey(block))) && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation()) && (!WaterArms.isUnbreakable(block) || ElementalAbility.isWater(block));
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
            this.waterArms.setMaxUses(this.waterArms.getMaxUses() - 1);
        }
    }
    
    @Override
    public String getName() {
        return "WaterArmsSpear";
    }
    
    @Override
    public Location getLocation() {
        if (this.location != null) {
            return this.location;
        }
        return this.initLocation;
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
    public List<Location> getSpearLocations() {
        return this.spearLocations;
    }
    
    @Generated
    public boolean isHitEntity() {
        return this.hitEntity;
    }
    
    @Generated
    public boolean isCanFreeze() {
        return this.canFreeze;
    }
    
    @Generated
    public boolean isUsageCooldownEnabled() {
        return this.usageCooldownEnabled;
    }
    
    @Generated
    public boolean isSpearDamageEnabled() {
        return this.spearDamageEnabled;
    }
    
    @Generated
    public int getSpearLength() {
        return this.spearLength;
    }
    
    @Generated
    public int getSpearRange() {
        return this.spearRange;
    }
    
    @Generated
    public int getSpearRangeNight() {
        return this.spearRangeNight;
    }
    
    @Generated
    public int getSpearRangeFullMoon() {
        return this.spearRangeFullMoon;
    }
    
    @Generated
    public int getSpearSphere() {
        return this.spearSphere;
    }
    
    @Generated
    public int getSpearSphereNight() {
        return this.spearSphereNight;
    }
    
    @Generated
    public int getSpearSphereFullMoon() {
        return this.spearSphereFullMoon;
    }
    
    @Generated
    public int getDistanceTravelled() {
        return this.distanceTravelled;
    }
    
    @Generated
    public long getSpearDuration() {
        return this.spearDuration;
    }
    
    @Generated
    public long getSpearDurationNight() {
        return this.spearDurationNight;
    }
    
    @Generated
    public long getSpearDurationFullMoon() {
        return this.spearDurationFullMoon;
    }
    
    @Generated
    public long getUsageCooldown() {
        return this.usageCooldown;
    }
    
    @Generated
    public double getSpearDamage() {
        return this.spearDamage;
    }
    
    @Generated
    public WaterArms.Arm getArm() {
        return this.arm;
    }
    
    @Generated
    public Location getInitLocation() {
        return this.initLocation;
    }
    
    @Generated
    public WaterArms getWaterArms() {
        return this.waterArms;
    }
    
    @Generated
    public void setHitEntity(final boolean hitEntity) {
        this.hitEntity = hitEntity;
    }
    
    @Generated
    public void setCanFreeze(final boolean canFreeze) {
        this.canFreeze = canFreeze;
    }
    
    @Generated
    public void setUsageCooldownEnabled(final boolean usageCooldownEnabled) {
        this.usageCooldownEnabled = usageCooldownEnabled;
    }
    
    @Generated
    public void setSpearDamageEnabled(final boolean spearDamageEnabled) {
        this.spearDamageEnabled = spearDamageEnabled;
    }
    
    @Generated
    public void setSpearLength(final int spearLength) {
        this.spearLength = spearLength;
    }
    
    @Generated
    public void setSpearRange(final int spearRange) {
        this.spearRange = spearRange;
    }
    
    @Generated
    public void setSpearRangeNight(final int spearRangeNight) {
        this.spearRangeNight = spearRangeNight;
    }
    
    @Generated
    public void setSpearRangeFullMoon(final int spearRangeFullMoon) {
        this.spearRangeFullMoon = spearRangeFullMoon;
    }
    
    @Generated
    public void setSpearSphere(final int spearSphere) {
        this.spearSphere = spearSphere;
    }
    
    @Generated
    public void setSpearSphereNight(final int spearSphereNight) {
        this.spearSphereNight = spearSphereNight;
    }
    
    @Generated
    public void setSpearSphereFullMoon(final int spearSphereFullMoon) {
        this.spearSphereFullMoon = spearSphereFullMoon;
    }
    
    @Generated
    public void setDistanceTravelled(final int distanceTravelled) {
        this.distanceTravelled = distanceTravelled;
    }
    
    @Generated
    public void setSpearDuration(final long spearDuration) {
        this.spearDuration = spearDuration;
    }
    
    @Generated
    public void setSpearDurationNight(final long spearDurationNight) {
        this.spearDurationNight = spearDurationNight;
    }
    
    @Generated
    public void setSpearDurationFullMoon(final long spearDurationFullMoon) {
        this.spearDurationFullMoon = spearDurationFullMoon;
    }
    
    @Generated
    public void setUsageCooldown(final long usageCooldown) {
        this.usageCooldown = usageCooldown;
    }
    
    @Generated
    public void setSpearDamage(final double spearDamage) {
        this.spearDamage = spearDamage;
    }
    
    @Generated
    public void setArm(final WaterArms.Arm arm) {
        this.arm = arm;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public void setInitLocation(final Location initLocation) {
        this.initLocation = initLocation;
    }
    
    @Generated
    public void setWaterArms(final WaterArms waterArms) {
        this.waterArms = waterArms;
    }
    
    static {
        ICE_BLOCKS = new ConcurrentHashMap<Block, Long>();
    }
}
