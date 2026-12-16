// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.command.executor;

import org.bukkit.inventory.ItemStack;
import ru.cwcode.cwutils.player.PlayerUtils;
import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import org.bukkit.Material;
import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class GiveEnchantedBookExecutor extends AutowiredExecutor
{
    private static CustomEnchantmentService customEnchantmentService;
    
    public void give(final Player player, final CustomEnchantment enchantment, final Integer level) {
        final ItemStack item = ItemBuilderFactory.of(Material.ENCHANTED_BOOK).name((Component)Component.translatable(Material.ENCHANTED_BOOK.getTranslationKey(), (TextColor)NamedTextColor.YELLOW)).build();
        GiveEnchantedBookExecutor.customEnchantmentService.addCustomEnchantment(item, new LeveledEnchantment(enchantment, level), false);
        PlayerUtils.safeGive(player, item);
    }
}
