// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.lb;

import us.ajg0702.leaderboards.boards.StatEntry;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.Locale;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

@Deprecated
public class Time extends Placeholder
{
    public Time(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "lb_(.*)_([1-9][0-9]*)_(.*)_time";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        this.plugin.timePlaceholderUsed();
        final String board = matcher.group(1);
        final String typeRaw = matcher.group(3).toUpperCase(Locale.ROOT);
        final StatEntry r = this.plugin.getTopManager().getStat(Integer.parseInt(matcher.group(2)), board, TimedType.valueOf(typeRaw));
        return r.getTime();
    }
}
