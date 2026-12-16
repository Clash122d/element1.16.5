// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.api.Position;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.format.DisplayFormat;
import org.bukkit.entity.Entity;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandValidate;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.commands.InternalHologramEditor;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class NearCommand extends HologramSubCommand
{
    private final InternalHologramEditor hologramEditor;
    
    public NearCommand(final InternalHologramEditor hologramEditor) {
        super("near", new String[0]);
        this.setMinArgs(1);
        this.setUsageArgs("<radius>");
        this.setDescription("Get a list of near holograms.");
        this.hologramEditor = hologramEditor;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final Player player = CommandValidate.getPlayerSender(sender);
        final int radius = CommandValidate.parseInteger(args[0]);
        CommandValidate.check(radius > 0, "Radius must be at least 1.");
        final List<InternalHologram> nearHolograms = new ArrayList<InternalHologram>();
        for (final InternalHologram hologram : this.hologramEditor.getHolograms()) {
            final Position position = hologram.getPosition();
            if (position.isInSameWorld((Entity)player) && position.distance((Entity)player) <= radius) {
                nearHolograms.add(hologram);
            }
        }
        CommandValidate.check(!nearHolograms.isEmpty(), "There are no holograms in the given radius.");
        DisplayFormat.sendTitle((CommandSender)player, "Near holograms");
        for (final InternalHologram nearHologram : nearHolograms) {
            DisplayFormat.sendHologramSummary((CommandSender)player, nearHologram, false);
        }
    }
}
