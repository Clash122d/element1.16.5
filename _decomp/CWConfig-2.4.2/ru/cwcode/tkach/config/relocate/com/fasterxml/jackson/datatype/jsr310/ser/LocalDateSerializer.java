// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Type;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class LocalDateSerializer extends JSR310FormattedSerializerBase<LocalDate>
{
    private static final long serialVersionUID = 1L;
    public static final LocalDateSerializer INSTANCE;
    
    protected LocalDateSerializer() {
        super(LocalDate.class);
    }
    
    protected LocalDateSerializer(final LocalDateSerializer base, final Boolean useTimestamp, final DateTimeFormatter dtf, final JsonFormat.Shape shape) {
        super(base, useTimestamp, dtf, shape);
    }
    
    public LocalDateSerializer(final DateTimeFormatter formatter) {
        super(LocalDate.class, formatter);
    }
    
    @Override
    protected LocalDateSerializer withFormat(final Boolean useTimestamp, final DateTimeFormatter dtf, final JsonFormat.Shape shape) {
        return new LocalDateSerializer(this, useTimestamp, dtf, shape);
    }
    
    @Override
    public void serialize(final LocalDate date, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        if (this.useTimestamp(provider)) {
            if (this._shape == JsonFormat.Shape.NUMBER_INT) {
                g.writeNumber(date.toEpochDay());
            }
            else {
                g.writeStartArray();
                this._serializeAsArrayContents(date, g, provider);
                g.writeEndArray();
            }
        }
        else {
            g.writeString((this._formatter == null) ? date.toString() : date.format(this._formatter));
        }
    }
    
    @Override
    public void serializeWithType(final LocalDate value, final JsonGenerator g, final SerializerProvider provider, final TypeSerializer typeSer) throws IOException {
        final WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer.typeId(value, this.serializationShape(provider)));
        final JsonToken shape = (typeIdDef == null) ? null : typeIdDef.valueShape;
        if (shape == JsonToken.START_ARRAY) {
            this._serializeAsArrayContents(value, g, provider);
        }
        else if (shape == JsonToken.VALUE_NUMBER_INT) {
            g.writeNumber(value.toEpochDay());
        }
        else {
            g.writeString((this._formatter == null) ? value.toString() : value.format(this._formatter));
        }
        typeSer.writeTypeSuffix(g, typeIdDef);
    }
    
    protected void _serializeAsArrayContents(final LocalDate value, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        g.writeNumber(value.getYear());
        g.writeNumber(value.getMonthValue());
        g.writeNumber(value.getDayOfMonth());
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        final SerializerProvider provider = visitor.getProvider();
        final boolean useTimestamp = provider != null && this.useTimestamp(provider);
        if (useTimestamp) {
            this._acceptTimestampVisitor(visitor, typeHint);
        }
        else {
            final JsonStringFormatVisitor v2 = visitor.expectStringFormat(typeHint);
            if (v2 != null) {
                v2.format(JsonValueFormat.DATE);
            }
        }
    }
    
    @Override
    protected JsonToken serializationShape(final SerializerProvider provider) {
        if (!this.useTimestamp(provider)) {
            return JsonToken.VALUE_STRING;
        }
        if (this._shape == JsonFormat.Shape.NUMBER_INT) {
            return JsonToken.VALUE_NUMBER_INT;
        }
        return JsonToken.START_ARRAY;
    }
    
    static {
        INSTANCE = new LocalDateSerializer();
    }
}
