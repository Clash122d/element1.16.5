// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.action;

import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.MenuContext;

public class SetViewAction implements Action
{
    String view;
    
    public SetViewAction(final String view) {
        this.view = "default";
        this.view = view;
    }
    
    public SetViewAction() {
        this.view = "default";
    }
    
    @Override
    public void accept(final MenuContext context, final ClickType clickType) {
        context.view().getMenu().openView(context.player(), this.view);
    }
}
