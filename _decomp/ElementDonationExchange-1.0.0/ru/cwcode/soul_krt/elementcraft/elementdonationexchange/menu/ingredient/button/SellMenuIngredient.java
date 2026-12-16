// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button;

import lombok.Generated;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeSellCategoryMenu;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.MenuManager;

public class SellMenuIngredient implements MenuButton
{
    private static MenuManager menuManager;
    @JsonProperty("menuChar")
    private final char menuChar;
    @JsonProperty("menu-item")
    private final Ingredient menuItem;
    
    @JsonCreator
    public SellMenuIngredient(@JsonProperty("menu-char") final char menuChar, @JsonProperty("menu-item") final Ingredient menuItem) {
        this.menuChar = menuChar;
        this.menuItem = menuItem;
    }
    
    public ItemStack getItem(final MenuContext context) {
        return this.menuItem.getItem(context);
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        SellMenuIngredient.menuManager.open((Menu)new ExchangeSellCategoryMenu(), context.player());
    }
    
    @Generated
    @Override
    public char getMenuChar() {
        return this.menuChar;
    }
    
    @Generated
    @Override
    public Ingredient getMenuItem() {
        return this.menuItem;
    }
}
