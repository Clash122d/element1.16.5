// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.api.Position;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandValidate;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class AlignCommand extends HologramSubCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public AlignCommand(final InternalHologramEditor hologramEditor) {
        super("align", new String[0]);
        this.setMinArgs(3);
        this.setUsageArgs("<X | Y | Z | XZ> <hologramToAlign> <referenceHologram>");
        this.setDescription("Aligns a hologram to another along the specified axis.");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[1]);
        final InternalHologram referenceHologram = this.hologramEditor.getExistingHologram(args[2]);
        CommandValidate.check(hologram != referenceHologram, "The holograms must not be the same.");
        final Position referencePosition = referenceHologram.getPosition();
        final Position oldPosition = hologram.getPosition();
        final String axis = args[0];
        Position newPosition;
        if (axis.equalsIgnoreCase("x")) {
            newPosition = Position.of(oldPosition.getWorldName(), referencePosition.getX(), oldPosition.getY(), oldPosition.getZ());
        }
        else if (axis.equalsIgnoreCase("y")) {
            newPosition = Position.of(oldPosition.getWorldName(), oldPosition.getX(), referencePosition.getY(), oldPosition.getZ());
        }
        else if (axis.equalsIgnoreCase("z")) {
            newPosition = Position.of(oldPosition.getWorldName(), oldPosition.getX(), oldPosition.getY(), referencePosition.getZ());
        }
        else {
            if (!axis.equalsIgnoreCase("xz")) {
                throw new CommandException("You must specify either X, Y, Z or XZ, " + axis + " is not a valid axis.");
            }
            newPosition = Position.of(oldPosition.getWorldName(), referencePosition.getX(), oldPosition.getY(), referencePosition.getZ());
        }
        hologram.setPosition(newPosition);
        this.hologramEditor.saveChanges(hologram, InternalHologramChangeEvent.ChangeType.EDIT_POSITION);
        sender.sendMessage(ColorScheme.PRIMARY + "Hologram \"" + hologram.getName() + "\" aligned to the hologram \"" + referenceHologram.getName() + "\" on the " + axis.toUpperCase() + " axis.");
    }
}
