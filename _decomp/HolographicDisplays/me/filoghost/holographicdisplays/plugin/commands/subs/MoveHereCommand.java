// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import org.bukkit.entity.Entity;
import me.filoghost.holographicdisplays.api.Position;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandValidate;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class MoveHereCommand extends HologramSubCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public MoveHereCommand(final InternalHologramEditor hologramEditor) {
        super("moveHere", new String[0]);
        this.setMinArgs(1);
        this.setUsageArgs("<hologram>");
        this.setDescription("Moves a hologram to your position.");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final Player player = CommandValidate.getPlayerSender(sender);
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[0]);
        hologram.setPosition(Position.of((Entity)player));
        this.hologramEditor.saveChanges(hologram, InternalHologramChangeEvent.ChangeType.EDIT_POSITION);
        this.hologramEditor.teleportLookingDown(player, player.getLocation());
        player.sendMessage(ColorScheme.PRIMARY + "Hologram \"" + hologram.getName() + "\" moved to your position.");
    }
}
