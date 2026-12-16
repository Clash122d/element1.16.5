// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view.ExchangeUserSellsView;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class ExchangeUserSellsMenu extends Menu
{
    public ExchangeUserSellsMenu(final Player player) {
        this.setView("default", (View)new ExchangeUserSellsView(player));
    }
}
