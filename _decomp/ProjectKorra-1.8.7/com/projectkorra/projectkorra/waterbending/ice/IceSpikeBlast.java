// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.ice;

import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.TempPotionEffect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.material.MaterialData;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Material;
import org.bukkit.util.Vector;
import java.util.Iterator;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.IceAbility;

public class IceSpikeBlast extends IceAbility
{
    private boolean prepared;
    private boolean settingUp;
    private boolean progressing;
    private byte data;
    private int slowPower;
    private int slowDuration;
    private long time;
    private long interval;
    private long cooldown;
    private long slowCooldown;
    private double range;
    private double damage;
    private double collisionRadius;
    private double deflectRange;
    private Block sourceBlock;
    private Location location;
    private Location firstDestination;
    private Location destination;
    private TempBlock source;
    
    public IceSpikeBlast(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown("IceSpikeBlast")) {
            return;
        }
        this.data = 0;
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water.IceSpike.Blast.Interval");
        this.slowCooldown = CoreAbility.getConfig().getLong("Abilities.Water.IceSpike.Blast.SlowCooldown");
        this.collisionRadius = CoreAbility.getConfig().getDouble("Abilities.Water.IceSpike.Blast.CollisionRadius");
        this.deflectRange = CoreAbility.getConfig().getDouble("Abilities.Water.IceSpike.Blast.DeflectRange");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water.IceSpike.Blast.Range");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Water.IceSpike.Blast.Damage");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.IceSpike.Blast.Cooldown");
        this.slowPower = CoreAbility.getConfig().getInt("Abilities.Water.IceSpike.Blast.SlowPower");
        this.slowDuration = CoreAbility.getConfig().getInt("Abilities.Water.IceSpike.Blast.SlowDuration");
        if (!this.bPlayer.canBend(this) || !this.bPlayer.canIcebend()) {
            return;
        }
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.slowCooldown = 0L;
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.IceSpike.Blast.Range");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.IceSpike.Blast.Damage");
            this.slowPower = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water.IceSpike.Blast.SlowPower");
            this.slowDuration = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water.IceSpike.Blast.SlowDuration");
        }
        block(player);
        this.range = this.getNightFactor(this.range);
        this.damage = this.getNightFactor(this.damage);
        this.slowPower = (int)this.getNightFactor(this.slowPower);
        this.sourceBlock = WaterAbility.getWaterSourceBlock(player, this.range, this.bPlayer.canPlantbend());
        if (this.sourceBlock == null) {
            this.sourceBlock = WaterAbility.getIceSourceBlock(player, this.range);
        }
        if (this.sourceBlock == null) {
            new IceSpikePillarField(player);
        }
        else {
            if (GeneralMethods.isRegionProtectedFromBuild(this, this.sourceBlock.getLocation())) {
                return;
            }
            this.prepare(this.sourceBlock);
        }
    }
    
    public static void activate(final Player player) {
        redirect(player);
        boolean activate = false;
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (bPlayer.isOnCooldown("IceSpikeBlast")) {
            return;
        }
        for (final IceSpikeBlast ice : CoreAbility.getAbilities(player, IceSpikeBlast.class)) {
            if (ice.prepared) {
                ice.throwIce();
                bPlayer.addCooldown("IceSpikeBlast", ice.getCooldown());
                activate = true;
            }
        }
        if (!activate && !CoreAbility.getPlayers(IceSpikeBlast.class).contains(player)) {
            final IceSpikePillar spike = new IceSpikePillar(player);
            if (!spike.isStarted()) {
                waterBottle(player);
            }
        }
    }
    
    private static void block(final Player player) {
        for (final IceSpikeBlast iceSpike : CoreAbility.getAbilities(IceSpikeBlast.class)) {
            if (iceSpike.player.equals(player)) {
                continue;
            }
            if (!iceSpike.location.getWorld().equals(player.getWorld())) {
                continue;
            }
            if (!iceSpike.progressing) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(iceSpike, iceSpike.location)) {
                continue;
            }
            final Location location = player.getEyeLocation();
            final Vector vector = location.getDirection();
            final Location mloc = iceSpike.location;
            if (mloc.distanceSquared(location) > iceSpike.range * iceSpike.range || GeneralMethods.getDistanceFromLine(vector, location, iceSpike.location) >= iceSpike.deflectRange || mloc.distanceSquared(location.clone().add(vector)) >= mloc.distanceSquared(location.clone().add(vector.clone().multiply(-1)))) {
                continue;
            }
            iceSpike.remove();
        }
    }
    
    private static void redirect(final Player player) {
        for (final IceSpikeBlast iceSpike : CoreAbility.getAbilities(IceSpikeBlast.class)) {
            if (!iceSpike.progressing) {
                continue;
            }
            if (!iceSpike.location.getWorld().equals(player.getWorld())) {
                continue;
            }
            if (iceSpike.player.equals(player)) {
                final Entity target = GeneralMethods.getTargetedEntity(player, iceSpike.range);
                Location location;
                if (target == null) {
                    location = GeneralMethods.getTargetedLocation(player, iceSpike.range, new Material[0]);
                }
                else {
                    location = ((LivingEntity)target).getEyeLocation();
                }
                location = GeneralMethods.getPointOnLine(iceSpike.location, location, iceSpike.range * 2.0);
                iceSpike.redirect(location, player);
            }
            Location location = player.getEyeLocation();
            final Vector vector = location.getDirection();
            final Location mloc = iceSpike.location;
            if (GeneralMethods.isRegionProtectedFromBuild(iceSpike, mloc)) {
                continue;
            }
            if (mloc.distanceSquared(location) > iceSpike.range * iceSpike.range || GeneralMethods.getDistanceFromLine(vector, location, iceSpike.location) >= iceSpike.deflectRange || mloc.distanceSquared(location.clone().add(vector)) >= mloc.distanceSquared(location.clone().add(vector.clone().multiply(-1)))) {
                continue;
            }
            final Entity target2 = GeneralMethods.getTargetedEntity(player, iceSpike.range);
            Location loc;
            if (target2 == null) {
                loc = GeneralMethods.getTargetedLocation(player, iceSpike.range, new Material[0]);
            }
            else {
                loc = ((LivingEntity)target2).getEyeLocation();
            }
            loc = GeneralMethods.getPointOnLine(iceSpike.location, loc, iceSpike.range * 2.0);
            iceSpike.redirect(loc, player);
        }
    }
    
    private static void waterBottle(final Player player) {
        final long range = CoreAbility.getConfig().getLong("Abilities.Water.IceSpike.Projectile.Range");
        if (WaterReturn.hasWaterBottle(player)) {
            final Location eyeLoc = player.getEyeLocation();
            final Block block = eyeLoc.add(eyeLoc.getDirection().normalize()).getBlock();
            if (ElementalAbility.isTransparent(player, block) && ElementalAbility.isTransparent(player, eyeLoc.getBlock())) {
                final LivingEntity target = (LivingEntity)GeneralMethods.getTargetedEntity(player, (double)range);
                Location destination;
                if (target == null) {
                    destination = GeneralMethods.getTargetedLocation(player, (double)range, ElementalAbility.getTransparentMaterials());
                }
                else {
                    destination = GeneralMethods.getPointOnLine(player.getEyeLocation(), target.getEyeLocation(), (double)range);
                }
                if (destination.distanceSquared(block.getLocation()) < 1.0) {
                    return;
                }
                final MaterialData data = block.getState().getData();
                block.setType(Material.WATER);
                final IceSpikeBlast iceSpike = new IceSpikeBlast(player);
                iceSpike.throwIce();
                iceSpike.sourceBlock = null;
                if (iceSpike.progressing) {
                    WaterReturn.emptyWaterBottle(player);
                }
                block.setType(data.getItemType());
            }
        }
    }
    
    private void affect(final LivingEntity entity) {
        if (entity instanceof final Player player) {
            final BendingPlayer targetBPlayer = BendingPlayer.getBendingPlayer(player);
            if (targetBPlayer == null) {
                return;
            }
            if (targetBPlayer.canBeSlowed()) {
                final PotionEffect effect = new PotionEffect(PotionEffectType.SLOW, this.slowDuration, this.slowPower);
                new TempPotionEffect(entity, effect);
                targetBPlayer.slow(this.slowCooldown);
                DamageHandler.damageEntity((Entity)entity, this.damage, this);
            }
        }
        else {
            final PotionEffect effect2 = new PotionEffect(PotionEffectType.SLOW, this.slowDuration, this.slowPower);
            new TempPotionEffect(entity, effect2);
            DamageHandler.damageEntity((Entity)entity, this.damage, this);
        }
        AirAbility.breakBreathbendingHold((Entity)entity);
    }
    
    private void prepare(final Block block) {
        for (final IceSpikeBlast iceSpike : CoreAbility.getAbilities(this.player, IceSpikeBlast.class)) {
            if (iceSpike.prepared) {
                iceSpike.remove();
            }
        }
        this.sourceBlock = block;
        this.location = this.sourceBlock.getLocation();
        this.prepared = true;
        this.start();
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.player.getEyeLocation().distanceSquared(this.location) >= this.range * this.range) {
            if (this.progressing) {
                this.remove();
                this.returnWater();
            }
            else {
                this.remove();
            }
            return;
        }
        if (!this.bPlayer.getBoundAbilityName().equals(this.getName()) && this.prepared) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() < this.time + this.interval) {
            return;
        }
        this.time = System.currentTimeMillis();
        if (this.progressing) {
            if (this.location.getBlockY() == this.firstDestination.getBlockY()) {
                this.settingUp = false;
            }
            if (this.location.distanceSquared(this.destination) <= 4.0) {
                this.remove();
                this.returnWater();
                return;
            }
            Vector direction;
            if (this.settingUp) {
                direction = GeneralMethods.getDirection(this.location, this.firstDestination).normalize();
            }
            else {
                direction = GeneralMethods.getDirection(this.location, this.destination).normalize();
            }
            this.location.add(direction);
            final Block block = this.location.getBlock();
            if (block.equals(this.sourceBlock)) {
                return;
            }
            this.source = null;
            if (ElementalAbility.isTransparent(this.player, block) && !block.isLiquid()) {
                GeneralMethods.breakBlock(block);
            }
            else if (!ElementalAbility.isWater(block)) {
                this.remove();
                this.returnWater();
                return;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
                this.remove();
                this.returnWater();
                return;
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.collisionRadius)) {
                if (entity.getEntityId() != this.player.getEntityId() && entity instanceof LivingEntity) {
                    this.affect((LivingEntity)entity);
                    this.progressing = false;
                    this.returnWater();
                }
            }
            if (new Random().nextInt(4) == 0) {
                WaterAbility.playIcebendingSound(this.location);
            }
            if (!this.progressing) {
                this.remove();
                return;
            }
            this.sourceBlock = block;
            (this.source = TempBlockManager.createTempBlock(this.sourceBlock, Material.ICE)).setRevertTime(140L);
        }
        else if (this.prepared && this.sourceBlock != null) {
            WaterAbility.playFocusWaterEffect(this.sourceBlock);
        }
    }
    
    private void redirect(final Location destination, final Player player) {
        this.destination = destination;
        this.setPlayer(player);
    }
    
    @Override
    public void remove() {
        super.remove();
        if (this.progressing) {
            if (this.source != null) {
                this.source.revertBlock();
            }
            this.progressing = false;
        }
    }
    
    private void returnWater() {
        new WaterReturn(this.player, this.location.getBlock());
    }
    
    private void throwIce() {
        if (!this.prepared) {
            return;
        }
        final LivingEntity target = (LivingEntity)GeneralMethods.getTargetedEntity(this.player, this.range);
        if (target == null) {
            this.destination = GeneralMethods.getTargetedLocation(this.player, this.range, ElementalAbility.getTransparentMaterials());
        }
        else {
            this.destination = target.getEyeLocation();
        }
        if (this.sourceBlock == null) {
            return;
        }
        this.location = this.sourceBlock.getLocation();
        if (this.destination.distanceSquared(this.location) < 1.0) {
            return;
        }
        this.firstDestination = this.location.clone();
        if (this.destination.getY() - this.location.getY() > 2.0) {
            this.firstDestination.setY(this.destination.getY() - 1.0);
        }
        else {
            this.firstDestination.add(0.0, 2.0, 0.0);
        }
        this.destination = GeneralMethods.getPointOnLine(this.firstDestination, this.destination, this.range);
        this.progressing = true;
        this.settingUp = true;
        this.prepared = false;
        if (ElementalAbility.isPlant(this.sourceBlock) || WaterAbility.isSnow(this.sourceBlock)) {
            new PlantRegrowth(this.player, this.sourceBlock);
            this.sourceBlock.setType(Material.AIR);
        }
    }
    
    @Override
    public String getName() {
        return "IceSpike";
    }
    
    @Override
    public Location getLocation() {
        if (this.location != null) {
            return this.location;
        }
        if (this.sourceBlock != null) {
            return this.sourceBlock.getLocation();
        }
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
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
    public boolean isCollidable() {
        return this.progressing;
    }
    
    @Override
    public double getCollisionRadius() {
        return this.collisionRadius;
    }
    
    public void setCollisionRadius(final double collisionRadius) {
        this.collisionRadius = collisionRadius;
    }
    
    public boolean isPrepared() {
        return this.prepared;
    }
    
    public void setPrepared(final boolean prepared) {
        this.prepared = prepared;
    }
    
    public boolean isSettingUp() {
        return this.settingUp;
    }
    
    public void setSettingUp(final boolean settingUp) {
        this.settingUp = settingUp;
    }
    
    public boolean isProgressing() {
        return this.progressing;
    }
    
    public void setProgressing(final boolean progressing) {
        this.progressing = progressing;
    }
    
    public byte getData() {
        return this.data;
    }
    
    public void setData(final byte data) {
        this.data = data;
    }
    
    public int getSlowPower() {
        return this.slowPower;
    }
    
    public void setSlowPower(final int slowPower) {
        this.slowPower = slowPower;
    }
    
    public int getSlowDuration() {
        return this.slowDuration;
    }
    
    public void setSlowDuration(final int slowDuration) {
        this.slowDuration = slowDuration;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public long getInterval() {
        return this.interval;
    }
    
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    public long getSlowCooldown() {
        return this.slowCooldown;
    }
    
    public void setSlowCooldown(final long slowCooldown) {
        this.slowCooldown = slowCooldown;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public double getDeflectRange() {
        return this.deflectRange;
    }
    
    public void setDeflectRange(final double deflectRange) {
        this.deflectRange = deflectRange;
    }
    
    public Block getSourceBlock() {
        return this.sourceBlock;
    }
    
    public void setSourceBlock(final Block sourceBlock) {
        this.sourceBlock = sourceBlock;
    }
    
    public Location getFirstDestination() {
        return this.firstDestination;
    }
    
    public void setFirstDestination(final Location firstDestination) {
        this.firstDestination = firstDestination;
    }
    
    public Location getDestination() {
        return this.destination;
    }
    
    public void setDestination(final Location destination) {
        this.destination = destination;
    }
    
    public TempBlock getSource() {
        return this.source;
    }
    
    public void setSource(final TempBlock source) {
        this.source = source;
    }
}
