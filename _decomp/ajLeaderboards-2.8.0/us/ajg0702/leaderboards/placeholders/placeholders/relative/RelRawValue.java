// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.relative;

import us.ajg0702.leaderboards.boards.StatEntry;
import java.text.DecimalFormat;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.Locale;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class RelRawValue extends Placeholder
{
    public RelRawValue(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "rel_(.*)_(.*)_([+-])([1-9][0-9]*)_rawvalue";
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
        final DecimalFormat df = new DecimalFormat("#.##");
        return df.format(r.getScore());
    }
}
