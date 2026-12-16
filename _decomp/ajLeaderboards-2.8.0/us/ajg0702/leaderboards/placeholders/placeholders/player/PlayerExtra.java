// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.player;

import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class PlayerExtra extends Placeholder
{
    public PlayerExtra(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "extra_(.*)";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        final String value = this.plugin.getTopManager().getExtra(p.getUniqueId(), matcher.group(1));
        if (value == null) {
            return this.plugin.getMessages().getRawString("no-data.extra", new String[0]);
        }
        return value;
    }
}
