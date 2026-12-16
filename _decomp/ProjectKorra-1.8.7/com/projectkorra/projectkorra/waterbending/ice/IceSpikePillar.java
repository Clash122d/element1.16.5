// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.ice;

import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.util.TempPotionEffect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.DamageHandler;
import java.util.Random;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.WaterAbility;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.HashMap;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.IceAbility;

public class IceSpikePillar extends IceAbility
{
    private final Map<Block, TempBlock> ice_blocks;
    protected boolean inField;
    private int height;
    private int progress;
    private int slowPower;
    private int slowDuration;
    private long cooldown;
    private long time;
    private long removeTimestamp;
    private long removeTimer;
    private long interval;
    private long slowCooldown;
    private double damage;
    private double range;
    private double speed;
    private Block source_block;
    private Block base_block;
    private Location origin;
    private Location location;
    private Vector thrownForce;
    private Vector direction;
    private ArrayList<LivingEntity> damaged;
    
    public IceSpikePillar(final Player player) {
        super(player);
        this.ice_blocks = new HashMap<Block, TempBlock>();
        this.inField = false;
        this.setFields();
        if (this.bPlayer.isOnCooldown("IceSpikePillar")) {
            return;
        }
        try {
            double lowestDistance = this.range + 1.0;
            Entity closestEntity = null;
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(player.getLocation(), this.range)) {
                if (GeneralMethods.getDistanceFromLine(player.getLocation().getDirection(), player.getLocation(), entity.getLocation()) <= 2.0 && entity instanceof LivingEntity && entity.getEntityId() != player.getEntityId()) {
                    double distance = 0.0;
                    if (player.getWorld().equals(entity.getWorld())) {
                        distance = player.getLocation().distance(entity.getLocation());
                    }
                    if (distance >= lowestDistance) {
                        continue;
                    }
                    closestEntity = entity;
                    lowestDistance = distance;
                }
            }
            if (closestEntity != null) {
                final Block tempTestingBlock = closestEntity.getLocation().getBlock().getRelative(BlockFace.DOWN, 1);
                this.source_block = tempTestingBlock;
            }
            else {
                this.source_block = WaterAbility.getIceSourceBlock(player, this.range);
                if (this.source_block == null) {
                    return;
                }
            }
            this.origin = this.source_block.getLocation();
            this.location = this.origin.clone();
        }
        catch (final IllegalStateException e) {
            return;
        }
        if (this.height != 0 && this.canInstantiate()) {
            this.start();
            this.time = System.currentTimeMillis() - this.interval;
            this.bPlayer.addCooldown("IceSpikePillar", this.cooldown);
        }
    }
    
    public IceSpikePillar(final Player player, final Location origin, final int damage, final Vector throwing, final long aoecooldown) {
        super(player);
        this.ice_blocks = new HashMap<Block, TempBlock>();
        this.inField = false;
        this.setFields();
        this.cooldown = aoecooldown;
        this.player = player;
        this.origin = origin;
        this.damage = damage;
        this.thrownForce = throwing;
        this.location = origin.clone();
        this.source_block = this.location.getBlock();
        if (this.isIcebendable(this.source_block) && this.canInstantiate()) {
            this.start();
            this.time = System.currentTimeMillis() - this.interval;
        }
    }
    
    public static boolean revertBlock(final Block block) {
        for (final IceSpikePillar iceSpike : CoreAbility.getAbilities(IceSpikePillar.class)) {
            if (iceSpike.ice_blocks.containsKey(block)) {
                iceSpike.ice_blocks.get(block).revertBlock();
                iceSpike.ice_blocks.remove(block);
                return true;
            }
        }
        return false;
    }
    
    private void setFields() {
        this.direction = new Vector(0, 1, 0);
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Water.IceSpike.Speed");
        this.slowCooldown = CoreAbility.getConfig().getLong("Abilities.Water.IceSpike.SlowCooldown");
        this.slowPower = CoreAbility.getConfig().getInt("Abilities.Water.IceSpike.SlowPower");
        this.slowDuration = CoreAbility.getConfig().getInt("Abilities.Water.IceSpike.SlowDuration");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Water.IceSpike.Damage");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water.IceSpike.Range");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.IceSpike.Cooldown");
        this.height = CoreAbility.getConfig().getInt("Abilities.Water.IceSpike.Height");
        this.thrownForce = new Vector(0.0, CoreAbility.getConfig().getDouble("Abilities.Water.IceSpike.Push"), 0.0);
        this.damaged = new ArrayList<LivingEntity>();
        this.interval = (long)(1000.0 / this.speed);
        if (this.bPlayer.isAvatarState()) {
            this.slowPower = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water.IceSpike.SlowPower");
            this.slowDuration = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water.IceSpike.SlowDuration");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.IceSpike.Damage");
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.IceSpike.Range");
            this.height = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water.IceSpike.Height");
            this.thrownForce = new Vector(0.0, CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.IceSpike.Push"), 0.0);
        }
    }
    
    private boolean canInstantiate() {
        if (!this.isIcebendable(this.source_block)) {
            return false;
        }
        for (int i = 1; i <= this.height; ++i) {
            final Block b = this.source_block.getWorld().getBlockAt(this.location.clone().add(this.direction.clone().multiply(i)));
            if (b.getType() != Material.AIR) {
                return false;
            }
            if (b.getX() == this.player.getEyeLocation().getBlock().getX() && b.getZ() == this.player.getEyeLocation().getBlock().getZ()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void progress() {
        if (System.currentTimeMillis() - this.time >= this.interval) {
            this.time = System.currentTimeMillis();
            if (this.progress < this.height) {
                this.risePillar();
                this.removeTimestamp = System.currentTimeMillis();
            }
            else if (this.removeTimestamp != 0L && this.removeTimestamp + this.removeTimer <= System.currentTimeMillis() && !this.sinkPillar()) {
                this.remove();
            }
        }
    }
    
    private boolean risePillar() {
        ++this.progress;
        final Block affectedBlock = this.location.clone().add(this.direction).getBlock();
        this.location = this.location.add(this.direction);
        if (GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
            return false;
        }
        for (final Entity en : GeneralMethods.getEntitiesAroundPoint(this.location, 1.4)) {
            if (en instanceof LivingEntity && en != this.player && !this.damaged.contains(en)) {
                final LivingEntity le = (LivingEntity)en;
                this.affect(le);
            }
        }
        final TempBlock b = TempBlockManager.createTempBlock(affectedBlock, Material.ICE);
        this.ice_blocks.put(affectedBlock, b);
        if (!this.inField || new Random().nextInt((int)((this.height + 1) * 1.5)) == 0) {
            WaterAbility.playIcebendingSound(this.source_block.getLocation());
        }
        return true;
    }
    
    private void affect(final LivingEntity entity) {
        entity.setVelocity(this.thrownForce);
        DamageHandler.damageEntity((Entity)entity, this.damage, this);
        this.damaged.add(entity);
        if (entity instanceof Player) {
            if (this.bPlayer.canBeSlowed()) {
                final PotionEffect effect = new PotionEffect(PotionEffectType.SLOW, this.slowDuration, this.slowPower);
                new TempPotionEffect(entity, effect);
                this.bPlayer.slow(this.slowCooldown);
            }
        }
        else {
            final PotionEffect effect = new PotionEffect(PotionEffectType.SLOW, this.slowDuration, this.slowPower);
            new TempPotionEffect(entity, effect);
        }
        AirAbility.breakBreathbendingHold((Entity)entity);
    }
    
    public boolean sinkPillar() {
        final Vector direction = this.direction.clone().multiply(-1);
        if (this.ice_blocks.containsKey(this.location.getBlock())) {
            this.ice_blocks.get(this.location.getBlock()).revertBlock();
            this.ice_blocks.remove(this.location.getBlock());
            this.location.add(direction);
            return !this.source_block.equals(this.location.getBlock());
        }
        return true;
    }
    
    @Override
    public String getName() {
        return "IceSpike";
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public void setHeight(final int height) {
        this.height = height;
    }
    
    public int getProgress() {
        return this.progress;
    }
    
    public void setProgress(final int progress) {
        this.progress = progress;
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
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public long getRemoveTimestamp() {
        return this.removeTimestamp;
    }
    
    public void setRemoveTimestamp(final long removeTimestamp) {
        this.removeTimestamp = removeTimestamp;
    }
    
    public long getRemoveTimer() {
        return this.removeTimer;
    }
    
    public void setRemoveTimer(final long removeTimer) {
        this.removeTimer = removeTimer;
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
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public double getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    public Block getBlock() {
        return this.source_block;
    }
    
    public void setBlock(final Block block) {
        this.source_block = block;
    }
    
    public Location getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    public Vector getThrownForce() {
        return this.thrownForce;
    }
    
    public void setThrownForce(final Vector thrownForce) {
        this.thrownForce = thrownForce;
    }
    
    public Vector getDirection() {
        return this.direction;
    }
    
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    public Map<Block, TempBlock> getIceBlocks() {
        return this.ice_blocks;
    }
    
    public Block getBaseBlock() {
        return this.base_block;
    }
}
