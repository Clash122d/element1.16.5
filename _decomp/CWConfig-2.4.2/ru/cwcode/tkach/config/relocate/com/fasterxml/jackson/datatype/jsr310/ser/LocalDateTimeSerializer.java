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
import java.time.LocalDateTime;

public class LocalDateTimeSerializer extends JSR310FormattedSerializerBase<LocalDateTime>
{
    private static final long serialVersionUID = 1L;
    public static final LocalDateTimeSerializer INSTANCE;
    
    protected LocalDateTimeSerializer() {
        this((DateTimeFormatter)null);
    }
    
    public LocalDateTimeSerializer(final DateTimeFormatter f) {
        super(LocalDateTime.class, f);
    }
    
    protected LocalDateTimeSerializer(final LocalDateTimeSerializer base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter f) {
        super(base, useTimestamp, useNanoseconds, f, null);
    }
    
    @Override
    protected JSR310FormattedSerializerBase<LocalDateTime> withFormat(final Boolean useTimestamp, final DateTimeFormatter f, final JsonFormat.Shape shape) {
        return new LocalDateTimeSerializer(this, useTimestamp, this._useNanoseconds, f);
    }
    
    protected DateTimeFormatter _defaultFormatter() {
        return DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    }
    
    @Override
    public void serialize(final LocalDateTime value, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        if (this.useTimestamp(provider)) {
            g.writeStartArray();
            this._serializeAsArrayContents(value, g, provider);
            g.writeEndArray();
        }
        else {
            DateTimeFormatter dtf = this._formatter;
            if (dtf == null) {
                dtf = this._defaultFormatter();
            }
            g.writeString(value.format(dtf));
        }
    }
    
    @Override
    public void serializeWithType(final LocalDateTime value, final JsonGenerator g, final SerializerProvider provider, final TypeSerializer typeSer) throws IOException {
        final WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer.typeId(value, this.serializationShape(provider)));
        if (typeIdDef != null && typeIdDef.valueShape == JsonToken.START_ARRAY) {
            this._serializeAsArrayContents(value, g, provider);
        }
        else {
            DateTimeFormatter dtf = this._formatter;
            if (dtf == null) {
                dtf = this._defaultFormatter();
            }
            g.writeString(value.format(dtf));
        }
        typeSer.writeTypeSuffix(g, typeIdDef);
    }
    
    private final void _serializeAsArrayContents(final LocalDateTime value, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        g.writeNumber(value.getYear());
        g.writeNumber(value.getMonthValue());
        g.writeNumber(value.getDayOfMonth());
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
    }
    
    @Override
    protected JsonToken serializationShape(final SerializerProvider provider) {
        return this.useTimestamp(provider) ? JsonToken.START_ARRAY : JsonToken.VALUE_STRING;
    }
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId, final Boolean writeNanoseconds) {
        return new LocalDateTimeSerializer(this, this._useTimestamp, writeNanoseconds, this._formatter);
    }
    
    static {
        INSTANCE = new LocalDateTimeSerializer();
    }
}
