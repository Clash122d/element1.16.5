// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.menu.ingredient;

import lombok.Generated;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.tkach.comprador.menu.view.CategoryView;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.comprador.data.Category;
import ru.cwcode.tkach.comprador.config.MenuConfig;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class CategoryIngredient implements Ingredient
{
    private static MenuConfig menuConfig;
    final Category category;
    
    public ItemStack getItem(final MenuContext context) {
        return ItemBuilderFactory.of(CategoryIngredient.menuConfig.categoryIngredient.getItem(Placeholder.add("name", this.category.getDisplay().getTitle().get()))).type(this.category.getDisplay().getMaterial()).build();
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        final Menu menu = context.view().getMenu();
        menu.setView("category", (View)new CategoryView(context.player(), this.category));
        menu.openView(context.player(), "category");
    }
    
    @Generated
    public CategoryIngredient(final Category category) {
        this.category = category;
    }
}
