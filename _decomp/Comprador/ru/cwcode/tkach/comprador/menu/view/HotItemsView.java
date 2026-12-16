// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.menu.view;

import java.util.List;
import java.util.function.Function;
import ru.cwcode.tkach.comprador.service.HotItemsService;
import ru.cwcode.tkach.comprador.config.MenuConfig;
import ru.cwcode.tkach.refreshmenu.refresh.Refresh;
import ru.cwcode.tkach.comprador.menu.ingredient.HotItemIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

@Refresh(delay = 40L)
public class HotItemsView extends PagedView<HotItemIngredient>
{
    private static MenuConfig menuConfig;
    private static HotItemsService hotItemsService;
    
    public HotItemsView() {
        this.shape = HotItemsView.menuConfig.hotItemsShape;
        this.setDynamic((List)HotItemsView.hotItemsService.getCurrentItems().stream().map((Function<? super Object, ?>)HotItemIngredient::new).toList());
    }
}
