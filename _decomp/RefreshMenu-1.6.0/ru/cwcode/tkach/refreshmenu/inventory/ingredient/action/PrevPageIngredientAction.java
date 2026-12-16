// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.action;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.MenuContext;

public class PrevPageIngredientAction implements Action
{
    @Override
    public void accept(final MenuContext context, final ClickType clickType) {
        final View view2 = context.view();
        if (view2 instanceof PagedView) {
            final PagedView<?> view = (PagedView<?>)view2;
            view.prevPage();
        }
    }
}
