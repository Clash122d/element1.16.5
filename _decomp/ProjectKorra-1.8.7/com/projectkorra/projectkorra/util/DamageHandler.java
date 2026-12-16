// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import org.bukkit.inventory.meta.ItemMeta;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.PlayerInventory;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import com.projectkorra.projectkorra.event.EntityBendingDeathEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.command.Commands;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.HumanEntity;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.event.entity.EntityDamageEvent;
import java.util.Set;
import org.bukkit.entity.LivingEntity;
import java.util.Map;

public class DamageHandler
{
    private static final Map<LivingEntity, Double> ARMOR_PERCENTAGE_BY_ENTITY;
    private static final Set<LivingEntity> BEING_DAMAGED;
    
    private static boolean checkTicks(final LivingEntity entity, final double damage) {
        return entity.getNoDamageTicks() > entity.getMaximumNoDamageTicks() / 2.0f && damage <= entity.getLastDamage();
    }
    
    private static void ignoreArmorDamage(final LivingEntity lent, final double percentage) {
        DamageHandler.ARMOR_PERCENTAGE_BY_ENTITY.put(lent, percentage);
    }
    
    public static void entityDamageCallback(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity livingEntity = (LivingEntity)entity;
        final Double ignorePercentage = DamageHandler.ARMOR_PERCENTAGE_BY_ENTITY.get(livingEntity);
        if (ignorePercentage == null) {
            return;
        }
        DamageHandler.ARMOR_PERCENTAGE_BY_ENTITY.remove(entity);
        if (ignorePercentage == 0.0) {
            return;
        }
        if (event.getEntity() instanceof ArmorStand) {
            return;
        }
        if (ignorePercentage >= 1.0) {
            event.setDamage(EntityDamageEvent.DamageModifier.ARMOR, 0.0);
        }
        else {
            event.setDamage(EntityDamageEvent.DamageModifier.ARMOR, event.getDamage(EntityDamageEvent.DamageModifier.ARMOR) * (1.0 - ignorePercentage));
        }
    }
    
    public static boolean isReceivingDamage(final LivingEntity livingEntity) {
        return DamageHandler.BEING_DAMAGED.contains(livingEntity);
    }
    
    public static void damageEntity(final Entity entity, Player source, double damage, final Ability ability, double ignoreArmorPercent, final boolean doSourcelessDamage) {
        if (damage <= 0.0) {
            return;
        }
        if (ability == null) {
            return;
        }
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity lent = (LivingEntity)entity;
        if (checkTicks(lent, damage)) {
            return;
        }
        if (TempArmor.hasTempArmor(lent)) {
            ignoreArmorPercent = 1.0;
        }
        if (lent instanceof final HumanEntity humanEntity) {
            final PlayerInventory playerInventory = humanEntity.getInventory();
            if (playerInventory != null) {
                final double calculatedPercent = calculatePlayerArmorPercent(playerInventory.getHelmet(), playerInventory.getChestplate(), playerInventory.getLeggings(), playerInventory.getBoots());
                ignoreArmorPercent -= calculatedPercent;
            }
        }
        if (source == null) {
            source = ability.getPlayer();
        }
        ignoreArmorPercent = fixPercent(ignoreArmorPercent);
        final AbilityDamageEntityEvent damageEvent = new AbilityDamageEntityEvent((Entity)lent, ability, damage, ignoreArmorPercent);
        if (lent instanceof Player && Commands.invincible.contains(lent.getName())) {
            damageEvent.setCancelled(true);
        }
        Bukkit.getServer().getPluginManager().callEvent((Event)damageEvent);
        if (damageEvent.isCancelled()) {
            return;
        }
        damage = Math.max(0.0, damageEvent.getDamage());
        if (lent.getHealth() - damage <= 0.0 && !lent.isDead()) {
            final EntityBendingDeathEvent event = new EntityBendingDeathEvent(source, (Entity)lent, damage, ability);
            Bukkit.getServer().getPluginManager().callEvent((Event)event);
        }
        if (damage > 0.0) {
            double percent = damageEvent.getIgnoreArmorPercent();
            percent = fixPercent(percent);
            if (percent > 0.0) {
                ignoreArmorDamage(lent, percent);
            }
        }
        final EntityDamageByEntityEvent finalEvent = new EntityDamageByEntityEvent((Entity)source, (Entity)lent, EntityDamageEvent.DamageCause.CUSTOM, damage);
        final double prevHealth = lent.getHealth();
        DamageHandler.BEING_DAMAGED.add(lent);
        if (doSourcelessDamage) {
            lent.damage(damage);
        }
        else {
            lent.damage(damage, (Entity)source);
        }
        DamageHandler.BEING_DAMAGED.remove(lent);
        final double nextHealth = lent.getHealth();
        lent.setLastDamageCause((EntityDamageEvent)finalEvent);
        if (prevHealth != nextHealth) {
            if (lent instanceof Player) {
                StatisticsMethods.addStatisticAbility(source.getUniqueId(), CoreAbility.getAbility(ability.getName()), Statistic.PLAYER_DAMAGE, (long)damage);
            }
            StatisticsMethods.addStatisticAbility(source.getUniqueId(), CoreAbility.getAbility(ability.getName()), Statistic.TOTAL_DAMAGE, (long)damage);
        }
    }
    
    private static double fixPercent(double percent) {
        if (percent < 0.0) {
            percent = 0.0;
        }
        if (percent > 1.0) {
            percent = 1.0;
        }
        return percent;
    }
    
    private static double calculatePlayerArmorPercent(final ItemStack... items) {
        double percent = 0.0;
        for (final ItemStack item : items) {
            if (item != null) {
                final ItemMeta itemMeta = item.getItemMeta();
                if (itemMeta != null) {
                    final int level = itemMeta.getEnchantLevel(Enchantment.PROTECTION_ENVIRONMENTAL);
                    percent += level * ConfigManager.getPerItemProtectionPercent();
                }
            }
        }
        return percent;
    }
    
    public static void damageEntity(final Entity entity, final Player source, final double damage, final Ability ability, final boolean ignoreArmor) {
        damageEntity(entity, source, damage, ability, 1.0, false);
    }
    
    public static void damageEntity(final Entity entity, final Player source, final double damage, final Ability ability, final double ignoreArmorPercent) {
        damageEntity(entity, source, damage, ability, ignoreArmorPercent, false);
    }
    
    public static void damageEntity(final Entity entity, final double damage, final Ability ability, final boolean ignoreArmor) {
        damageEntity(entity, ability.getPlayer(), damage, ability, 1.0, false);
    }
    
    public static void damageEntity(final Entity entity, final double damage, final Ability ability, final double ignoreArmorPercent) {
        damageEntity(entity, ability.getPlayer(), damage, ability, ignoreArmorPercent, false);
    }
    
    public static void damageEntity(final Entity entity, final Player source, final double damage, final Ability ability) {
        damageEntity(entity, source, damage, ability, ConfigManager.getDefaultIgnoreArmorPercent(), false);
    }
    
    public static void damageEntity(final Entity entity, final double damage, final Ability ability) {
        damageEntity(entity, ability.getPlayer(), damage, ability);
    }
    
    static {
        ARMOR_PERCENTAGE_BY_ENTITY = (Map)FastMap.newMap();
        BEING_DAMAGED = (Set)FastSet.objects.create();
    }
}
