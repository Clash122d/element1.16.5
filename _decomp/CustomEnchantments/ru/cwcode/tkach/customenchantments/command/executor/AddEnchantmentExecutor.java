// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.command.executor;

import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class AddEnchantmentExecutor extends AutowiredExecutor
{
    private static CustomEnchantmentService service;
    
    public void add(final CustomEnchantment customEnchantment, final Integer level) {
        final ItemStack itemInMainHand = this.player().getInventory().getItemInMainHand();
        if (itemInMainHand == null || itemInMainHand.getType().isEmpty()) {
            this.sender.sendMessage("Take the item in your main hand");
            return;
        }
        AddEnchantmentExecutor.service.addCustomEnchantment(itemInMainHand, new LeveledEnchantment(customEnchantment, level), true);
        this.sender.sendMessage("OK");
    }
}
