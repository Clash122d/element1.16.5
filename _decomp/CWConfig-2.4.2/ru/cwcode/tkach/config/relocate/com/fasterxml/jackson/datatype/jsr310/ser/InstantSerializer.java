// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.Instant;

public class InstantSerializer extends InstantSerializerBase<Instant>
{
    private static final long serialVersionUID = 1L;
    public static final InstantSerializer INSTANCE;
    
    protected InstantSerializer() {
        super(Instant.class, Instant::toEpochMilli, Instant::getEpochSecond, Instant::getNano, null);
    }
    
    @Deprecated
    protected InstantSerializer(final InstantSerializer base, final Boolean useTimestamp, final DateTimeFormatter formatter) {
        this(base, useTimestamp, base._useNanoseconds, formatter);
    }
    
    protected InstantSerializer(final InstantSerializer base, final Boolean useTimestamp, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        super(base, useTimestamp, base._useNanoseconds, formatter, shape);
    }
    
    protected InstantSerializer(final InstantSerializer base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter formatter) {
        super(base, useTimestamp, useNanoseconds, formatter);
    }
    
    @Override
    protected JSR310FormattedSerializerBase<Instant> withFormat(final Boolean useTimestamp, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        return new InstantSerializer(this, useTimestamp, formatter, shape);
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId, final Boolean writeNanoseconds) {
        return new InstantSerializer(this, this._useTimestamp, writeNanoseconds, this._formatter);
    }
    
    static {
        INSTANCE = new InstantSerializer();
    }
}
