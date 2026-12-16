// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import java.time.temporal.Temporal;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationFeature;
import java.io.IOException;
import java.time.temporal.TemporalAccessor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZonedDateTime;

public class ZonedDateTimeSerializer extends InstantSerializerBase<ZonedDateTime>
{
    private static final long serialVersionUID = 1L;
    public static final ZonedDateTimeSerializer INSTANCE;
    protected final Boolean _writeZoneId;
    
    protected ZonedDateTimeSerializer() {
        this(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }
    
    public ZonedDateTimeSerializer(final DateTimeFormatter formatter) {
        super(ZonedDateTime.class, dt -> dt.toInstant().toEpochMilli(), ChronoZonedDateTime::toEpochSecond, ZonedDateTime::getNano, formatter);
        this._writeZoneId = null;
    }
    
    protected ZonedDateTimeSerializer(final ZonedDateTimeSerializer base, final Boolean useTimestamp, final DateTimeFormatter formatter, final Boolean writeZoneId) {
        this(base, useTimestamp, base._useNanoseconds, formatter, base._shape, writeZoneId);
    }
    
    @Deprecated
    protected ZonedDateTimeSerializer(final ZonedDateTimeSerializer base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter formatter, final Boolean writeZoneId) {
        this(base, useTimestamp, useNanoseconds, formatter, base._shape, writeZoneId);
    }
    
    protected ZonedDateTimeSerializer(final ZonedDateTimeSerializer base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter formatter, final JsonFormat.Shape shape, final Boolean writeZoneId) {
        super(base, useTimestamp, useNanoseconds, formatter, shape);
        this._writeZoneId = writeZoneId;
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFormat(final Boolean useTimestamp, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        return new ZonedDateTimeSerializer(this, useTimestamp, this._useNanoseconds, formatter, shape, this._writeZoneId);
    }
    
    @Deprecated
    @Override
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId) {
        return new ZonedDateTimeSerializer(this, this._useTimestamp, this._formatter, writeZoneId);
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId, final Boolean writeNanoseconds) {
        return new ZonedDateTimeSerializer(this, this._useTimestamp, writeNanoseconds, this._formatter, writeZoneId);
    }
    
    @Override
    public void serialize(final ZonedDateTime value, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        if (!this.useTimestamp(provider) && this.shouldWriteWithZoneId(provider)) {
            g.writeString(DateTimeFormatter.ISO_ZONED_DATE_TIME.format(value));
            return;
        }
        super.serialize(value, g, provider);
    }
    
    public boolean shouldWriteWithZoneId(final SerializerProvider ctxt) {
        return (this._writeZoneId != null) ? this._writeZoneId : ctxt.isEnabled(SerializationFeature.WRITE_DATES_WITH_ZONE_ID);
    }
    
    @Override
    protected JsonToken serializationShape(final SerializerProvider provider) {
        if (!this.useTimestamp(provider) && this.shouldWriteWithZoneId(provider)) {
            return JsonToken.VALUE_STRING;
        }
        return super.serializationShape(provider);
    }
    
    static {
        INSTANCE = new ZonedDateTimeSerializer();
    }
}
