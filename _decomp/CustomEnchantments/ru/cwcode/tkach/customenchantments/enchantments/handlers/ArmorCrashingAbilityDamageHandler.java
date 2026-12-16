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
import ru.cwcode.tkach.customenchantments.enchantments.ArmorCrashingEnchantment;
import ru.cwcode.tkach.customenchantments.config.Properties;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;

public class ArmorCrashingAbilityDamageHandler extends EventHandler<AbilityDamageEntityEvent>
{
    private static CustomEnchantmentService customEnchantmentService;
    private static Properties properties;
    private final ArmorCrashingEnchantment enchantment;
    private AbilityDamageEntityEvent lastHandled;
    
    public ArmorCrashingAbilityDamageHandler(final ArmorCrashingEnchantment enchantment) {
        super(AbilityDamageEntityEvent.class);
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
        if (!Rand.testChance(ArmorCrashingAbilityDamageHandler.properties.getArmorCrashChance())) {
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
