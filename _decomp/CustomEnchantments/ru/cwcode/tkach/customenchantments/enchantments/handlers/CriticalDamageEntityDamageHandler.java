// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import java.util.stream.Stream;
import ru.cwcode.cwutils.cache.Cache;
import org.bukkit.event.Event;
import java.util.function.Function;
import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import java.util.List;
import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.event.entity.EntityDamageEvent;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.enchantments.CriticalDamageEnchantment;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class CriticalDamageEntityDamageHandler extends EventHandler<EntityDamageByEntityEvent>
{
    private static Properties properties;
    private static CustomEnchantmentService customEnchantmentService;
    private final CriticalDamageEnchantment enchantment;
    
    public CriticalDamageEntityDamageHandler(final CriticalDamageEnchantment enchantment) {
        super(EntityDamageByEntityEvent.class, EventPriority.HIGH);
        this.enchantment = enchantment;
        this.filterScope("entity_damage_by_entity_event_damager_main_hand");
    }
    
    @Override
    public void handleEvent(final EntityDamageByEntityEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getCause() == EntityDamageEvent.DamageCause.CUSTOM) {
            return;
        }
        if (!Rand.testChance(CriticalDamageEntityDamageHandler.properties.getCriticalDamageChance())) {
            return;
        }
        final int maxLevel = items.items().values().stream().flatMap(x -> ((List)x.get()).stream()).mapToInt(x -> CriticalDamageEntityDamageHandler.customEnchantmentService.getCustomEnchantment(x, this.enchantment.getName()).map((Function<? super LeveledEnchantment, ? extends Integer>)LeveledEnchantment::level).orElse(0)).max().orElse(0);
        final double damageModifier = 1.0 + CriticalDamageEntityDamageHandler.properties.getCriticalDamageModifier() * maxLevel;
        event.setDamage(event.getFinalDamage() * damageModifier);
    }
}
