// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.menu;

import ru.cwcode.tkach.comprador.menu.view.CategoryView;
import ru.cwcode.tkach.comprador.data.Category;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.comprador.menu.view.HotItemsView;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.tkach.comprador.menu.view.CategorySelectView;
import ru.cwcode.tkach.comprador.config.BuyerCategoriesRepository;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class BuyerMenu extends Menu
{
    private static BuyerCategoriesRepository categoriesRepository;
    String instantCategory;
    
    public BuyerMenu(final String instantCategory) {
        this();
        this.instantCategory = instantCategory;
    }
    
    public BuyerMenu() {
        this.setView("default", (View)new CategorySelectView());
        this.setView("hot", (View)new HotItemsView());
    }
    
    public void open(final Player player) {
        if (this.instantCategory != null) {
            if (this.instantCategory.equals("hot")) {
                this.openView(player, "hot");
            }
            else {
                this.setView("category", (View)new CategoryView(player, BuyerMenu.categoriesRepository.get((Object)this.instantCategory).orElseThrow()));
                this.openView(player, "category");
            }
            this.instantCategory = null;
            return;
        }
        this.openView(player, "default");
    }
}
