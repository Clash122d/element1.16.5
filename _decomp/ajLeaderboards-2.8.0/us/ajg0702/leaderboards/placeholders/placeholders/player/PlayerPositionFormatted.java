// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.player;

import us.ajg0702.leaderboards.boards.StatEntry;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.Locale;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class PlayerPositionFormatted extends Placeholder
{
    public PlayerPositionFormatted(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "position_(.*)_(.*)_formatted";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        final String board = matcher.group(1);
        final String typeRaw = matcher.group(2).toUpperCase(Locale.ROOT);
        final TimedType type = TimedType.of(typeRaw);
        if (type == null) {
            return "Invalid TimedType '" + typeRaw;
        }
        final int position = this.plugin.getTopManager().getStatEntry(p, board, type).getPosition();
        if (position == -3) {
            return "BDNE";
        }
        if (position == -2) {
            return this.plugin.getMessages().getString("loading.position", new String[0]);
        }
        return StatEntry.formatDouble(position);
    }
}
