// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.OffsetDateTime;

public class OffsetDateTimeSerializer extends InstantSerializerBase<OffsetDateTime>
{
    private static final long serialVersionUID = 1L;
    public static final OffsetDateTimeSerializer INSTANCE;
    
    protected OffsetDateTimeSerializer() {
        super(OffsetDateTime.class, dt -> dt.toInstant().toEpochMilli(), OffsetDateTime::toEpochSecond, OffsetDateTime::getNano, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }
    
    @Deprecated
    protected OffsetDateTimeSerializer(final OffsetDateTimeSerializer base, final Boolean useTimestamp, final DateTimeFormatter formatter) {
        this(base, useTimestamp, base._useNanoseconds, formatter);
    }
    
    protected OffsetDateTimeSerializer(final OffsetDateTimeSerializer base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter formatter) {
        super(base, useTimestamp, useNanoseconds, formatter);
    }
    
    public OffsetDateTimeSerializer(final OffsetDateTimeSerializer base, final Boolean useTimestamp, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        super(base, useTimestamp, base._useNanoseconds, formatter, shape);
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFormat(final Boolean useTimestamp, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        return new OffsetDateTimeSerializer(this, useTimestamp, formatter, shape);
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId, final Boolean writeNanoseconds) {
        return new OffsetDateTimeSerializer(this, this._useTimestamp, writeNanoseconds, this._formatter);
    }
    
    static {
        INSTANCE = new OffsetDateTimeSerializer();
    }
}
