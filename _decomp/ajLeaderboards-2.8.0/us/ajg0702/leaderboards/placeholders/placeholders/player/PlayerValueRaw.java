// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.player;

import us.ajg0702.leaderboards.boards.StatEntry;
import java.text.DecimalFormat;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.Locale;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class PlayerValueRaw extends Placeholder
{
    public PlayerValueRaw(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "value_(.*)_(.*)_raw";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        final String board = matcher.group(1);
        final String typeRaw = matcher.group(2).toUpperCase(Locale.ROOT);
        final TimedType type = TimedType.of(typeRaw);
        if (type == null) {
            return "Invalid TimedType '" + typeRaw;
        }
        final StatEntry r = this.plugin.getTopManager().getStatEntry(p, board, type);
        final DecimalFormat df = new DecimalFormat("#.##");
        return df.format(r.getScore());
    }
}
