// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.listener;

import org.bukkit.inventory.meta.ItemMeta;
import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import java.util.function.Consumer;
import java.util.Objects;
import ru.cwcode.tkach.customenchantments.enchantments.ActionEnchantmentBook;
import java.util.function.Function;
import ru.cwcode.tkach.customenchantments.data.EnchantmentMergeLimit;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import ru.cwcode.tkach.customenchantments.config.Properties;
import ru.cwcode.tkach.customenchantments.config.EnchantmentMergeLimitRepository;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class AnvilListener implements Listener
{
    private CustomEnchantmentService customEnchantmentService;
    private EnchantmentMergeLimitRepository enchantmentMergeLimitRepository;
    private Properties properties;
    
    @EventHandler
    void onAnvilPrepare(final PrepareAnvilEvent event) {
        final AnvilInventory inventory = event.getInventory();
        final ItemStack firstItem = inventory.getFirstItem();
        final ItemStack secondItem = inventory.getSecondItem();
        if (firstItem == null || secondItem == null) {
            return;
        }
        final boolean typeEquals = firstItem.getType() == secondItem.getType();
        if (!(secondItem.getItemMeta() instanceof EnchantmentStorageMeta) && !typeEquals) {
            return;
        }
        final Map<Enchantment, Integer> firstEnchantments = this.customEnchantmentService.getEnchantments(firstItem);
        final Map<Enchantment, Integer> secondEnchantments = this.customEnchantmentService.getEnchantments(secondItem);
        if (secondEnchantments.isEmpty()) {
            return;
        }
        ItemStack result = event.getResult();
        if (result == null) {
            result = firstItem.clone();
        }
        for (final Map.Entry<Enchantment, Integer> secondItemEnchantmentEntry : secondEnchantments.entrySet()) {
            final Enchantment secondItemEnchantment = secondItemEnchantmentEntry.getKey();
            final Integer secondItemEnchantmentLevel = secondItemEnchantmentEntry.getValue();
            final Integer existedEnchantmentLevel = firstEnchantments.get(secondItemEnchantment);
            if (existedEnchantmentLevel != null && existedEnchantmentLevel > 0 && existedEnchantmentLevel.equals(secondItemEnchantmentLevel)) {
                final int maxLevel = this.enchantmentMergeLimitRepository.get((Object)secondItemEnchantment.getKey().getKey()).map(EnchantmentMergeLimit::getMaxLevel).orElseGet(() -> secondItemEnchantmentEntry.getKey().getMaxLevel());
                if (maxLevel > secondItemEnchantmentLevel) {
                    final boolean added = this.customEnchantmentService.addEnchantment(result, secondItemEnchantment, secondItemEnchantmentLevel + 1);
                    if (added) {
                        inventory.setRepairCost(inventory.getRepairCost() + this.getEnchantmentMergeCost(secondItemEnchantment, secondItemEnchantmentLevel + 1));
                        continue;
                    }
                    continue;
                }
            }
            final int resultLevel = Math.max(secondItemEnchantmentLevel, (existedEnchantmentLevel == null) ? 0 : ((int)existedEnchantmentLevel));
            int additionalCost = secondItemEnchantmentLevel;
            if (secondItemEnchantment instanceof final ActionEnchantmentBook aeb) {
                if (aeb.canApply(result, resultLevel)) {
                    additionalCost = aeb.applyCost(resultLevel);
                }
            }
            final boolean added2 = this.customEnchantmentService.addEnchantment(result, secondItemEnchantment, resultLevel);
            if (added2) {
                inventory.setRepairCost(inventory.getRepairCost() + additionalCost);
            }
        }
        inventory.setRepairCost(Math.min(this.properties.getMaxConsumableLevel(), inventory.getRepairCost()));
        inventory.setMaximumRepairCost(this.properties.getMaxConsumableLevel());
        if (!result.equals((Object)inventory.getFirstItem())) {
            final ItemStack itemStack = result;
            final CustomEnchantmentService customEnchantmentService = this.customEnchantmentService;
            Objects.requireNonNull(customEnchantmentService);
            itemStack.editMeta((Consumer)customEnchantmentService::fixGlowing);
            if (result.getType() == Material.ENCHANTED_BOOK) {
                result.editMeta(x -> x.displayName(Component.translatable(Material.ENCHANTED_BOOK.getTranslationKey(), (TextColor)NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
            }
            event.setResult(result);
        }
        else {
            event.setResult((ItemStack)null);
        }
    }
    
    @EventHandler
    void onInventoryClick(final InventoryClickEvent event) {
        final Inventory clickedInventory = event.getClickedInventory();
        if (!(clickedInventory instanceof AnvilInventory)) {
            return;
        }
        final AnvilInventory anvilInventory = (AnvilInventory)clickedInventory;
        final ItemStack secondItem = anvilInventory.getSecondItem();
        final ItemStack firstItem = anvilInventory.getFirstItem();
        final ItemStack result = anvilInventory.getResult();
        if (firstItem == null || secondItem == null || result == null || secondItem.getType() != Material.ENCHANTED_BOOK) {
            return;
        }
        final Player player = (Player)event.getWhoClicked();
        final ItemStack itemOnCursor = player.getItemOnCursor();
        if (itemOnCursor == null || itemOnCursor.getType().isEmpty()) {
            return;
        }
        if (player.getLevel() < anvilInventory.getRepairCost()) {
            return;
        }
        player.setLevel(player.getLevel() - anvilInventory.getRepairCost());
        player.setItemOnCursor(result.clone());
        secondItem.subtract();
        firstItem.subtract();
        result.subtract();
    }
    
    private int getEnchantmentMergeCost(final Enchantment enchantment, final int resultLevel) {
        if (enchantment instanceof final CustomEnchantment aeb) {
            return aeb.getMergeCost(resultLevel);
        }
        return this.properties.getMergeEnchantLevel();
    }
}
