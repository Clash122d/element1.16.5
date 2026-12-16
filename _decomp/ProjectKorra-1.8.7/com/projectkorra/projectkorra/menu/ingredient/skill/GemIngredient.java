// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.ingredient.skill;

import org.bukkit.inventory.meta.ItemMeta;
import ru.cwcode.tkach.locale.Placeholders;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import ru.cwcode.tkach.locale.Placeholder;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

record GemIngredient(@JsonProperty("menu-char") char menuChar, ItemData item) implements Ingredient {
    public ItemStack getItem(final MenuContext context) {
        final int cachedBalance = ProjectKorra.getGemUpgradeService().getCachedGems(context.player());
        final ItemStack itemStack = this.item().getItemBuilder(Placeholder.add("balance", cachedBalance).merge(context.view().getPlaceholders())).build();
        itemStack.setAmount(Math.max(1, Math.min(64, cachedBalance)));
        ProjectKorra.getGemUpgradeService().getGems(context.player()).thenAccept(balance -> this.updateItem(context, balance));
        return itemStack;
    }
    
    private void updateItem(final MenuContext context, final int balance, final int attempt) {
        if (attempt > 2) {
            return;
        }
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.getPlugin(), () -> {
            final int index = context.view().getShape().getJoinedShape().indexOf(this.menuChar());
            final ItemStack item = context.view().getInventory().getItem(index);
            if (item == null) {
                this.updateItem(context, balance, attempt + 1);
            }
            final Placeholders placeholders = Placeholder.add("balance", balance).merge(context.view().getPlaceholders());
            final ItemMeta itemMeta = this.item().getItemBuilder(placeholders).build().getItemMeta();
            item.setItemMeta(itemMeta);
            item.setAmount(Math.max(1, Math.min(64, balance)));
        }, 3L + 2L * attempt);
    }
    
    private void updateItem(final MenuContext context, final int balance) {
        this.updateItem(context, balance, 0);
    }
    
    @JsonProperty("menu-char")
    public char menuChar() {
        return this.menuChar;
    }
}
