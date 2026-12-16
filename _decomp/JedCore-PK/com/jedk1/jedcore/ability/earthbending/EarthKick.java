// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import org.bukkit.entity.Entity;
import com.jedk1.jedcore.JedCore;
import com.jedk1.jedcore.collision.CollisionUtil;
import com.projectkorra.projectkorra.ability.util.Collision;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.jedk1.jedcore.collision.AABB;
import org.bukkit.entity.FallingBlock;
import java.util.Iterator;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.util.BlockUtil;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.Random;
import org.bukkit.Location;
import org.bukkit.Material;
import com.jedk1.jedcore.util.TempFallingBlock;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthKick extends EarthAbility implements AddonAbility
{
    private final List<TempFallingBlock> temps;
    private Material material;
    private Location location;
    private long cooldown;
    private int earthBlocks;
    private double damage;
    private double entityCollisionRadius;
    private static final Random RANDOM;
    
    public EarthKick(final Player player) {
        super(player);
        this.material = Material.DIRT;
        this.temps = new ArrayList<TempFallingBlock>();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.location = player.getLocation();
        this.start();
        this.launchBlocks();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Earth.EarthKick.Cooldown");
        this.earthBlocks = config.getInt("Abilities.Earth.EarthKick.EarthBlocks");
        this.damage = config.getDouble("Abilities.Earth.EarthKick.Damage");
        this.entityCollisionRadius = config.getDouble("Abilities.Earth.EarthKick.EntityCollisionRadius");
        if (this.entityCollisionRadius < 1.0) {
            this.entityCollisionRadius = 1.0;
        }
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        this.bPlayer.addCooldown((Ability)this);
        this.track();
        if (this.temps.isEmpty()) {
            this.remove();
        }
    }
    
    private void launchBlocks() {
        this.location.setPitch(0.0f);
        final Vector direction = this.location.getDirection();
        this.location.add(direction.clone().multiply(1.0));
        ParticleEffect.CRIT.display(this.location, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.1f, 10);
        final int yaw = Math.round(this.player.getLocation().getYaw());
        playEarthbendingSound(this.location);
        for (int i = 0; i < this.earthBlocks; ++i) {
            this.location.setYaw((float)(yaw + (EarthKick.RANDOM.nextInt(41) - 20)));
            this.location.setPitch((float)(EarthKick.RANDOM.nextInt(25) - 45));
            final Vector v = this.location.clone().add(0.0, 0.8, 0.0).getDirection().normalize();
            final Location location1 = this.location.clone().add(new Vector(v.getX() * 2.0, v.getY(), v.getZ() * 2.0));
            final Vector dir = location1.setDirection(this.location.getDirection()).getDirection();
            this.temps.add(new TempFallingBlock(this.location, this.material, (byte)0, dir, (Ability)this));
        }
    }
    
    public void track() {
        final List<Integer> ids = new ArrayList<Integer>();
        for (final TempFallingBlock tfb : this.temps) {
            final FallingBlock fb = tfb.getFallingBlock();
            if (fb == null || fb.isDead()) {
                ids.add(this.temps.indexOf(tfb));
            }
            else {
                for (int i = 0; i < 2; ++i) {
                    ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(this.material), new Vector(0, 0, 0), 0.1f, fb.getLocation(), 257.0);
                    ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(this.material), new Vector(0, 0, 0), 0.2f, fb.getLocation(), 257.0);
                }
                final AABB collider = BlockUtil.getFallingBlockBoundsFull(fb).scale(this.entityCollisionRadius * 2.0);
                CollisionDetector.checkEntityCollisions(this.player, collider, entity -> {
                    DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                    return false;
                });
            }
        }
        for (final int id : ids) {
            if (id < this.temps.size()) {
                this.temps.remove(id);
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public List<Location> getLocations() {
        return this.temps.stream().map((Function<? super Object, ?>)TempFallingBlock::getLocation).collect((Collector<? super Object, ?, List<Location>>)Collectors.toList());
    }
    
    public double getCollisionRadius() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getDouble("Abilities.Earth.EarthKick.AbilityCollisionRadius");
    }
    
    public void handleCollision(final Collision collision) {
        CollisionUtil.handleFallingBlockCollisions(collision, this.temps);
    }
    
    public String getName() {
        return "EarthKick";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.EarthKick.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.EarthKick.Enabled");
    }
    
    static {
        RANDOM = new Random();
    }
}
