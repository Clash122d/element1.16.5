// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.action;

import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.MenuContext;

public class ConsoleCommandAction implements Action
{
    String command;
    
    public ConsoleCommandAction() {
        this.command = "say \u043d\u0430\u0441\u0442\u0440\u043e\u0439 \u0441\u043f\u0435\u0440\u0432\u0430";
    }
    
    public ConsoleCommandAction(final String command) {
        this.command = "say \u043d\u0430\u0441\u0442\u0440\u043e\u0439 \u0441\u043f\u0435\u0440\u0432\u0430";
        this.command = command;
    }
    
    @Override
    public void accept(final MenuContext context, final ClickType clickType) {
        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), this.command.replace("<player>", context.player().getName()));
    }
}
