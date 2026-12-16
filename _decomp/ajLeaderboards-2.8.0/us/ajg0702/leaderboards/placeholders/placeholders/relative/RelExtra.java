// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.relative;

import us.ajg0702.leaderboards.boards.StatEntry;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.Locale;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class RelExtra extends Placeholder
{
    public RelExtra(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "rel_(.*)_(.*)_([+-])([1-9][0-9]*)_extra_(.*)";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        final String board = matcher.group(1);
        final String typeRaw = matcher.group(2).toUpperCase(Locale.ROOT);
        final TimedType type = TimedType.of(typeRaw);
        if (type == null) {
            return "Invalid TimedType '" + typeRaw;
        }
        final String posneg = matcher.group(3);
        int position = Integer.parseInt(matcher.group(4));
        if (posneg.equals("-")) {
            position *= -1;
        }
        final StatEntry r = this.plugin.getTopManager().getRelative(p, position, board, type);
        if (!r.hasPlayer()) {
            return this.plugin.getMessages().getRawString("no-data.rel.value", new String[0]);
        }
        final String value = this.plugin.getTopManager().getExtra(r.getPlayerID(), matcher.group(4));
        if (value == null) {
            return this.plugin.getMessages().getRawString("no-data.rel.value", new String[0]);
        }
        return value;
    }
}
