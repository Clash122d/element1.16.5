// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import org.bukkit.entity.Entity;
import com.jedk1.jedcore.JedCore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.collision.Sphere;
import org.bukkit.Sound;
import java.util.ArrayList;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.Random;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import java.util.HashMap;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LightningAbility;

public class Discharge extends LightningAbility implements AddonAbility
{
    private HashMap<Integer, Location> branches;
    private long time;
    private Location location;
    private Vector direction;
    private boolean hit;
    private int spaces;
    private double branchSpace;
    private Random rand;
    private double damage;
    private long cooldown;
    private long duration;
    private boolean slotSwapping;
    private double entityCollisionRadius;
    
    public Discharge(final Player player) {
        super(player);
        this.branches = new HashMap<Integer, Location>();
        this.rand = new Random();
        if (!this.bPlayer.canBend((CoreAbility)this) || hasAbility(player, (Class)Discharge.class) || !this.bPlayer.canLightningbend()) {
            return;
        }
        this.setFields();
        this.direction = player.getEyeLocation().getDirection().normalize();
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
        }
        else if (isSozinsComet(player.getWorld())) {
            this.cooldown = 0L;
        }
        this.bPlayer.addCooldown((Ability)this);
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.damage = config.getDouble("Abilities.Fire.Discharge.Damage");
        this.cooldown = config.getLong("Abilities.Fire.Discharge.Cooldown");
        this.duration = config.getLong("Abilities.Fire.Discharge.Duration");
        this.slotSwapping = config.getBoolean("Abilities.Fire.Discharge.SlotSwapping");
        this.entityCollisionRadius = config.getDouble("Abilities.Fire.Discharge.EntityCollisionRadius");
        this.branchSpace = 0.2;
        this.time = System.currentTimeMillis();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.canBend()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() < this.time + this.duration && !this.hit) {
            this.advanceLocation();
        }
        else {
            this.remove();
        }
    }
    
    private boolean canBend() {
        if (!this.slotSwapping) {
            if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
                return false;
            }
        }
        else if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            return false;
        }
        return true;
    }
    
    private void advanceLocation() {
        if (this.location == null) {
            final Location origin = this.player.getEyeLocation().clone();
            this.location = origin.clone();
            this.branches.put(this.branches.size() + 1, this.location);
        }
        ++this.spaces;
        if (this.spaces % 3 == 0) {
            final Location prevBranch = this.branches.get(1);
            this.branches.put(this.branches.size() + 1, prevBranch);
        }
        final List<Integer> cleanup = new ArrayList<Integer>();
        for (final int i : this.branches.keySet()) {
            final Location origin2 = this.branches.get(i);
            if (origin2 != null) {
                Location l = origin2.clone();
                if (!this.isTransparent(l.getBlock())) {
                    cleanup.add(i);
                }
                else {
                    l.add(this.createBranch(l.getX()), this.createBranch(l.getY()), this.createBranch(l.getZ()));
                    this.branchSpace += 0.001;
                    for (int j = 0; j < 5; ++j) {
                        playLightningbendingParticle(l.clone(), 0.0f, 0.0f, 0.0f);
                        if (this.rand.nextInt(3) == 0) {
                            this.player.getWorld().playSound(l, Sound.ENTITY_CREEPER_PRIMED, 1.0f, 0.0f);
                        }
                        final Vector vec = l.toVector();
                        this.hit = CollisionDetector.checkEntityCollisions(this.player, new Sphere(l.toVector(), this.entityCollisionRadius), entity -> {
                            final Vector knockbackVector = entity.getLocation().toVector().subtract(vec).normalize().multiply(0.8);
                            entity.setVelocity(knockbackVector);
                            DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                            for (int k = 0; k < 5; ++k) {
                                playLightningbendingParticle(entity.getLocation(), (float)Math.random(), (float)Math.random(), (float)Math.random());
                            }
                            entity.getWorld().playSound(entity.getLocation(), Sound.ENTITY_CREEPER_PRIMED, 1.0f, 0.0f);
                            this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_CREEPER_PRIMED, 1.0f, 0.0f);
                            return true;
                        });
                        l = l.add(this.direction.clone().multiply(0.2));
                    }
                    this.branches.put(i, l);
                }
            }
        }
        for (final int i : cleanup) {
            this.branches.remove(i);
        }
        cleanup.clear();
    }
    
    private double createBranch(final double start) {
        final int i = this.rand.nextInt(3);
        switch (i) {
            case 0: {
                return this.branchSpace;
            }
            case 1: {
                return 0.0;
            }
            case 2: {
                return -this.branchSpace;
            }
            default: {
                return 0.0;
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
        return new ArrayList<Location>(this.branches.values());
    }
    
    public double getCollisionRadius() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getDouble("Abilities.Fire.Discharge.AbilityCollisionRadius");
    }
    
    public String getName() {
        return "Discharge";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Fire.Discharge.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire.Discharge.Enabled");
    }
}
