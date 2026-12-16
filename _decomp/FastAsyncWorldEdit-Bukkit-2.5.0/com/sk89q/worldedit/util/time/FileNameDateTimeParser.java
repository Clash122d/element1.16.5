// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.time;

import javax.annotation.Nullable;
import java.time.ZoneId;
import java.util.stream.Stream;
import com.google.common.collect.Streams;
import java.util.stream.StreamSupport;
import com.sk89q.worldedit.util.io.file.MorePaths;
import java.util.regex.Matcher;
import java.time.ZonedDateTime;
import java.nio.file.Path;
import java.util.regex.Pattern;

public class FileNameDateTimeParser implements SnapshotDateTimeParser
{
    private static final FileNameDateTimeParser INSTANCE;
    private static final String SEP = "[ \\-_:]";
    private static final Pattern BASIC_FILTER;
    
    public static FileNameDateTimeParser getInstance() {
        return FileNameDateTimeParser.INSTANCE;
    }
    
    private FileNameDateTimeParser() {
    }
    
    @Nullable
    @Override
    public ZonedDateTime detectDateTime(final Path path) {
        final Matcher matcher = Streams.findLast((Stream)StreamSupport.stream(MorePaths.optimizedSpliterator(path), false).map(p -> FileNameDateTimeParser.BASIC_FILTER.matcher(p.toString())).filter(Matcher::find)).orElse(null);
        if (matcher != null) {
            final int year = matchAndParseOrZero(matcher, "year");
            final int month = matchAndParseOrZero(matcher, "month");
            final int day = matchAndParseOrZero(matcher, "day");
            final int hour = matchAndParseOrZero(matcher, "hour");
            final int minute = matchAndParseOrZero(matcher, "minute");
            final int second = matchAndParseOrZero(matcher, "second");
            return ZonedDateTime.of(year, month, day, hour, minute, second, 0, ZoneId.systemDefault());
        }
        return null;
    }
    
    private static int matchAndParseOrZero(final Matcher matcher, final String group) {
        final String match = matcher.group(group);
        if (match == null) {
            return 0;
        }
        return Integer.parseInt(match);
    }
    
    static {
        INSTANCE = new FileNameDateTimeParser();
        BASIC_FILTER = Pattern.compile("^(?<year>\\d{4})[ \\-_:](?<month>\\d{1,2})[ \\-_:](?<day>\\d{1,2})(?:[ \\-_:T](?<hour>\\d{1,2})[ \\-_:](?<minute>\\d{1,2})[ \\-_:](?<second>\\d{1,2}))?");
    }
}
