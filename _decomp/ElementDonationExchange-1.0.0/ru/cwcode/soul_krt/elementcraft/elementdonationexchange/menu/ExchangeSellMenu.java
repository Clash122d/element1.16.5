// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view.ExchangeSellView;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class ExchangeSellMenu extends Menu
{
    public ExchangeSellMenu(final Player player, final String category) {
        this.setView("default", (View)new ExchangeSellView(player, category));
    }
}
