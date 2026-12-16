// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.utils;

import me.yic.xconomy.command.core.CommandCore;
import me.yic.xconomy.adapter.comp.CSender;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.command.Command;

public class EconomyCommand extends Command
{
    private final String name;
    
    public EconomyCommand(final String name) {
        super(name);
        this.name = name;
        this.description = "XConomy.";
        this.usageMessage = "/<command>";
    }
    
    public boolean execute(@NotNull final CommandSender sender, @NotNull final String s, @NotNull final String[] args) {
        return CommandCore.onCommand(new CSender(sender), this.name, args);
    }
}
