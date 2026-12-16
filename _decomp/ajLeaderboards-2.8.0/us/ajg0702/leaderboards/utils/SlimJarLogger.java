// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import java.text.MessageFormat;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.libs.slimjar.logging.ProcessLogger;

public class SlimJarLogger implements ProcessLogger
{
    private final LeaderboardPlugin plugin;
    
    public SlimJarLogger(final LeaderboardPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void log(final String message, final Object... args) {
        this.plugin.getLogger().info(MessageFormat.format(message, args));
    }
    
    @Override
    public void debug(final String message, final Object... args) {
        super.debug(message, args);
    }
}
