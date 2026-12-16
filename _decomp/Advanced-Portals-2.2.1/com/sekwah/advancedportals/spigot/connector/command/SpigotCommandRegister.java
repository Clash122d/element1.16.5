// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.connector.command;

import org.bukkit.command.CommandExecutor;
import com.sekwah.advancedportals.core.commands.CommandTemplate;
import com.sekwah.advancedportals.spigot.AdvancedPortalsPlugin;
import com.sekwah.advancedportals.core.connector.commands.CommandRegister;

public class SpigotCommandRegister implements CommandRegister
{
    private final AdvancedPortalsPlugin plugin;
    
    public SpigotCommandRegister(final AdvancedPortalsPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void registerCommand(final String commandName, final CommandTemplate commandExecutor) {
        this.plugin.getCommand(commandName).setExecutor((CommandExecutor)new SpigotCommandHandler(commandExecutor));
    }
}
