// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders;

import us.ajg0702.leaderboards.boards.StatEntry;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class Size extends Placeholder
{
    public Size(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "size_(.*)";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        final String board = matcher.group(1);
        final int size = this.plugin.getTopManager().getBoardSize(board);
        if (size == -3) {
            return "BDNE";
        }
        if (size == -2) {
            return this.plugin.getMessages().getString("loading.size", new String[0]);
        }
        return StatEntry.addCommas(size);
    }
}
