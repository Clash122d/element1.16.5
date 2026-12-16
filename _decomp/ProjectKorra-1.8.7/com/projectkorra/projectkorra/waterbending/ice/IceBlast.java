// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.ice;

import org.bukkit.Sound;
import java.util.Random;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.AirAbility;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.TempPotionEffect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.util.Vector;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.TempBlock;
import com.projectkorra.projectkorra.ability.IceAbility;

public class IceBlast extends IceAbility
{
    public TempBlock source;
    private boolean prepared;
    private boolean settingUp;
    private boolean progressing;
    private byte data;
    private long time;
    private long cooldown;
    private long interval;
    private double range;
    private double damage;
    private double collisionRadius;
    private double deflectRange;
    private Block sourceBlock;
    private Location location;
    private Location firstDestination;
    private Location destination;
    
    public IceBlast(final Player player) {
        super(player);
        this.data = 0;
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water.IceBlast.Interval");
        this.collisionRadius = CoreAbility.getConfig().getDouble("Abilities.Water.IceBlast.CollisionRadius");
        this.deflectRange = CoreAbility.getConfig().getDouble("Abilities.Water.IceBlast.DeflectRange");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water.IceBlast.Range");
        this.damage = CoreAbility.getConfig().getInt("Abilities.Water.IceBlast.Damage");
        this.cooldown = CoreAbility.getConfig().getInt("Abilities.Water.IceBlast.Cooldown");
        this.damage = WaterAbility.getNightFactor(this.damage, player.getWorld());
        if (!this.bPlayer.canBend(this) || !this.bPlayer.canIcebend()) {
            return;
        }
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.IceBlast.Range");
            this.damage = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water.IceBlast.Damage");
        }
        block(player);
        this.range = WaterAbility.getNightFactor(this.range, player.getWorld());
        final Block sourceBlock = BlockSource.getWaterSourceBlock(player, this.range, ClickType.SHIFT_DOWN, false, true, false, false, false);
        final IceBlast oldAbil = CoreAbility.getAbility(player, IceBlast.class);
        if (oldAbil != null) {
            oldAbil.setSourceBlock((sourceBlock == null) ? oldAbil.getSourceBlock() : sourceBlock);
            return;
        }
        if (sourceBlock == null) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, sourceBlock.getLocation())) {
            return;
        }
        this.prepare(sourceBlock);
    }
    
    private static void block(final Player player) {
        for (final IceBlast iceBlast : CoreAbility.getAbilities(IceBlast.class)) {
            if (!iceBlast.location.getWorld().equals(player.getWorld())) {
                continue;
            }
            if (!iceBlast.progressing) {
                continue;
            }
            if (iceBlast.getPlayer().equals(player)) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(iceBlast, iceBlast.location)) {
                continue;
            }
            final Location location = player.getEyeLocation();
            final Vector vector = location.getDirection();
            final Location mloc = iceBlast.location;
            if (mloc.distanceSquared(location) > iceBlast.range * iceBlast.range || GeneralMethods.getDistanceFromLine(vector, location, iceBlast.location) >= iceBlast.deflectRange || mloc.distanceSquared(location.clone().add(vector)) >= mloc.distanceSquared(location.clone().add(vector.clone().multiply(-1)))) {
                continue;
            }
            iceBlast.remove();
        }
    }
    
    public static void activate(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer != null && bPlayer.isOnCooldown("IceBlast")) {
            return;
        }
        for (final IceBlast ice : CoreAbility.getAbilities(IceBlast.class)) {
            if (ice.prepared) {
                ice.throwIce();
            }
        }
    }
    
    private void prepare(final Block block) {
        for (final IceBlast iceBlast : CoreAbility.getAbilities(this.player, IceBlast.class)) {
            if (iceBlast.prepared) {
                iceBlast.remove();
            }
        }
        this.sourceBlock = block;
        this.location = this.sourceBlock.getLocation();
        this.prepared = true;
        if (CoreAbility.getAbilities(this.player, IceBlast.class).isEmpty()) {
            this.start();
        }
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
        if (this.player.isOnline() && this.bPlayer != null) {
            this.bPlayer.addCooldown(this);
        }
    }
    
    private void returnWater() {
        new WaterReturn(this.player, this.sourceBlock);
    }
    
    private void affect(final LivingEntity entity) {
        if (entity instanceof Player) {
            if (this.bPlayer.canBeSlowed()) {
                final PotionEffect effect = new PotionEffect(PotionEffectType.SLOW, 70, 2);
                new TempPotionEffect(entity, effect);
                this.bPlayer.slow(10L);
                DamageHandler.damageEntity((Entity)entity, this.damage, this);
            }
        }
        else {
            final PotionEffect effect = new PotionEffect(PotionEffectType.SLOW, 70, 2);
            new TempPotionEffect(entity, effect);
            DamageHandler.damageEntity((Entity)entity, this.damage, this);
        }
        AirAbility.breakBreathbendingHold((Entity)entity);
        for (int x = 0; x < 30; ++x) {
            ParticleEffect.ITEM_CRACK.display(new ParticleEffect.ItemData(Material.ICE), new Vector((Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5), 0.3f, this.location, 255.0);
        }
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
        if (TempBlockManager.isTempBlock(this.sourceBlock)) {
            TempBlockManager.getTempBlock(this.sourceBlock).setType(Material.PACKED_ICE);
            this.source = TempBlockManager.getTempBlock(this.sourceBlock);
        }
        else {
            TempBlockManager.createTempBlock(this.sourceBlock, Material.AIR);
            this.source = TempBlockManager.createTempBlock(this.sourceBlock, Material.PACKED_ICE);
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBinds(this)) {
            this.remove();
            return;
        }
        if (this.player.getEyeLocation().distanceSquared(this.location) >= this.range * this.range) {
            if (this.progressing) {
                this.breakParticles(20);
                this.remove();
                this.returnWater();
            }
            else {
                this.breakParticles(20);
                this.remove();
            }
            return;
        }
        if (!this.bPlayer.getBoundAbilityName().equalsIgnoreCase(this.getName()) && this.prepared) {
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
            this.source.revertBlock();
            this.source = null;
            if (ElementalAbility.isTransparent(this.player, block) && !block.isLiquid()) {
                GeneralMethods.breakBlock(block);
            }
            else if (!ElementalAbility.isWater(block)) {
                this.breakParticles(20);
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
            if (!this.progressing) {
                this.remove();
                return;
            }
            this.sourceBlock = block;
            if (TempBlockManager.isTempBlock(this.sourceBlock)) {
                TempBlockManager.getTempBlock(this.sourceBlock).setType(Material.PACKED_ICE);
                this.source = TempBlockManager.getTempBlock(this.sourceBlock);
            }
            else {
                this.source = TempBlockManager.createTempBlock(this.sourceBlock, Material.PACKED_ICE);
            }
            for (int x = 0; x < 10; ++x) {
                ParticleEffect.ITEM_CRACK.display(new ParticleEffect.ItemData(Material.ICE), new Vector((Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5), 0.5f, this.location, 255.0);
                ParticleEffect.SNOW_SHOVEL.display(this.location, (float)(Math.random() - 0.5), (float)(Math.random() - 0.5), (float)(Math.random() - 0.5), 0.0f, 5);
            }
            if (new Random().nextInt(4) == 0) {
                WaterAbility.playIcebendingSound(this.location);
            }
            this.location = this.location.add(direction.clone());
        }
        else if (this.prepared) {
            WaterAbility.playFocusWaterEffect(this.sourceBlock);
        }
    }
    
    public void breakParticles(final int amount) {
        for (int x = 0; x < amount; ++x) {
            ParticleEffect.ITEM_CRACK.display(new ParticleEffect.ItemData(Material.ICE), new Vector((Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5), 2.0f, this.location, 255.0);
            ParticleEffect.SNOW_SHOVEL.display(this.location, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 2);
        }
        this.location.getWorld().playSound(this.location, Sound.BLOCK_GLASS_BREAK, 5.0f, 1.3f);
    }
    
    @Override
    public String getName() {
        return "IceBlast";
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
