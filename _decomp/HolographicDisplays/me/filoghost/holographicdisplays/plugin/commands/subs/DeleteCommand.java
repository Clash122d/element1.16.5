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

public class DeleteCommand extends HologramSubCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public DeleteCommand(final InternalHologramEditor hologramEditor) {
        super("delete", new String[] { "remove" });
        this.setMinArgs(1);
        this.setUsageArgs("<hologram>");
        this.setDescription("Deletes a hologram (cannot be undone!).");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[0]);
        this.hologramEditor.delete(hologram);
        this.hologramEditor.saveChanges(hologram, InternalHologramChangeEvent.ChangeType.DELETE);
        sender.sendMessage(ColorScheme.PRIMARY + "Hologram \"" + hologram.getName() + "\" deleted.");
    }
}
