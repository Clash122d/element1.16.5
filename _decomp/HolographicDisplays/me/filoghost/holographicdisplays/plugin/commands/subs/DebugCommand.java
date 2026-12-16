// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class DebugCommand extends HologramSubCommand
{
    public DebugCommand() {
        super("debug", new String[0]);
        this.setShowInHelpCommand(false);
        this.setDescription("Displays information useful for debugging.");
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) {
        sender.sendMessage(ColorScheme.ERROR + "This command is currently unused.");
    }
}
