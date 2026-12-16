// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.util;

import java.util.HashMap;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.firebending.HeatControl;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.Map;

public class FireDamageTimer
{
    private static final int MAX_TICKS = 90;
    private static final int DAMAGE = 1;
    private static final long BUFFER = 30L;
    private static final Map<Entity, Player> INSTANCES;
    private static final Map<Entity, Long> TIMES;
    
    public FireDamageTimer(final Entity entity, final Player source) {
        if (entity.getEntityId() == source.getEntityId()) {
            return;
        }
        FireDamageTimer.INSTANCES.put(entity, source);
    }
    
    public static boolean isEnflamed(final Entity entity) {
        if (FireDamageTimer.INSTANCES.containsKey(entity)) {
            if (FireDamageTimer.TIMES.containsKey(entity)) {
                final long time = FireDamageTimer.TIMES.get(entity);
                if (System.currentTimeMillis() < time + 30L) {
                    return false;
                }
            }
            FireDamageTimer.TIMES.put(entity, System.currentTimeMillis());
            return true;
        }
        return false;
    }
    
    public static void dealFlameDamage(final Entity entity) {
        if (FireDamageTimer.INSTANCES.containsKey(entity) && entity instanceof LivingEntity) {
            final LivingEntity lEntity = (LivingEntity)entity;
            if (entity instanceof Player && !HeatControl.canBurn((Player)entity)) {
                return;
            }
            final Player source = FireDamageTimer.INSTANCES.get(entity);
            DamageHandler.damageEntity((Entity)lEntity, source, 1.0, CoreAbility.getAbilitiesByElement(Element.FIRE).get(0));
            if (entity.getFireTicks() > 90) {
                entity.setFireTicks(90);
            }
        }
    }
    
    public static void handleFlames() {
        FireDamageTimer.INSTANCES.keySet().removeIf(entity -> entity.getFireTicks() <= 0);
    }
    
    static {
        INSTANCES = new HashMap<Entity, Player>();
        TIMES = new HashMap<Entity, Long>();
    }
}
