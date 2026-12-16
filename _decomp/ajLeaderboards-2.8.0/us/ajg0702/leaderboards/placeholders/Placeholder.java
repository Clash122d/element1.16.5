// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders;

import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import us.ajg0702.leaderboards.LeaderboardPlugin;

public abstract class Placeholder
{
    protected final LeaderboardPlugin plugin;
    private Pattern pattern;
    
    public Placeholder(final LeaderboardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public abstract String getRegex();
    
    public Pattern getPattern() {
        if (this.pattern == null) {
            this.pattern = Pattern.compile(this.getRegex());
        }
        return this.pattern;
    }
    
    public abstract String parse(final Matcher p0, final OfflinePlayer p1);
}
