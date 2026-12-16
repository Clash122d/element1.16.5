// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu;

import com.projectkorra.projectkorra.menu.view.ViewMode;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.event.AbilityBookOpenEvent;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import com.projectkorra.projectkorra.menu.view.ElementsView;
import com.projectkorra.projectkorra.menu.view.ElementsViewSettings;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class ElementsMenu extends Menu
{
    private ElementsMenu(final Player player, final ElementsViewSettings settings) {
        this.setView("default", (View)new ElementsView(player, settings));
    }
    
    public static void openMenu(final Player player, final ElementsViewSettings settings) {
        final AbilityBookOpenEvent event = new AbilityBookOpenEvent(player);
        event.callEvent();
        if (event.isCancelled()) {
            return;
        }
        ProjectKorra.getMenuManager().open((Menu)new ElementsMenu(player, settings), player);
    }
    
    public static void openMenu(final Player player) {
        openMenu(player, new ElementsViewSettings(ViewMode.HIDE, new String[0]));
    }
}
