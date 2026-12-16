// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeParseException;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalQuery;
import javax.annotation.Nullable;
import java.time.format.DateTimeFormatter;
import java.time.Instant;

public class TimestampFlag extends Flag<Instant>
{
    private static final DateTimeFormatter SERIALIZER;
    private static final DateTimeFormatter PARSER;
    
    public TimestampFlag(final String name, @Nullable final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    public TimestampFlag(final String name) {
        super(name);
    }
    
    @Override
    public Instant parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        if ("now".equalsIgnoreCase(input)) {
            return Instant.now();
        }
        try {
            final TemporalAccessor parsed = TimestampFlag.PARSER.parseBest(input, ZonedDateTime::from, LocalDateTime::from);
            if (parsed instanceof LocalDateTime) {
                return ((LocalDateTime)parsed).atZone((ZoneId)ZoneOffset.UTC).toInstant();
            }
            if (parsed instanceof ZonedDateTime) {
                return ((ZonedDateTime)parsed).toInstant();
            }
            throw new InvalidFlagFormat("Unrecognized input.");
        }
        catch (final DateTimeParseException ignored) {
            throw new InvalidFlagFormat("Expected 'now' or ISO 8601 formatted input.");
        }
    }
    
    @Override
    public Instant unmarshal(@Nullable final Object o) {
        if (o instanceof String) {
            try {
                return Instant.from(TimestampFlag.SERIALIZER.parse((CharSequence)o));
            }
            catch (final DateTimeParseException ignored) {
                return null;
            }
        }
        return null;
    }
    
    @Override
    public Object marshal(final Instant o) {
        return TimestampFlag.SERIALIZER.format(o);
    }
    
    static {
        SERIALIZER = DateTimeFormatter.ISO_DATE_TIME.withZone(ZoneOffset.UTC);
        PARSER = new DateTimeFormatterBuilder().append(DateTimeFormatter.ISO_LOCAL_DATE_TIME).optionalStart().appendOffsetId().toFormatter();
    }
}
