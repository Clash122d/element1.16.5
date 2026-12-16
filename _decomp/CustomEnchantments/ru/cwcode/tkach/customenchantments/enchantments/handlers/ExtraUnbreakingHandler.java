// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Damageable;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ExtraUnbreakingHandler extends EventHandler<EntityDamageByEntityEvent>
{
    static Properties properties;
    
    public ExtraUnbreakingHandler() {
        super(EntityDamageByEntityEvent.class, EventPriority.HIGHEST);
        this.filterScope("entity_damage_by_entity_event_damaged_equipment");
    }
    
    @Override
    public void handleEvent(final EntityDamageByEntityEvent event, final int level, final ItemStack armor, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (!Rand.testChance(ExtraUnbreakingHandler.properties.getExtraUnbreakingChance())) {
            return;
        }
        if (armor != null) {
            final ItemMeta itemMeta = armor.getItemMeta();
            if (itemMeta instanceof final Damageable damageable) {
                final int newDamage = damageable.getDamage() - 1;
                if (newDamage < 0) {
                    return;
                }
                damageable.setDamage(newDamage);
                armor.setItemMeta((ItemMeta)damageable);
            }
        }
    }
}
