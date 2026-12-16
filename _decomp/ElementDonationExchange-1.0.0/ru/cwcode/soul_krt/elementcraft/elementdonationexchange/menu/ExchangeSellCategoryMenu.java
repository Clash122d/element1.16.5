// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view.ExchangeSellCategoryView;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class ExchangeSellCategoryMenu extends Menu
{
    public ExchangeSellCategoryMenu() {
        this.setView("default", (View)new ExchangeSellCategoryView());
    }
}
