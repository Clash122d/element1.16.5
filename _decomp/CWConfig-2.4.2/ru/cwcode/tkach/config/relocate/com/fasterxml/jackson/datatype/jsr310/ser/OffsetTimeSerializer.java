// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Type;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.OffsetTime;

public class OffsetTimeSerializer extends JSR310FormattedSerializerBase<OffsetTime>
{
    private static final long serialVersionUID = 1L;
    public static final OffsetTimeSerializer INSTANCE;
    
    protected OffsetTimeSerializer() {
        super(OffsetTime.class);
    }
    
    protected OffsetTimeSerializer(final OffsetTimeSerializer base, final Boolean useTimestamp, final DateTimeFormatter dtf) {
        this(base, useTimestamp, null, dtf);
    }
    
    protected OffsetTimeSerializer(final OffsetTimeSerializer base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter dtf) {
        super(base, useTimestamp, useNanoseconds, dtf, null);
    }
    
    @Override
    protected OffsetTimeSerializer withFormat(final Boolean useTimestamp, final DateTimeFormatter dtf, final JsonFormat.Shape shape) {
        return new OffsetTimeSerializer(this, useTimestamp, dtf);
    }
    
    @Override
    public void serialize(final OffsetTime time, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        if (this.useTimestamp(provider)) {
            g.writeStartArray();
            this._serializeAsArrayContents(time, g, provider);
            g.writeEndArray();
        }
        else {
            final String str = (this._formatter == null) ? time.toString() : time.format(this._formatter);
            g.writeString(str);
        }
    }
    
    @Override
    public void serializeWithType(final OffsetTime value, final JsonGenerator g, final SerializerProvider provider, final TypeSerializer typeSer) throws IOException {
        final WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer.typeId(value, this.serializationShape(provider)));
        if (typeIdDef != null && typeIdDef.valueShape == JsonToken.START_ARRAY) {
            this._serializeAsArrayContents(value, g, provider);
        }
        else {
            final String str = (this._formatter == null) ? value.toString() : value.format(this._formatter);
            g.writeString(str);
        }
        typeSer.writeTypeSuffix(g, typeIdDef);
    }
    
    private final void _serializeAsArrayContents(final OffsetTime value, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        g.writeNumber(value.getHour());
        g.writeNumber(value.getMinute());
        final int secs = value.getSecond();
        final int nanos = value.getNano();
        if (secs > 0 || nanos > 0) {
            g.writeNumber(secs);
            if (nanos > 0) {
                if (this.useNanoseconds(provider)) {
                    g.writeNumber(nanos);
                }
                else {
                    g.writeNumber(value.get(ChronoField.MILLI_OF_SECOND));
                }
            }
        }
        g.writeString(value.getOffset().toString());
    }
    
    @Override
    protected JsonToken serializationShape(final SerializerProvider provider) {
        return this.useTimestamp(provider) ? JsonToken.START_ARRAY : JsonToken.VALUE_STRING;
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId, final Boolean writeNanoseconds) {
        return new OffsetTimeSerializer(this, this._useTimestamp, writeNanoseconds, this._formatter);
    }
    
    static {
        INSTANCE = new OffsetTimeSerializer();
    }
}
