// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import com.jedk1.jedcore.JedCore;
import com.jedk1.jedcore.collision.CollisionUtil;
import com.projectkorra.projectkorra.ability.util.Collision;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.entity.Entity;
import java.util.Set;
import com.projectkorra.projectkorra.GeneralMethods;
import com.jedk1.jedcore.collision.AABB;
import org.bukkit.entity.FallingBlock;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.patch.MaterialData;
import com.jedk1.jedcore.util.BlockUtil;
import java.util.Collection;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.util.Vector;
import com.jedk1.jedcore.util.VersionUtil;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import com.jedk1.jedcore.util.TempFallingBlock;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthShard extends EarthAbility implements AddonAbility
{
    public int range;
    public int abilityRange;
    public double normalDmg;
    public double metalDmg;
    public int maxShards;
    public long cooldown;
    private boolean isThrown;
    private Location origin;
    private double abilityCollisionRadius;
    private double entityCollisionRadius;
    private final List<TempBlock> tBlockTracker;
    private final List<TempBlock> readyBlocksTracker;
    private final List<TempFallingBlock> fallingBlocksStart;
    private final List<TempFallingBlock> fallingBlocksThrown;
    
    public EarthShard(final Player player) {
        super(player);
        this.isThrown = false;
        this.tBlockTracker = new ArrayList<TempBlock>();
        this.readyBlocksTracker = new ArrayList<TempBlock>();
        this.fallingBlocksStart = new ArrayList<TempFallingBlock>();
        this.fallingBlocksThrown = new ArrayList<TempFallingBlock>();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (hasAbility(player, (Class)EarthShard.class)) {
            for (final EarthShard es : getAbilities(player, (Class)EarthShard.class)) {
                if (!es.isThrown || System.currentTimeMillis() - es.getStartTime() < 20000L) {
                    es.select();
                    return;
                }
                es.remove();
            }
        }
        this.setFields();
        this.origin = player.getLocation().clone();
        this.raiseEarthBlock(this.getEarthSourceBlock((double)this.range));
        this.start();
    }
    
    public static void throwShard(final Player player) {
        if (hasAbility(player, (Class)EarthShard.class)) {
            for (final EarthShard es : getAbilities(player, (Class)EarthShard.class)) {
                if (!es.isThrown) {
                    es.throwShard();
                    break;
                }
            }
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.range = config.getInt("Abilities.Earth.EarthShard.PrepareRange");
        this.abilityRange = config.getInt("Abilities.Earth.EarthShard.AbilityRange");
        this.normalDmg = config.getDouble("Abilities.Earth.EarthShard.Damage.Normal");
        this.metalDmg = config.getDouble("Abilities.Earth.EarthShard.Damage.Metal");
        this.maxShards = config.getInt("Abilities.Earth.EarthShard.MaxShards");
        this.cooldown = config.getLong("Abilities.Earth.EarthShard.Cooldown");
        this.abilityCollisionRadius = config.getDouble("Abilities.Earth.EarthShard.AbilityCollisionRadius");
        this.entityCollisionRadius = config.getDouble("Abilities.Earth.EarthShard.EntityCollisionRadius");
    }
    
    public void select() {
        this.raiseEarthBlock(this.getEarthSourceBlock((double)this.range));
    }
    
    public void raiseEarthBlock(final Block block) {
        if (block == null) {
            return;
        }
        if (this.tBlockTracker.size() >= this.maxShards) {
            return;
        }
        final Vector blockVector = block.getLocation().toVector().toBlockVector().setY(0);
        for (final TempBlock tempBlock : this.tBlockTracker) {
            if (tempBlock.getLocation().getWorld() != block.getWorld()) {
                continue;
            }
            final Vector tempBlockVector = tempBlock.getLocation().toVector().toBlockVector().setY(0);
            if (tempBlockVector.equals((Object)blockVector)) {
                return;
            }
        }
        for (int i = 1; i < 4; ++i) {
            if (!this.isTransparent(block.getRelative(BlockFace.UP, i))) {
                return;
            }
        }
        if (this.isEarthbendable(block)) {
            if (isMetal(block)) {
                playMetalbendingSound(block.getLocation());
            }
            else {
                ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(block.getType(), (byte)0), 0.0f, 0.0f, 0.0f, 0.0f, 20, block.getLocation().add(0.0, 1.0, 0.0), 20.0);
                playEarthbendingSound(block.getLocation());
            }
            final Material material = this.getCorrectType(block);
            final byte data = block.getData();
            if (VersionUtil.isPassiveSand(block)) {
                VersionUtil.revertSand(block);
            }
            final Location loc = block.getLocation().add(0.5, 0.0, 0.5);
            this.fallingBlocksStart.add(new TempFallingBlock(loc, material, data, new Vector(0.0, 0.8, 0.0), (Ability)this));
            final TempBlock tb = TempBlockManager.createTempBlock(block, Material.AIR);
            this.tBlockTracker.add(tb);
        }
    }
    
    public Material getCorrectType(final Block block) {
        if (block.getType().equals((Object)Material.SAND)) {
            if (block.getData() == 1) {
                return Material.RED_SANDSTONE;
            }
            return Material.SANDSTONE;
        }
        else {
            if (block.getType().equals((Object)Material.GRAVEL)) {
                return Material.COBBLESTONE;
            }
            return block.getType();
        }
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.isThrown) {
            for (final TempFallingBlock tfb : new ArrayList(this.fallingBlocksThrown)) {
                final FallingBlock fb = tfb.getFallingBlock();
                final AABB collider = BlockUtil.getFallingBlockBoundsFull(fb).scale(this.entityCollisionRadius * 2.0);
                CollisionDetector.checkEntityCollisions(this.player, collider, e -> {
                    DamageHandler.damageEntity(e, isMetal(new MaterialData(fb.getMaterial())) ? this.metalDmg : this.normalDmg, (Ability)this);
                    ((LivingEntity)e).setNoDamageTicks(0);
                    ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(fb.getMaterial(), (byte)0), 0.0f, 0.0f, 0.0f, 0.0f, 20, fb.getLocation(), 20.0);
                    tfb.remove();
                    this.fallingBlocksThrown.remove(tfb);
                    return false;
                });
                if (fb.isDead()) {
                    tfb.remove();
                    this.fallingBlocksThrown.remove(tfb);
                }
            }
            if (this.fallingBlocksThrown.isEmpty()) {
                this.remove();
            }
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.tBlockTracker.isEmpty()) {
            this.remove();
            return;
        }
        for (final TempFallingBlock tfb : new ArrayList(this.fallingBlocksStart)) {
            final FallingBlock fb = tfb.getFallingBlock();
            if (fb.isDead() || fb.getLocation().getBlockY() == this.origin.getBlockY() + 2) {
                final TempBlock tb = TempBlockManager.createTempBlock(fb.getLocation().getBlock(), fb.getMaterial());
                this.readyBlocksTracker.add(tb);
                tfb.remove();
                this.fallingBlocksStart.remove(tfb);
            }
        }
    }
    
    public void throwShard() {
        if (this.isThrown || this.tBlockTracker.size() > this.readyBlocksTracker.size()) {
            return;
        }
        Location targetLocation = VersionUtil.getTargetedLocation(this.player, this.abilityRange, new Material[0]);
        final Entity entity = GeneralMethods.getTargetedEntity(this.player, (double)this.abilityRange);
        if (entity != null) {
            targetLocation = entity.getLocation();
        }
        Vector vel = null;
        for (final TempBlock tb : this.readyBlocksTracker) {
            final Location target = this.player.getTargetBlock((Set)null, 30).getLocation();
            if (target.getBlockX() == tb.getBlock().getX() && target.getBlockY() == tb.getBlock().getY() && target.getBlockZ() == tb.getBlock().getZ()) {
                vel = this.player.getEyeLocation().getDirection().multiply(2).add(new Vector(0.0, 0.2, 0.0));
                break;
            }
            vel = GeneralMethods.getDirection(tb.getLocation(), targetLocation).normalize().multiply(2).add(new Vector(0.0, 0.2, 0.0));
        }
        for (final TempBlock tb : this.readyBlocksTracker) {
            this.fallingBlocksThrown.add(new TempFallingBlock(tb.getLocation(), tb.getBlock().getType(), tb.getBlock().getData(), vel, (Ability)this));
            tb.revertBlock();
        }
        this.revertBlocks();
        this.isThrown = true;
        if (this.player.isOnline()) {
            this.bPlayer.addCooldown((Ability)this);
        }
    }
    
    public void revertBlocks() {
        for (final TempBlock tb : this.tBlockTracker) {
            tb.revertBlock();
        }
        for (final TempBlock tb : this.readyBlocksTracker) {
            tb.revertBlock();
        }
        this.tBlockTracker.clear();
        this.readyBlocksTracker.clear();
    }
    
    public void remove() {
        for (final TempFallingBlock tfb : this.fallingBlocksStart) {
            tfb.remove();
        }
        for (final TempFallingBlock tfb : this.fallingBlocksThrown) {
            tfb.remove();
        }
        this.revertBlocks();
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public List<Location> getLocations() {
        return this.fallingBlocksThrown.stream().map((Function<? super Object, ?>)TempFallingBlock::getLocation).collect((Collector<? super Object, ?, List<Location>>)Collectors.toList());
    }
    
    public void handleCollision(final Collision collision) {
        CollisionUtil.handleFallingBlockCollisions(collision, this.fallingBlocksThrown);
    }
    
    public double getCollisionRadius() {
        return this.abilityCollisionRadius;
    }
    
    public String getName() {
        return "EarthShard";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.EarthShard.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.EarthShard.Enabled");
    }
}
