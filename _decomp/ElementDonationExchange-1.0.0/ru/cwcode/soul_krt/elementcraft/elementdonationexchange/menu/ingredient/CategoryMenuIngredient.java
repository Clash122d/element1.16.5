// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient;

import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeSellMenu;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import java.util.Collection;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

public class CategoryMenuIngredient implements RepositoryEntry<String>, Ingredient
{
    private static MenuManager menuManager;
    private final String category;
    @JsonProperty("view-name")
    private final Message viewName;
    @JsonProperty("menuChar")
    private final char menuChar;
    @JsonProperty("menu-item")
    private final Ingredient menuItem;
    @JsonProperty("menu-shape")
    private final InventoryShape menuShape;
    
    @JsonCreator
    public CategoryMenuIngredient(@JsonProperty("category") final String category, @JsonProperty("view-name") final Message viewName, @JsonProperty("menu-char") final char menuChar, @JsonProperty("menu-item") final Ingredient menuItem, @JsonProperty("menu-shape") final InventoryShape menuShape) {
        this.category = category;
        this.viewName = viewName;
        this.menuChar = menuChar;
        this.menuItem = menuItem;
        this.menuShape = menuShape;
    }
    
    public InventoryShape getShape(final MenuButton... buttons) {
        final InventoryShape shape = this.menuShape.clone();
        for (final MenuButton button : buttons) {
            shape.getIngredientMap().put(button.getMenuChar(), button);
        }
        return shape;
    }
    
    public InventoryShape getShape(final Collection<MenuButton> buttons) {
        return this.getShape((MenuButton[])buttons.toArray(new MenuButton[0]));
    }
    
    public String getKey() {
        return this.getCategory();
    }
    
    public ItemStack getItem(final MenuContext context) {
        return this.menuItem.getItem(context);
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        CategoryMenuIngredient.menuManager.open((Menu)new ExchangeSellMenu(context.player(), this.getCategory()), context.player());
    }
    
    public static InventoryShape getDefaultShape() {
        return InventoryShape.builder().name("<green>\u041a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044f").chest(27).shape(new String[] { "X........", "....#....", "..<...>.." }).ingredient('.', (Ingredient)Ingredient.builder().type(Material.LIGHT_GRAY_STAINED_GLASS_PANE).name((Component)Component.text("ElementCraft")).description("").customModelData(0).build()).build();
    }
    
    @Generated
    public String getCategory() {
        return this.category;
    }
    
    @Generated
    public Message getViewName() {
        return this.viewName;
    }
    
    @Generated
    public char getMenuChar() {
        return this.menuChar;
    }
}
