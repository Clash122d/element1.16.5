// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.formatting;

import java.util.Iterator;
import us.ajg0702.leaderboards.Debug;
import org.jetbrains.annotations.Nullable;
import java.util.Arrays;
import us.ajg0702.leaderboards.formatting.formats.ColonTime;
import us.ajg0702.leaderboards.formatting.formats.Time;
import java.util.concurrent.ConcurrentHashMap;
import us.ajg0702.leaderboards.formatting.formats.Default;
import java.util.Map;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import java.util.List;

public class PlaceholderFormatter
{
    private final Format defaultFormat;
    private final List<Format> formats;
    private final LeaderboardPlugin plugin;
    Map<String, Format> formatCache;
    
    public PlaceholderFormatter(final LeaderboardPlugin plugin) {
        this.defaultFormat = new Default();
        this.formatCache = new ConcurrentHashMap<String, Format>();
        this.plugin = plugin;
        this.formats = Arrays.asList(new Time(plugin), new ColonTime(), this.defaultFormat);
    }
    
    public Format getFormatFor(@Nullable final String output, final String board) {
        if (output != null && output.equals("%" + board)) {
            return this.formatCache.getOrDefault(board, this.defaultFormat);
        }
        if (output != null) {
            return this.formatCache.computeIfAbsent(board, b -> {
                this.formats.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Format format2 = iterator2.next();
                    if (format2.matches(output, board)) {
                        Debug.info("[Formatter] Putting " + format2.getName() + " in formatCache for " + board + " with '" + output);
                        return format2;
                    }
                }
                Debug.info("[Formatter] No possible match for " + board + " with '" + output + "'. Using default");
                return this.defaultFormat;
            });
        }
        Format possibleMatch = this.formatCache.get(board);
        if (possibleMatch == null) {
            for (Format format : this.formats) {
                if (format.equals(this.defaultFormat)) {
                    continue;
                }
                if (!format.matches(null, board)) {
                    continue;
                }
                Debug.info("[Formatter] Putting " + format.getName() + " in formatCache for " + board);
                possibleMatch = format;
            }
        }
        if (possibleMatch == null) {
            Debug.info("[Formatter] No possible match for " + board + ". Using default");
            return this.defaultFormat;
        }
        return possibleMatch;
    }
    
    public double toDouble(final String input, final String board) throws NumberFormatException {
        return this.getFormatFor(input, board).toDouble(input);
    }
    
    public String toFormat(final double input, final String board) {
        return this.getFormatFor(null, board).toFormat(input);
    }
}
