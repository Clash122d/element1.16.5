// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import net.kyori.adventure.text.format.TextDecoration;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.CategoryMenuIngredient;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.CategoryMenuRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;

public class UpdateMenuIngredient implements MenuButton
{
    private static ExchangeMenuConfig exchangeMenuConfig;
    private static CategoryMenuRepository categoryMenuRepository;
    private static MenuManager menuManager;
    @JsonProperty("menuChar")
    private final char menuChar;
    @JsonProperty("menu-item")
    private final Ingredient menuItem;
    
    @JsonCreator
    public UpdateMenuIngredient(@JsonProperty("menu-char") final char menuChar, @JsonProperty("menu-item") final Ingredient menuItem) {
        this.menuChar = menuChar;
        this.menuItem = menuItem;
    }
    
    public ItemStack getItem(final MenuContext context) {
        int selected = 0;
        final String selectedText = new Message("<select>").getLegacySection(context.view().getPlaceholders());
        if (NumbersUtils.isInteger(selectedText)) {
            selected = Integer.parseInt(selectedText);
        }
        final List<CategoryMenuIngredient> categories = UpdateMenuIngredient.categoryMenuRepository.copyOf();
        final ItemStack itemStack = this.menuItem.getItem(context);
        final ItemMeta itemMeta = itemStack.getItemMeta();
        final List<Component> lore = itemMeta.lore();
        if (lore == null || lore.isEmpty()) {
            return itemStack;
        }
        final Message line = new Message((Component)lore.remove(0));
        for (int index = 0; index <= categories.size(); ++index) {
            final boolean isAll = index == 0;
            final Component category = (Component)(isAll ? Component.text("\u0412\u0441\u0435") : categories.get(index - 1).getViewName().get());
            final Message prefix = (selected == index) ? UpdateMenuIngredient.exchangeMenuConfig.getIfSelected() : UpdateMenuIngredient.exchangeMenuConfig.getIfNotSelected();
            final Placeholders placeholders = Placeholder.add("category", category).add("selected", prefix.get());
            lore.add(index, line.get(placeholders).decoration(TextDecoration.ITALIC, false));
        }
        itemMeta.lore((List)lore);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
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
