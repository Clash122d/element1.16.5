// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import java.util.Iterator;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;
import me.filoghost.holographicdisplays.plugin.format.DisplayFormat;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.HologramCommandManager;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class HelpCommand extends HologramSubCommand
{
    private final HologramCommandManager commandManager;
    
    public HelpCommand(final HologramCommandManager commandManager) {
        super("help", new String[0]);
        this.setShowInHelpCommand(false);
        this.setDescription("Lists the main commands with a description.");
        this.commandManager = commandManager;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) {
        DisplayFormat.sendTitle(sender, "Holographic Displays Commands");
        for (final HologramSubCommand subCommand : this.commandManager.getSubCommands()) {
            if (subCommand.isShowInHelpCommand()) {
                DisplayFormat.sendCommandDescription(sender, subCommand.getFullUsageText(context), subCommand.getDescription(context));
            }
        }
        if (sender instanceof Player) {
            DisplayFormat.sendHoverCommandDescriptionTip((Player)sender);
        }
    }
}
