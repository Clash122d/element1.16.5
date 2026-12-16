// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.connector.command;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.spigot.connector.container.SpigotCommandSenderContainer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.sekwah.advancedportals.core.commands.CommandTemplate;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class SpigotCommandHandler implements CommandExecutor, TabCompleter
{
    private final CommandTemplate commandExecutor;
    
    public SpigotCommandHandler(final CommandTemplate commandExecutor) {
        this.commandExecutor = commandExecutor;
    }
    
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] args) {
        this.commandExecutor.onCommand(new SpigotCommandSenderContainer(commandSender), command.getName(), args);
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender commandSender, final Command command, final String s, final String[] args) {
        return this.commandExecutor.onTabComplete(new SpigotCommandSenderContainer(commandSender), args);
    }
}
