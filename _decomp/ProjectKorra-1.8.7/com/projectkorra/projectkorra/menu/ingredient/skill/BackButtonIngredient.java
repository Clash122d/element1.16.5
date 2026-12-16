// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.ingredient.skill;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.menu.ElementsMenu;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

record BackButtonIngredient(@JsonProperty("menu-char") char menuChar, ItemData item) implements Ingredient {
    public ItemStack getItem(final Placeholders placeholders) {
        return this.item.getItemBuilder(placeholders).build();
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        if (clickType != ClickType.LEFT) {
            return;
        }
        final Player player = context.player();
        ElementsMenu.openMenu(player);
    }
    
    @JsonProperty("menu-char")
    public char menuChar() {
        return this.menuChar;
    }
}
