// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramLine;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandValidate;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramCommandManager;

public class SetLineCommand extends LineEditingCommand implements QuickEditCommand
{
    private final HologramCommandManager commandManager;
    private final InternalHologramEditor hologramEditor;
    
    public SetLineCommand(final HologramCommandManager commandManager, final InternalHologramEditor hologramEditor) {
        super("setLine", new String[0]);
        this.setMinArgs(3);
        this.setUsageArgs("<hologram> <lineNumber> <newText>");
        this.setDescription("Changes a line of a hologram.");
        this.commandManager = commandManager;
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[0]);
        final String serializedLine = Strings.joinFrom(" ", args, 2);
        final int lineNumber = CommandValidate.parseInteger(args[1]);
        final int linesAmount = hologram.getLines().size();
        CommandValidate.check(lineNumber >= 1 && lineNumber <= linesAmount, "The line number must be between 1 and " + linesAmount + ".");
        final int index = lineNumber - 1;
        final InternalHologramLine line = this.hologramEditor.parseHologramLine(serializedLine);
        hologram.setLine(index, line);
        this.hologramEditor.saveChanges(hologram, InternalHologramChangeEvent.ChangeType.EDIT_LINES);
        sender.sendMessage(ColorScheme.PRIMARY + "Line " + lineNumber + " changed.");
        this.commandManager.sendQuickEditCommands(context, hologram);
    }
    
    @Override
    public String getActionName() {
        return "Set";
    }
}
