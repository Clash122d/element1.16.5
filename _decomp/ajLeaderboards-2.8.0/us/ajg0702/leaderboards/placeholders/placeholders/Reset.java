// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders.placeholders;

import us.ajg0702.leaderboards.TimeUtils;
import java.time.temporal.TemporalUnit;
import java.time.temporal.Temporal;
import java.time.temporal.ChronoUnit;
import java.time.LocalDateTime;
import us.ajg0702.leaderboards.boards.TimedType;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.placeholders.Placeholder;

public class Reset extends Placeholder
{
    public Reset(final LeaderboardPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public String getRegex() {
        return "reset_(.*)";
    }
    
    @Override
    public String parse(final Matcher matcher, final OfflinePlayer p) {
        final String typeRaw = matcher.group(1);
        final TimedType type = TimedType.of(typeRaw);
        if (type == null) {
            return "Invalid TimedType '" + typeRaw;
        }
        final long timeTilReset = LocalDateTime.now().until(type.getNextReset(), ChronoUnit.SECONDS);
        return TimeUtils.formatTimeSeconds(timeTilReset);
    }
}
