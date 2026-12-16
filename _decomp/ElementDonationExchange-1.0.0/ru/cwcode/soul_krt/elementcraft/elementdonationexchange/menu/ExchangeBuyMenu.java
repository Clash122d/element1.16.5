// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view.ExchangeBuyView;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class ExchangeBuyMenu extends Menu
{
    public ExchangeBuyMenu() {
        this.setView("default", (View)new ExchangeBuyView());
    }
}
