// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandProperties;

public interface SubCommand extends CommandProperties
{
    void execute(final CommandSender p0, final String[] p1, final SubCommandContext p2) throws CommandException;
}
