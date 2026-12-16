// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.view;

import com.projectkorra.projectkorra.config.menu.ElementsMenuConfig;
import com.projectkorra.projectkorra.event.ElementsMenuOpenEvent;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;

public class ElementsView extends View
{
    public ElementsView(final Player player, final ElementsViewSettings settings) {
        final ElementsMenuOpenEvent event = new ElementsMenuOpenEvent(player, settings);
        event.callEvent();
        this.setShape(ElementsMenuConfig.getInstance().getMenuShape(event.getSettings()));
    }
}
