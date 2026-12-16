// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.command.exchange.executor;

import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeMenu;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class DonationExchangeCommand extends AutowiredExecutor
{
    private static MenuManager menuManager;
    
    public void onExecute() {
        if (!(this.sender() instanceof Player)) {
            return;
        }
        DonationExchangeCommand.menuManager.open((Menu)new ExchangeMenu(), this.player());
    }
}
