// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub;

import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;

public class SubCommandContext extends CommandContext
{
    private final SubCommand subCommand;
    private final String subLabel;
    
    public SubCommandContext(final CommandSender sender, final String rootLabel, final String[] args, final SubCommand subCommand, final String subLabel) {
        super(sender, rootLabel, args);
        this.subCommand = subCommand;
        this.subLabel = subLabel;
    }
    
    public SubCommand getSubCommand() {
        return this.subCommand;
    }
    
    public String getSubLabel() {
        return this.subLabel;
    }
}
