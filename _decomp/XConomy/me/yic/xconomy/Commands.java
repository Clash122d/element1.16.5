// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy;

import me.yic.xconomy.command.core.CommandCore;
import me.yic.xconomy.adapter.comp.CSender;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class Commands implements CommandExecutor
{
    public boolean onCommand(@NotNull final CommandSender sender, final Command cmd, @NotNull final String label, final String[] args) {
        final String commandName = cmd.getName().toLowerCase();
        return CommandCore.onCommand(new CSender(sender), commandName, args);
    }
}
