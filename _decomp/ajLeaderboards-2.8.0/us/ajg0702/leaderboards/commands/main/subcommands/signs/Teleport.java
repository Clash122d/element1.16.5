// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands.signs;

import org.bukkit.Location;
import us.ajg0702.leaderboards.displays.signs.BoardSign;
import org.bukkit.entity.Player;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Teleport extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Teleport(final LeaderboardPlugin plugin) {
        super("teleport", Collections.singletonList("tp"), null, "Teleport to a signs");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender commandSender, final String[] strings) {
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (args.length < 1) {
            sender.sendMessage(LeaderboardPlugin.message("<red>This command is meant to be used by clicking on signs in <gold><hover:show_text:Click to run this command><click:RUN_COMMAND:/" + label + " signs list>/" + label + " signs list</click></hover>"));
            return;
        }
        if (!sender.isPlayer()) {
            sender.sendMessage(LeaderboardPlugin.message("<red>You must do this in game!"));
            return;
        }
        final List<BoardSign> signs = this.plugin.getSignManager().getSigns();
        final Player player = (Player)sender.getHandle();
        int signNumber;
        try {
            signNumber = Integer.parseInt(args[0]);
        }
        catch (final NumberFormatException e) {
            sender.sendMessage(LeaderboardPlugin.message("<red>Invalid sign number!"));
            return;
        }
        if (signNumber >= signs.size()) {
            sender.sendMessage(LeaderboardPlugin.message("<red>Sign number outside of sign range!"));
            return;
        }
        final BoardSign sign = signs.get(signNumber);
        final Location loc = sign.getLocation().clone();
        loc.setYaw(player.getLocation().getYaw());
        loc.setPitch(90.0f);
        loc.setX(loc.getBlockX() + 0.5);
        loc.setZ(loc.getBlockZ() + 0.5);
        player.teleport(loc);
    }
}
