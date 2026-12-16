// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.entity.LivingEntity;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class CorrosionHandler extends EventHandler<EntityDamageByEntityEvent>
{
    static Properties properties;
    
    public CorrosionHandler() {
        super(EntityDamageByEntityEvent.class, EventPriority.HIGHEST);
        this.filterScope("entity_damage_by_entity_event_damager_main_hand");
    }
    
    @Override
    public void handleEvent(final EntityDamageByEntityEvent event, final int level, final ItemStack __, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (!Rand.testChance(CorrosionHandler.properties.getCorrosionExtraArmorDamageChance())) {
            return;
        }
        final Entity entity = event.getEntity();
        if (entity instanceof final LivingEntity le) {
            if (le.getEquipment() != null) {
                for (final ItemStack armor : le.getEquipment().getArmorContents()) {
                    if (armor != null) {
                        final ItemMeta itemMeta = armor.getItemMeta();
                        if (itemMeta instanceof final Damageable damageable) {
                            final int newDamage = damageable.getDamage() + 1;
                            if (newDamage >= armor.getType().getMaxDurability()) {
                                armor.subtract();
                            }
                            else {
                                damageable.setDamage(newDamage);
                                armor.setItemMeta((ItemMeta)damageable);
                            }
                        }
                    }
                }
            }
        }
    }
}
