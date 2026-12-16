// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import lombok.Generated;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import org.bukkit.util.BlockIterator;
import java.util.Iterator;
import com.jedk1.jedcore.util.RegenTempBlock;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.Location;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaFlux extends LavaAbility implements AddonAbility
{
    private static final Random RANDOM;
    private int speed;
    private int range;
    private long cooldown;
    private long duration;
    private long cleanup;
    private double damage;
    private boolean wave;
    private Location location;
    private int step;
    private int counter;
    private long time;
    private boolean complete;
    private final List<Location> flux;
    
    public LavaFlux(final Player player) {
        super(player);
        this.flux = new ArrayList<Location>();
        if (!this.bPlayer.canBend((CoreAbility)this) || !this.bPlayer.canLavabend()) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        if (this.prepareLine()) {
            this.bPlayer.addCooldown((Ability)this);
            this.start();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.speed = config.getInt("Abilities.Earth.LavaFlux.Speed");
        if (this.speed < 1) {
            this.speed = 1;
        }
        this.range = config.getInt("Abilities.Earth.LavaFlux.Range");
        this.cooldown = config.getLong("Abilities.Earth.LavaFlux.Cooldown");
        this.duration = config.getLong("Abilities.Earth.LavaFlux.Duration");
        this.cleanup = config.getLong("Abilities.Earth.LavaFlux.Cleanup");
        this.damage = config.getDouble("Abilities.Earth.LavaFlux.Damage");
        this.wave = config.getBoolean("Abilities.Earth.LavaFlux.Wave");
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        ++this.counter;
        if (!this.complete) {
            if (this.speed <= 1 || this.counter % this.speed == 0) {
                for (int i = 0; i <= 2; ++i) {
                    ++this.step;
                    this.progressFlux();
                }
            }
        }
        else if (System.currentTimeMillis() > this.time + this.duration) {
            for (final Location location : this.flux) {
                RegenTempBlock.addTempRegen(location.getBlock(), Material.STONE, (byte)0, this.cleanup + LavaFlux.RANDOM.nextInt(1000));
            }
            this.remove();
        }
    }
    
    private boolean prepareLine() {
        if (!this.player.isOnGround()) {
            return false;
        }
        final Vector direction = this.player.getEyeLocation().getDirection().setY(0).normalize();
        Vector blockdirection = direction.clone().setX((float)Math.round(direction.getX()));
        blockdirection = blockdirection.setZ((float)Math.round(direction.getZ()));
        final Location origin = this.player.getLocation().add(0.0, -1.0, 0.0).add(blockdirection.multiply(2));
        final BlockIterator bi = new BlockIterator(this.player.getWorld(), origin.toVector(), direction, 0.0, this.range);
        while (bi.hasNext()) {
            Block b = bi.next();
            if (b != null && b.getY() > 1 && b.getY() < 255) {
                if (isWater(b)) {
                    break;
                }
                while (!isEarthbendable(this.player, b)) {
                    b = b.getRelative(BlockFace.DOWN);
                    if (b == null) {
                        break;
                    }
                    if (b.getY() < 1) {
                        break;
                    }
                    if (b.getY() > 255) {
                        break;
                    }
                    if (isEarthbendable(this.player, b)) {
                        break;
                    }
                }
                while (!this.isTransparent(b.getRelative(BlockFace.UP))) {
                    b = b.getRelative(BlockFace.UP);
                    if (b == null) {
                        break;
                    }
                    if (b.getY() < 1) {
                        break;
                    }
                    if (b.getY() > 255) {
                        break;
                    }
                    if (isEarthbendable(this.player, b.getRelative(BlockFace.UP))) {
                        break;
                    }
                }
                if (!isEarthbendable(this.player, b)) {
                    break;
                }
                this.flux.add(b.getLocation());
                final Block left = b.getRelative(getLeftBlockFace(GeneralMethods.getCardinalDirection(blockdirection)), 1);
                this.expand(left);
                final Block right = b.getRelative(getLeftBlockFace(GeneralMethods.getCardinalDirection(blockdirection)).getOppositeFace(), 1);
                this.expand(right);
            }
        }
        return true;
    }
    
    private void progressFlux() {
        for (final Location location : this.flux) {
            if (this.flux.indexOf(location) <= this.step) {
                RegenTempBlock.addTempRegenLiquid(location.getBlock(), Material.LAVA, 0, this.duration + this.cleanup);
                this.location = location;
                if (this.flux.indexOf(location) != this.step) {
                    continue;
                }
                final Block above = location.getBlock().getRelative(BlockFace.UP);
                ParticleEffect.LAVA.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 2, above.getLocation(), 257.0);
                this.applyDamageFromWave(above.getLocation());
                if (!this.wave) {
                    continue;
                }
                if (!this.isTransparent(above)) {
                    continue;
                }
                RegenTempBlock.addTempRegenLiquid(location.getBlock().getRelative(BlockFace.UP), Material.LAVA, 0, this.speed * 150L);
            }
        }
        if (this.step >= this.flux.size()) {
            this.wave = false;
            this.complete = true;
            this.time = System.currentTimeMillis();
        }
    }
    
    private void applyDamageFromWave(final Location location) {
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(location, 1.5)) {
            if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                new FireDamageTimer(entity, this.player);
            }
        }
    }
    
    private void expand(Block block) {
        if (block != null && block.getY() > 1 && block.getY() < 255) {
            if (isWater(block)) {
                return;
            }
            while (!this.isEarthbendable(block)) {
                block = block.getRelative(BlockFace.DOWN);
                if (block == null) {
                    break;
                }
                if (block.getY() < 1) {
                    break;
                }
                if (block.getY() > 255) {
                    break;
                }
                if (this.isEarthbendable(block)) {
                    break;
                }
            }
            while (!this.isTransparent(block.getRelative(BlockFace.UP))) {
                block = block.getRelative(BlockFace.UP);
                if (block == null) {
                    break;
                }
                if (block.getY() < 1) {
                    break;
                }
                if (block.getY() > 255) {
                    break;
                }
                if (this.isEarthbendable(block.getRelative(BlockFace.UP))) {
                    break;
                }
            }
            if (!this.isEarthbendable(block)) {
                return;
            }
            this.flux.add(block.getLocation());
        }
    }
    
    private static BlockFace getLeftBlockFace(final BlockFace forward) {
        return switch (forward) {
            case NORTH -> BlockFace.WEST;
            case SOUTH -> BlockFace.EAST;
            case WEST -> BlockFace.SOUTH;
            case NORTH_WEST -> BlockFace.SOUTH_WEST;
            case NORTH_EAST -> BlockFace.NORTH_WEST;
            case SOUTH_WEST -> BlockFace.SOUTH_EAST;
            case SOUTH_EAST -> BlockFace.NORTH_EAST;
            default -> BlockFace.NORTH;
        };
    }
    
    public String getName() {
        return "LavaFlux";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.LavaFlux.Description");
    }
    
    public void load() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        if (config.get("Abilities.Earth.LavaFlux.Speed") instanceof String) {
            config.set("Abilities.Earth.LavaFlux.Speed", (Object)1);
            JedCore.plugin.saveConfig();
            JedCore.plugin.reloadConfig();
        }
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.LavaFlux.Enabled");
    }
    
    @Generated
    public int getSpeed() {
        return this.speed;
    }
    
    @Generated
    public int getRange() {
        return this.range;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public long getCleanup() {
        return this.cleanup;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public boolean isWave() {
        return this.wave;
    }
    
    @Generated
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    public int getStep() {
        return this.step;
    }
    
    @Generated
    public int getCounter() {
        return this.counter;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public boolean isComplete() {
        return this.complete;
    }
    
    @Generated
    public List<Location> getFlux() {
        return this.flux;
    }
    
    static {
        RANDOM = new Random();
    }
}
