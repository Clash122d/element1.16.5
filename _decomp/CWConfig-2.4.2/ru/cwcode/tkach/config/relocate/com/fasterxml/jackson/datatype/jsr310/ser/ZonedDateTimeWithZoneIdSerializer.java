// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.chrono.ChronoZonedDateTime;
import java.time.ZonedDateTime;

@Deprecated
public class ZonedDateTimeWithZoneIdSerializer extends InstantSerializerBase<ZonedDateTime>
{
    private static final long serialVersionUID = 1L;
    public static final ZonedDateTimeWithZoneIdSerializer INSTANCE;
    
    protected ZonedDateTimeWithZoneIdSerializer() {
        super(ZonedDateTime.class, dt -> dt.toInstant().toEpochMilli(), ChronoZonedDateTime::toEpochSecond, ZonedDateTime::getNano, null);
    }
    
    protected ZonedDateTimeWithZoneIdSerializer(final ZonedDateTimeWithZoneIdSerializer base, final Boolean useTimestamp, final DateTimeFormatter formatter) {
        this(base, useTimestamp, null, formatter);
    }
    
    protected ZonedDateTimeWithZoneIdSerializer(final ZonedDateTimeWithZoneIdSerializer base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter formatter) {
        super(base, useTimestamp, useNanoseconds, formatter);
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFormat(final Boolean useTimestamp, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        return new ZonedDateTimeWithZoneIdSerializer(this, useTimestamp, formatter);
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId, final Boolean writeNanoseconds) {
        return new ZonedDateTimeWithZoneIdSerializer(this, this._useTimestamp, writeNanoseconds, this._formatter);
    }
    
    static {
        INSTANCE = new ZonedDateTimeWithZoneIdSerializer();
    }
}
