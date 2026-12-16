// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.util;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationSerializer;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import java.time.temporal.TemporalUnit;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.time.Duration;
import java.util.Map;

public final class DurationUtils
{
    private static final Map<String, Duration> durationMap;
    
    private DurationUtils() {
    }
    
    public static Duration parseDuration(final String time) {
        Duration duration = Duration.ZERO;
        for (final String s : time.toLowerCase().split(" ")) {
            for (final String t : DurationUtils.durationMap.keySet()) {
                if (!s.endsWith(t)) {
                    continue;
                }
                duration = duration.plus(DurationUtils.durationMap.get(t).multipliedBy(Long.parseLong(s.substring(0, s.length() - 1))));
                break;
            }
        }
        return duration;
    }
    
    public static String formatDuration(Duration duration) {
        duration = duration.truncatedTo(ChronoUnit.SECONDS);
        if (duration.toSeconds() == 0L) {
            duration = duration.plusSeconds(1L);
        }
        return DurationSerializer.serialize(duration, DurationFormats.mediumLengthRussian());
    }
    
    static {
        (durationMap = new HashMap<String, Duration>()).put("d", ChronoUnit.DAYS.getDuration());
        DurationUtils.durationMap.put("h", ChronoUnit.HOURS.getDuration());
        DurationUtils.durationMap.put("m", ChronoUnit.MINUTES.getDuration());
        DurationUtils.durationMap.put("s", ChronoUnit.SECONDS.getDuration());
    }
}
