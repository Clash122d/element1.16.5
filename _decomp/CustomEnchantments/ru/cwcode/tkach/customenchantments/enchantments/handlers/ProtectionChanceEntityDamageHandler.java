// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.event.entity.EntityDamageEvent;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ProtectionChanceEntityDamageHandler extends EventHandler<EntityDamageByEntityEvent>
{
    private static Properties properties;
    
    public ProtectionChanceEntityDamageHandler() {
        super(EntityDamageByEntityEvent.class, EventPriority.HIGH);
        this.filterScope("entity_damage_by_entity_event_damaged_equipment");
    }
    
    @Override
    public void handleEvent(final EntityDamageByEntityEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getCause() == EntityDamageEvent.DamageCause.CUSTOM) {
            return;
        }
        if (!Rand.testChance(ProtectionChanceEntityDamageHandler.properties.getProtectionChanceEnchantmentChance())) {
            return;
        }
        final double finalDamage = event.getFinalDamage();
        event.setDamage(Math.max(0.0, finalDamage - finalDamage * (level * ProtectionChanceEntityDamageHandler.properties.getProtectionChanceEnchantmentModifier())));
    }
}
