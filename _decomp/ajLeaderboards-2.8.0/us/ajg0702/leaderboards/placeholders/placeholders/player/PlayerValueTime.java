// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.player;

import us.ajg0702.leaderboards.boards.TimedType;
import java.util.Locale;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

@Deprecated
public class PlayerValueTime extends Placeholder
{
    public PlayerValueTime(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "value_(.*)_(.*)_time";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        this.plugin.timePlaceholderUsed();
        final String board = matcher.group(1);
        final String typeRaw = matcher.group(2).toUpperCase(Locale.ROOT);
        return this.plugin.getTopManager().getStatEntry(p, board, TimedType.valueOf(typeRaw)).getTime();
    }
}
