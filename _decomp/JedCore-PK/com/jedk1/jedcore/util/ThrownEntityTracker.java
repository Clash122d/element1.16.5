// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import com.jedk1.jedcore.JedCore;
import java.util.List;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.util.Vector;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.concurrent.ConcurrentHashMap;

public class ThrownEntityTracker
{
    public static ConcurrentHashMap<Entity, ThrownEntityTracker> instances;
    public static boolean collisions;
    private long delay;
    private final long fireTime;
    private final Entity entity;
    private final Player instigator;
    private Vector thisVelocity;
    private Ability ability;
    
    public ThrownEntityTracker(final Ability ability, final Entity e, final Player instigator, final long delay) {
        this.entity = e;
        this.instigator = instigator;
        this.fireTime = System.currentTimeMillis();
        this.delay = delay;
        this.thisVelocity = e.getVelocity();
        this.delay = delay;
        ThrownEntityTracker.instances.put(this.entity, this);
    }
    
    public static void updateAll() {
        for (final Entity entity : ThrownEntityTracker.instances.keySet()) {
            if (entity == null) {
                ThrownEntityTracker.instances.remove(entity);
            }
            else {
                ThrownEntityTracker.instances.get(entity).update();
            }
        }
    }
    
    public static void remove(final Entity entity) {
        ThrownEntityTracker.instances.remove(entity);
    }
    
    public static void removeAll() {
        ThrownEntityTracker.instances.clear();
    }
    
    public void update() {
        if (System.currentTimeMillis() < this.fireTime + this.delay) {
            return;
        }
        if (!ThrownEntityTracker.collisions || this.entity.isOnGround()) {
            this.remove();
            return;
        }
        this.thisVelocity = this.entity.getVelocity().clone();
        final List<Entity> nearby = GeneralMethods.getEntitiesAroundPoint(this.entity.getLocation(), 2.0);
        nearby.remove(this.entity);
        nearby.remove(this.instigator);
        if (!nearby.isEmpty()) {
            this.entity.setVelocity(this.thisVelocity.multiply(0.5));
            for (final Entity e : nearby) {
                e.setVelocity(this.entity.getVelocity().multiply(0.25).add(GeneralMethods.getDirection(this.entity.getLocation(), e.getLocation()).multiply(2)));
                if (e instanceof LivingEntity) {
                    DamageHandler.damageEntity(e, 2.0, this.ability);
                }
                final Entity entity = this.entity;
                if (entity instanceof final LivingEntity livingEntity) {
                    DamageHandler.damageEntity(this.entity, 1.0, this.ability);
                    livingEntity.setNoDamageTicks(0);
                }
            }
            this.remove();
        }
    }
    
    public void remove() {
        remove(this.entity);
    }
    
    static {
        ThrownEntityTracker.instances = new ConcurrentHashMap<Entity, ThrownEntityTracker>();
        ThrownEntityTracker.collisions = JedCore.plugin.getConfig().getBoolean("Properties.MobCollisions.Enabled");
    }
}
