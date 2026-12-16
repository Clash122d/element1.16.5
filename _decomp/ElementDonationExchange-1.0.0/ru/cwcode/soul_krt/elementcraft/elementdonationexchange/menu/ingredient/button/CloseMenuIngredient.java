// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button;

import lombok.Generated;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.locale.Placeholders;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import org.bukkit.entity.Player;
import java.util.function.Consumer;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.MenuManager;

public class CloseMenuIngredient implements MenuButton
{
    private static MenuManager menuManager;
    @JsonProperty("menuChar")
    private final char menuChar;
    @JsonProperty("menu-item")
    private final Ingredient menuItem;
    private final transient Consumer<Player> onClick;
    
    @JsonCreator
    public CloseMenuIngredient(@JsonProperty("menu-char") final char menuChar, @JsonProperty("menu-item") final Ingredient menuItem) {
        this.menuChar = menuChar;
        this.menuItem = menuItem;
        this.onClick = (player -> {});
    }
    
    public CloseMenuIngredient(final CloseMenuIngredient closeMenuIngredient, final Consumer<Player> onClick) {
        this.menuChar = closeMenuIngredient.getMenuChar();
        this.menuItem = closeMenuIngredient.getMenuItem();
        this.onClick = onClick;
    }
    
    public ItemStack getItem(final MenuContext context) {
        return this.menuItem.getItem(context);
    }
    
    public ItemStack getItem(final Placeholders placeholders) {
        return this.menuItem.getItem(placeholders);
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        this.onClick.accept(context.player());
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
    
    @Generated
    public Consumer<Player> getOnClick() {
        return this.onClick;
    }
}
