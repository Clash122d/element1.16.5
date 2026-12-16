// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.formatting.formats;

import java.util.Arrays;
import java.util.HashMap;
import us.ajg0702.leaderboards.TimeUtils;
import java.util.regex.Matcher;
import java.util.Iterator;
import us.ajg0702.leaderboards.Debug;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import us.ajg0702.leaderboards.formatting.Format;

public class Time extends Format
{
    private static final Pattern weekPattern;
    private static final Pattern dayPattern;
    private static final Pattern hourPattern;
    private static final Pattern minutePattern;
    private static final Pattern secondPattern;
    private static final Pattern fullPattern;
    private static final Map<String, String> replaces;
    private static final List<String> knownTimePlaceholders;
    public final LeaderboardPlugin plugin;
    
    public Time(@Nullable final LeaderboardPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean matches(final String output, final String placeholder) {
        if (Time.knownTimePlaceholders.contains(placeholder.toLowerCase(Locale.ROOT))) {
            return true;
        }
        if (output == null) {
            return false;
        }
        if (output.isEmpty()) {
            return false;
        }
        String temp = output.replaceAll(",", "");
        for (final Map.Entry<String, String> replacesEntry : Time.replaces.entrySet()) {
            temp = temp.replace(replacesEntry.getKey(), replacesEntry.getValue());
        }
        final boolean matches = Time.fullPattern.matcher(temp.replaceAll(" ", "")).matches();
        Debug.info("[Format: Time] '" + output + "' matches: " + matches);
        return matches;
    }
    
    @Override
    public double toDouble(final String input) {
        final String temp = input.replaceAll(",", "");
        int seconds = -1;
        seconds = getSeconds(temp, 604800, seconds, Time.weekPattern);
        seconds = getSeconds(temp, 86400, seconds, Time.dayPattern);
        seconds = getSeconds(temp, 3600, seconds, Time.hourPattern);
        seconds = getSeconds(temp, 60, seconds, Time.minutePattern);
        seconds = getSeconds(temp, 1, seconds, Time.secondPattern);
        if (seconds == -1) {
            throw new NumberFormatException("Unable to parse time from: '" + input);
        }
        return seconds;
    }
    
    private static int getSeconds(final String output, final int multiplier, int seconds, final Pattern pattern) {
        final Matcher matcher = pattern.matcher(output);
        if (matcher.find()) {
            if (seconds == -1) {
                seconds = 0;
            }
            seconds += Integer.parseInt(matcher.group(1)) * multiplier;
        }
        return seconds;
    }
    
    @Override
    public String toFormat(final double input) {
        return TimeUtils.formatTimeSeconds(Math.round(input));
    }
    
    @Override
    public String getName() {
        return "Time";
    }
    
    private boolean withSeconds() {
        return this.plugin == null || this.plugin.getAConfig().getBoolean("time-format-display-seconds");
    }
    
    static {
        weekPattern = Pattern.compile("([1-9][0-9]*)w");
        dayPattern = Pattern.compile("([1-9][0-9]*)d");
        hourPattern = Pattern.compile("([1-9][0-9]*)h");
        minutePattern = Pattern.compile("([1-9][0-9]*)m");
        secondPattern = Pattern.compile("([1-9][0-9]*)s");
        fullPattern = Pattern.compile("(([1-9][0-9]*)w)?(([1-9][0-9]*)d)?(([1-9][0-9]*)h)?(([1-9][0-9]*)m)?(([1-9][0-9]*)s)?");
        (replaces = new HashMap<String, String>()).put("week", "w");
        Time.replaces.put("weeks", "w");
        Time.replaces.put("day", "d");
        Time.replaces.put("days", "d");
        Time.replaces.put("hour", "h");
        Time.replaces.put("hours", "h");
        Time.replaces.put("minute", "m");
        Time.replaces.put("minutes", "m");
        Time.replaces.put("second", "s");
        Time.replaces.put("seconds", "s");
        knownTimePlaceholders = Arrays.asList("statistic_time_played", "statistic_time_since_death", "mbedwars_stats-play_time");
    }
}
