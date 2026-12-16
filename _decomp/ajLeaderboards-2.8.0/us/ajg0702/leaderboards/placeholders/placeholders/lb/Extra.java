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

public class Extra extends Placeholder
{
    public Extra(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "lb_(.*)_([1-9][0-9]*)_(.*)_extra_(.*)";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        final String board = matcher.group(1);
        final String typeRaw = matcher.group(3).toUpperCase(Locale.ROOT);
        final TimedType type = TimedType.of(typeRaw);
        if (type == null) {
            return "Invalid TimedType '" + typeRaw;
        }
        final StatEntry r = this.plugin.getTopManager().getStat(Integer.parseInt(matcher.group(2)), board, type);
        if (!r.hasPlayer()) {
            return this.plugin.getMessages().getRawString("no-data.extra", new String[0]);
        }
        final String value = this.plugin.getTopManager().getExtra(r.getPlayerID(), matcher.group(4));
        if (value == null) {
            return this.plugin.getMessages().getRawString("no-data.extra", new String[0]);
        }
        return value;
    }
}
