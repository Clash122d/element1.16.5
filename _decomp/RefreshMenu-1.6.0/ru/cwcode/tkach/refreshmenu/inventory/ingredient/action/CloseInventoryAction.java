// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.action;

import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.MenuContext;

public class CloseInventoryAction implements Action
{
    @Override
    public void accept(final MenuContext context, final ClickType clickType) {
        context.player().closeInventory();
    }
}
