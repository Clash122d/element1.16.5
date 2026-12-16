// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.menu;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class FilterMenu extends Menu
{
    public FilterMenu() {
        this.setView("default", (View)new FilterView());
    }
}
