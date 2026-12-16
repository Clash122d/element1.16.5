// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders.debug;

import java.util.Iterator;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class Rolling extends Placeholder
{
    public Rolling(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "rolling";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        final StringBuilder builder = new StringBuilder();
        for (Integer i : this.plugin.getTopManager().getRolling()) {
            String is = "" + i;
            if (is.length() == 1) {
                is = "__" + i;
            }
            else if (is.length() == 2) {
                is = "_" + i;
            }
            if (i == 0) {
                is = "___";
            }
            builder.append(is).append("-");
        }
        return builder.substring();
    }
}
