// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandValidate;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class TeleportCommand extends HologramSubCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public TeleportCommand(final InternalHologramEditor hologramEditor) {
        super("teleport", new String[] { "tp" });
        this.setMinArgs(1);
        this.setUsageArgs("<hologram>");
        this.setDescription("Teleports to a hologram.");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final Player player = CommandValidate.getPlayerSender(sender);
        final InternalHologram hologram = this.hologramEditor.getExistingHologram(args[0]);
        this.hologramEditor.teleportLookingDown(player, hologram.getPosition().toLocation());
        player.sendMessage(ColorScheme.PRIMARY + "Teleported to the hologram \"" + hologram.getName() + "\".");
    }
}
