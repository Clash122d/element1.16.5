// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.listener;

import org.bukkit.event.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.EnchantmentData;
import java.util.Iterator;
import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;
import org.bukkit.event.enchantment.EnchantItemEvent;
import ru.cwcode.tkach.customenchantments.registry.CustomEnchantmentRegistry;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class EnchantEventListener implements Listener
{
    private CustomEnchantmentService customEnchantmentService;
    private CustomEnchantmentRegistry customEnchantmentRegistry;
    
    @EventHandler
    void onEnchant(final EnchantItemEvent event) {
        for (final CustomEnchantment enchantment : this.customEnchantmentRegistry.getEnchantments()) {
            if (enchantment.isTreasure()) {
                continue;
            }
            if (!enchantment.canEnchantItem(event.getItem())) {
                continue;
            }
            final int expLevelCost = event.getExpLevelCost();
            final EnchantmentData data = enchantment.getConfigurableData();
            if (data.getEnchantMinLevel() > expLevelCost) {
                continue;
            }
            if (!Rand.testChance(data.getChanceToEnchant())) {
                continue;
            }
            final int level = Rand.ofInt(data.getStartingLevel(), data.getMaxLevel() + 1);
            this.customEnchantmentService.addCustomEnchantment(event.getItem(), new LeveledEnchantment(enchantment, level), false);
        }
    }
}
