// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class CopyCommand extends HologramSubCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public CopyCommand(final InternalHologramEditor hologramEditor) {
        super("copy", new String[0]);
        this.setMinArgs(2);
        this.setUsageArgs("<fromHologram> <toHologram>");
        this.setDescription("Copies the content from a hologram to another one, replacing it.");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final InternalHologram fromHologram = this.hologramEditor.getExistingHologram(args[0]);
        final InternalHologram toHologram = this.hologramEditor.getExistingHologram(args[1]);
        toHologram.setLines(fromHologram.getLines());
        this.hologramEditor.saveChanges(toHologram, InternalHologramChangeEvent.ChangeType.EDIT_LINES);
        sender.sendMessage(ColorScheme.PRIMARY + "Lines of hologram \"" + fromHologram.getName() + "\" copied to hologram \"" + toHologram.getName() + "\".");
    }
}
