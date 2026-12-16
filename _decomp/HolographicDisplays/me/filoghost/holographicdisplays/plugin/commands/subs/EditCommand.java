// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;
import me.filoghost.holographicdisplays.plugin.format.DisplayFormat;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramCommandManager;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class EditCommand extends HologramSubCommand
{
    private final HologramCommandManager commandManager;
    private final InternalHologramEditor hologramEditor;
    
    public EditCommand(final HologramCommandManager commandManager, final InternalHologramEditor hologramEditor) {
        super("edit", new String[0]);
        this.setMinArgs(1);
        this.setUsageArgs("<hologram>");
        this.setDescription("Lists the commands to edit a hologram.");
        this.commandManager = commandManager;
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[0]);
        DisplayFormat.sendTitle(sender, "How to edit the hologram \"" + hologram.getName() + "\"");
        for (final HologramSubCommand subCommand : this.commandManager.getSubCommands()) {
            if (subCommand instanceof LineEditingCommand) {
                DisplayFormat.sendCommandDescription(sender, subCommand.getFullUsageText(context).replace("<hologram>", hologram.getName()), subCommand.getDescription(context));
            }
        }
        if (sender instanceof Player) {
            DisplayFormat.sendHoverCommandDescriptionTip((Player)sender);
        }
    }
}
