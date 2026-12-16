// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramLine;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import org.bukkit.entity.Entity;
import me.filoghost.holographicdisplays.api.Position;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandValidate;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class CreateCommand extends HologramSubCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public CreateCommand(final InternalHologramEditor hologramEditor) {
        super("create", new String[0]);
        this.setMinArgs(1);
        this.setUsageArgs("<hologramName> [text]");
        this.setDescription("Creates a new hologram with the given name, that must", "be alphanumeric. The name will be used as reference to", "that hologram for editing commands.");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final Player player = CommandValidate.getPlayerSender(sender);
        final String hologramName = args[0];
        CommandValidate.check(hologramName.matches("[a-zA-Z0-9_\\-]+"), "The name must contain only alphanumeric characters, underscores and hyphens.");
        CommandValidate.check(!this.hologramEditor.hologramExists(hologramName), "A hologram with that name already exists.");
        Position spawnPosition = Position.of((Entity)player);
        final boolean moveUp = player.isOnGround();
        if (moveUp) {
            spawnPosition = spawnPosition.add(0.0, 1.2, 0.0);
        }
        final InternalHologram hologram = this.hologramEditor.create(hologramName, spawnPosition);
        InternalHologramLine line;
        if (args.length > 1) {
            final String text = Strings.joinFrom(" ", args, 1);
            line = this.hologramEditor.parseHologramLine(text);
            player.sendMessage(ColorScheme.SECONDARY_DARK + "(Change the lines with /" + context.getRootLabel() + " edit " + hologram.getName() + ")");
        }
        else {
            line = this.hologramEditor.parseHologramLine("Default hologram. Change it with " + ColorScheme.PRIMARY.toString().replace('§', '&') + "/" + context.getRootLabel() + " edit " + hologram.getName());
        }
        hologram.addLine(line);
        this.hologramEditor.saveChanges(hologram, InternalHologramChangeEvent.ChangeType.CREATE);
        this.hologramEditor.teleportLookingDown(player, player.getLocation());
        player.sendMessage(ColorScheme.PRIMARY + "Hologram named \"" + hologram.getName() + "\" created.");
        if (moveUp) {
            player.sendMessage(ColorScheme.SECONDARY_DARK + "(You were on the ground, the hologram was automatically moved up. If you use /" + context.getRootLabel() + " moveHere " + hologram.getName() + ", the hologram will be moved to your feet)");
        }
    }
}
