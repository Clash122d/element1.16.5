// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.debug;

import java.util.Iterator;
import us.ajg0702.leaderboards.boards.TopManager;
import java.util.logging.Level;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class Fetching extends Placeholder
{
    public Fetching(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "fetching";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        try {
            final TopManager tm = this.plugin.getTopManager();
            int add = 0;
            for (final Integer i : this.plugin.getCache().rolling) {
                if (i == null) {
                    continue;
                }
                add += i;
            }
            int rollingSize = this.plugin.getCache().rolling.size();
            if (rollingSize == 0) {
                rollingSize = 1;
            }
            return tm.getFetching() + " (" + tm.getActiveFetchers() + "+" + tm.getQueuedTasks() + " " + tm.getWorkers() + "/" + tm.getMaxFetchers() + ") " + tm.getFetchingAverage() + " " + tm.cacheTime() + " " + add / rollingSize;
        }
        catch (final Exception e) {
            this.plugin.getLogger().log(Level.WARNING, "Error while parsing fetching placeholder:", e);
            return null;
        }
    }
}
