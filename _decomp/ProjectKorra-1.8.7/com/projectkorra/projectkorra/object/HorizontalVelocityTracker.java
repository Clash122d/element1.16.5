// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.object;

import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.HorizontalVelocityChangeEvent;
import org.bukkit.block.BlockFace;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.Map;

public class HorizontalVelocityTracker
{
    public static Map<Entity, HorizontalVelocityTracker> instances;
    public static String[] abils;
    public boolean hasBeenDamaged;
    public boolean barrier;
    private long delay;
    private long fireTime;
    private Entity entity;
    private Player instigator;
    private Vector lastVelocity;
    private Vector thisVelocity;
    private Location launchLocation;
    private Location impactLocation;
    private Ability abil;
    
    public HorizontalVelocityTracker(final Entity e, final Player instigator, final long delay, final Ability ability) {
        this.hasBeenDamaged = false;
        this.barrier = ConfigManager.defaultConfig.get().getBoolean("Properties.HorizontalCollisionPhysics.DamageOnBarrierBlock");
        if (!ProjectKorra.plugin.getConfig().getBoolean("Properties.HorizontalCollisionPhysics.Enabled")) {
            return;
        }
        remove(e);
        this.entity = e;
        this.instigator = instigator;
        this.fireTime = System.currentTimeMillis();
        this.delay = delay;
        this.thisVelocity = e.getVelocity().clone();
        this.launchLocation = e.getLocation().clone();
        this.impactLocation = this.launchLocation.clone();
        this.delay = delay;
        this.abil = ability;
        this.update();
        HorizontalVelocityTracker.instances.put(this.entity, this);
    }
    
    public static void updateAll() {
        for (final Entity e : HorizontalVelocityTracker.instances.keySet()) {
            if (e != null && !e.isDead() && HorizontalVelocityTracker.instances.get(e) != null) {
                HorizontalVelocityTracker.instances.get(e).update();
            }
            else {
                HorizontalVelocityTracker.instances.remove(e);
            }
        }
    }
    
    public static void remove(final Entity e) {
        HorizontalVelocityTracker.instances.remove(e);
    }
    
    public static boolean hasBeenDamagedByHorizontalVelocity(final Entity e) {
        return HorizontalVelocityTracker.instances.containsKey(e) && HorizontalVelocityTracker.instances.get(e).hasBeenDamaged;
    }
    
    public void update() {
        if (System.currentTimeMillis() < this.fireTime + this.delay) {
            return;
        }
        if (this.entity.isOnGround()) {
            this.remove();
            return;
        }
        this.lastVelocity = this.thisVelocity.clone();
        this.thisVelocity = this.entity.getVelocity().clone();
        final Vector diff = this.thisVelocity.subtract(this.lastVelocity);
        final List<Block> blocks = GeneralMethods.getBlocksAroundPoint(this.entity.getLocation(), 1.5);
        for (final Block b : blocks) {
            if (ElementalAbility.isWater(b)) {
                this.remove();
                return;
            }
        }
        if (this.thisVelocity.length() < this.lastVelocity.length() && (diff.getX() > 1.0 || diff.getX() < -1.0 || diff.getZ() > 1.0 || diff.getZ() < -1.0)) {
            this.impactLocation = this.entity.getLocation();
            for (final Block b : blocks) {
                if (b.getType() == Material.BARRIER && !this.barrier) {
                    return;
                }
                if (GeneralMethods.isSolid(b) && (this.entity.getLocation().getBlock().getRelative(BlockFace.EAST, 1).equals(b) || this.entity.getLocation().getBlock().getRelative(BlockFace.NORTH, 1).equals(b) || this.entity.getLocation().getBlock().getRelative(BlockFace.WEST, 1).equals(b) || this.entity.getLocation().getBlock().getRelative(BlockFace.SOUTH, 1).equals(b)) && !ElementalAbility.isTransparent(this.instigator, b)) {
                    this.hasBeenDamaged = true;
                    ProjectKorra.plugin.getServer().getPluginManager().callEvent((Event)new HorizontalVelocityChangeEvent(this.entity, this.instigator, this.lastVelocity, this.thisVelocity, diff, this.launchLocation, this.impactLocation, this.abil));
                    this.remove();
                }
            }
        }
    }
    
    public void remove() {
        HorizontalVelocityTracker.instances.remove(this.entity);
    }
    
    static {
        HorizontalVelocityTracker.instances = new ConcurrentHashMap<Entity, HorizontalVelocityTracker>();
        HorizontalVelocityTracker.abils = new String[] { "AirBlast", "AirBurst", "AirSuction", "Bloodbending" };
    }
}
