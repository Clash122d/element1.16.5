// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import org.bukkit.command.CommandSender;

public interface RootCommand extends CommandProperties
{
    void execute(final CommandSender p0, final String[] p1, final CommandContext p2) throws CommandException;
}
