// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.time;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.collect.ImmutableMap;
import javax.annotation.Nonnull;
import java.util.Optional;
import java.util.regex.Matcher;
import java.time.Duration;
import java.util.regex.Pattern;
import java.time.temporal.ChronoUnit;
import java.util.Map;

public final class DurationParser
{
    private static final Map<ChronoUnit, String> UNITS_PATTERNS;
    private static final ChronoUnit[] UNITS;
    private static final String PATTERN_STRING;
    private static final Pattern PATTERN;
    
    private DurationParser() {
    }
    
    public static Duration parse(final String input) throws IllegalArgumentException {
        final Matcher matcher = DurationParser.PATTERN.matcher(input);
        while (matcher.find()) {
            if (matcher.group() != null) {
                if (matcher.group().isEmpty()) {
                    continue;
                }
                Duration duration = Duration.ZERO;
                for (int i = 0; i < DurationParser.UNITS.length; ++i) {
                    final ChronoUnit unit = DurationParser.UNITS[i];
                    final int g = i + 1;
                    if (matcher.group(g) != null && !matcher.group(g).isEmpty()) {
                        final int n = Integer.parseInt(matcher.group(g));
                        if (n > 0) {
                            duration = duration.plus(unit.getDuration().multipliedBy(n));
                        }
                    }
                }
                return duration;
            }
        }
        throw new IllegalArgumentException("unable to parse duration: " + input);
    }
    
    @Nonnull
    public static Optional<Duration> parseSafely(final String input) {
        try {
            return Optional.of(parse(input));
        }
        catch (final IllegalArgumentException ignored) {
            return Optional.empty();
        }
    }
    
    static {
        UNITS_PATTERNS = (Map)ImmutableMap.builder().put((Object)ChronoUnit.YEARS, (Object)"y(?:ear)?s?").put((Object)ChronoUnit.MONTHS, (Object)"mo(?:nth)?s?").put((Object)ChronoUnit.WEEKS, (Object)"w(?:eek)?s?").put((Object)ChronoUnit.DAYS, (Object)"d(?:ay)?s?").put((Object)ChronoUnit.HOURS, (Object)"h(?:our|r)?s?").put((Object)ChronoUnit.MINUTES, (Object)"m(?:inute|in)?s?").put((Object)ChronoUnit.SECONDS, (Object)"(?:s(?:econd|ec)?s?)?").build();
        UNITS = DurationParser.UNITS_PATTERNS.keySet().toArray(new ChronoUnit[0]);
        PATTERN_STRING = DurationParser.UNITS_PATTERNS.values().stream().map(pattern -> "(?:(\\d+)\\s*" + pattern + "[,\\s]*)?").collect((Collector<? super Object, ?, String>)Collectors.joining());
        PATTERN = Pattern.compile(DurationParser.PATTERN_STRING, 2);
    }
}
