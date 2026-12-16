// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramLine;
import me.filoghost.holographicdisplays.plugin.format.DisplayFormat;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramCommandManager;

public class InfoCommand extends LineEditingCommand implements QuickEditCommand
{
    private final HologramCommandManager commandManager;
    private final InternalHologramEditor hologramEditor;
    
    public InfoCommand(final HologramCommandManager commandManager, final InternalHologramEditor hologramEditor) {
        super("info", new String[] { "details" });
        this.setMinArgs(1);
        this.setUsageArgs("<hologram>");
        this.setDescription("Lists the lines of a hologram.");
        this.commandManager = commandManager;
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[0]);
        DisplayFormat.sendTitle(sender, "Lines of the hologram \"" + hologram.getName() + "\"");
        int index = 0;
        for (final InternalHologramLine line : hologram.getLines()) {
            ++index;
            sender.sendMessage(ColorScheme.SECONDARY_BOLD + index + ColorScheme.SECONDARY_DARK + ". " + ColorScheme.SECONDARY + line.getSerializedString());
        }
        this.commandManager.sendQuickEditCommands(context, hologram);
    }
    
    @Override
    public String getActionName() {
        return "View";
    }
}
