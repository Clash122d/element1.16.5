// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import java.util.function.Function;
import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import ru.cwcode.cwutils.cache.Cache;
import java.util.List;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.enchantments.CriticalDamageEnchantment;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.tkach.customenchantments.config.Properties;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;

public class CriticalDamageAbilityDamageHandler extends EventHandler<AbilityDamageEntityEvent>
{
    private static Properties properties;
    private static CustomEnchantmentService customEnchantmentService;
    private final CriticalDamageEnchantment enchantment;
    AbilityDamageEntityEvent lastHandled;
    
    public CriticalDamageAbilityDamageHandler(final CriticalDamageEnchantment enchantment) {
        super(AbilityDamageEntityEvent.class, EventPriority.HIGH);
        this.lastHandled = null;
        this.enchantment = enchantment;
        this.filterScope("ability_damage_entity_event_caster_inventory");
    }
    
    @Override
    public void handleEvent(final AbilityDamageEntityEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (this.lastHandled == event) {
            return;
        }
        this.lastHandled = event;
        if (!Rand.testChance(CriticalDamageAbilityDamageHandler.properties.getCriticalDamageChance())) {
            return;
        }
        final int maxLevel = ((List)items.items().get("ability_damage_entity_event_caster_inventory").get()).stream().mapToInt(x -> CriticalDamageAbilityDamageHandler.customEnchantmentService.getCustomEnchantment(x, this.enchantment.getName()).map((Function<? super LeveledEnchantment, ? extends Integer>)LeveledEnchantment::level).orElse(0)).max().orElse(0);
        final double damageModifier = 1.0 + CriticalDamageAbilityDamageHandler.properties.getCriticalDamageModifier() * maxLevel;
        event.setDamage(event.getDamage() * damageModifier);
    }
}
