// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.menu.view;

import java.util.List;
import java.util.function.Function;
import ru.cwcode.tkach.comprador.config.BuyerCategoriesRepository;
import ru.cwcode.tkach.comprador.config.MenuConfig;
import ru.cwcode.tkach.comprador.menu.ingredient.CategoryIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class CategorySelectView extends PagedView<CategoryIngredient>
{
    static MenuConfig menuConfig;
    static BuyerCategoriesRepository buyerCategoriesRepository;
    
    public CategorySelectView() {
        this.shape = CategorySelectView.menuConfig.categorySelectShape;
        this.setDynamic((List)CategorySelectView.buyerCategoriesRepository.list().stream().map(CategoryIngredient::new).toList());
    }
}
