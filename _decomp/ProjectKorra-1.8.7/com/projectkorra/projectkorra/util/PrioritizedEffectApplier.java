// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import lombok.Generated;
import net.minecraft.server.v1_16_R3.MobEffectList;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.MobEffect;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftLivingEntity;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import java.util.HashSet;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Set;
import org.bukkit.potion.PotionEffectType;
import java.util.Map;

public final class PrioritizedEffectApplier
{
    private static final Map<PotionEffectType, Set<Class<? extends CoreAbility>>> REGISTERED_IGNORE_EFFECTS;
    
    public static void registerIgnoreEffect(final PotionEffectType potionEffectType, final Class<? extends CoreAbility> clazz) {
        final Set<Class<? extends CoreAbility>> ignores = PrioritizedEffectApplier.REGISTERED_IGNORE_EFFECTS.computeIfAbsent(potionEffectType, potionEffectType1 -> new HashSet());
        ignores.add(clazz);
    }
    
    public static void apply(final Player player, final PotionEffectType type, final int priority, final int mod, final int time) {
        apply(player, type, priority, mod, time, false);
    }
    
    public static void apply(final Player player, final PotionEffectType type, final int priority, final int mod, final int time, final boolean ignoreTimeout) {
        final Set<Class<? extends CoreAbility>> ignores = PrioritizedEffectApplier.REGISTERED_IGNORE_EFFECTS.get(type);
        if (ignores != null) {
            for (final Class<? extends CoreAbility> clazz : ignores) {
                if (CoreAbility.getAbility(player, clazz) != null) {
                    return;
                }
            }
        }
        applyEntityEffect((LivingEntity)player, type, priority, mod, time, true, false, ignoreTimeout);
    }
    
    public static void apply(final LivingEntity livingEntity, final PotionEffectType type, final int priority, final int mod, final int time) {
        apply(livingEntity, type, priority, mod, time, false);
    }
    
    public static void apply(final LivingEntity livingEntity, final PotionEffectType type, final int priority, final int mod, final int time, final boolean ignoreTimeout) {
        applyEntityEffect(livingEntity, type, priority, mod, time, true, false, ignoreTimeout);
    }
    
    public static void apply(final LivingEntity livingEntity, final PotionEffectType type, final int priority, final int mod, final int time, final boolean ambient, final boolean particles, final boolean ignoreTimeout) {
        applyEntityEffect(livingEntity, type, priority, mod, time, ambient, particles, ignoreTimeout);
    }
    
    private static void applyEntityEffect(final LivingEntity livingEntity, final PotionEffectType type, final int priority, final int mod, final int time, final boolean ambient, final boolean particles, final boolean ignoreTimeout) {
        if (!(livingEntity instanceof CraftLivingEntity)) {
            return;
        }
        final CraftLivingEntity craftLivingEntity = (CraftLivingEntity)livingEntity;
        final EntityLiving entityLiving = craftLivingEntity.getHandle();
        final MobEffect mobEffect = entityLiving.getEffect(getEffectList(type));
        if (mobEffect == null) {
            entityLiving.addEffect((MobEffect)createPriorityMobEffect(type, priority, mod, time, ambient, particles));
            return;
        }
        if (!(mobEffect instanceof PriorityMobEffect)) {
            entityLiving.removeEffect(getEffectList(type));
            entityLiving.addEffect((MobEffect)createPriorityMobEffect(type, priority, mod, time, ambient, particles));
            return;
        }
        final PriorityMobEffect priorityMobEffect = (PriorityMobEffect)mobEffect;
        final int currentPriority = priorityMobEffect.getPriority();
        if (currentPriority > priority) {
            return;
        }
        if (currentPriority != priority) {
            entityLiving.removeEffect(getEffectList(type));
            entityLiving.addEffect((MobEffect)createPriorityMobEffect(type, priority, mod, time, ambient, particles));
            return;
        }
        if (!ignoreTimeout && priorityMobEffect.getDuration() <= 40) {
            entityLiving.removeEffect(getEffectList(type));
            entityLiving.addEffect((MobEffect)createPriorityMobEffect(type, priority, mod, time, ambient, particles));
        }
    }
    
    private static PriorityMobEffect createPriorityMobEffect(final PotionEffectType type, final int priority, final int mod, final int time, final boolean ambient, final boolean particles) {
        final PriorityMobEffect priorityMobEffect = new PriorityMobEffect(getEffectList(type), time, mod, ambient, particles);
        priorityMobEffect.setPriority(priority);
        return priorityMobEffect;
    }
    
    private static MobEffectList getEffectList(final PotionEffectType type) {
        return MobEffectList.fromId(type.getId());
    }
    
    @Generated
    private PrioritizedEffectApplier() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        REGISTERED_IGNORE_EFFECTS = (Map)FastMap.newMap();
    }
}
