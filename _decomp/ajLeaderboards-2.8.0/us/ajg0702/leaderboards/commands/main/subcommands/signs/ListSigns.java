// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands.signs;

import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import java.util.Iterator;
import us.ajg0702.leaderboards.displays.signs.BoardSign;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class ListSigns extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public ListSigns(final LeaderboardPlugin plugin) {
        super("list", Collections.emptyList(), null, "List all created signs");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender commandSender, final String[] strings) {
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        final List<BoardSign> signs = this.plugin.getSignManager().getSigns();
        final StringBuilder s = new StringBuilder("&6Signs");
        int i = 0;
        for (final BoardSign sign : signs) {
            s.append("\n&7- &e").append("<hover:show_text:Click to teleport to this sign>").append("<click:RUN_COMMAND:/").append(label).append(" signs tp ").append(i++).append(">").append(locToString(sign.getLocation())).append(" ").append(sign.getBoard()).append(" ").append(sign.getType().lowerName()).append("</click>").append("</hover>");
        }
        if (signs.size() == 0) {
            s.append("\n&7None");
        }
        sender.sendMessage(LeaderboardPlugin.message(s.toString()));
    }
    
    private static String locToString(@Nullable final Location l) {
        if (l == null) {
            return null;
        }
        if (l.getWorld() == null) {
            return null;
        }
        return l.getWorld().getName() + ", " + l.getX() + ", " + l.getY() + ", " + l.getZ();
    }
}
