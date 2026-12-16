// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.command.FormattedCommandAlias;

public interface FormattedCommandAliasProvider extends Provider
{
    List<String> createCommands(final FormattedCommandAlias command, final CommandSender sender, final String[] args);
    
    String[] getFormatStrings(final FormattedCommandAlias command);
    
    String buildCommand(final FormattedCommandAlias command, final CommandSender sender, final String formatString, final String[] args);
}
