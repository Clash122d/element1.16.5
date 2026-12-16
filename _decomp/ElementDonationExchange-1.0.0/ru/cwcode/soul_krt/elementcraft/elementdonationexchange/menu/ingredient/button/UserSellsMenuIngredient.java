// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button;

import lombok.Generated;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeUserSellsMenu;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.OrderService;

public class UserSellsMenuIngredient implements MenuButton
{
    private static OrderService orderService;
    private static MenuManager menuManager;
    @JsonProperty("menuChar")
    private final char menuChar;
    @JsonProperty("menu-item")
    private final Ingredient menuItem;
    
    @JsonCreator
    public UserSellsMenuIngredient(@JsonProperty("menu-char") final char menuChar, @JsonProperty("menu-item") final Ingredient menuItem) {
        this.menuChar = menuChar;
        this.menuItem = menuItem;
    }
    
    public ItemStack getItem(final MenuContext context) {
        final int userOrders = UserSellsMenuIngredient.orderService.getCachedOrders(context.player()).size();
        return this.menuItem.getItem(Placeholder.add("user-orders", userOrders));
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        UserSellsMenuIngredient.menuManager.open((Menu)new ExchangeUserSellsMenu(context.player()), context.player());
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
