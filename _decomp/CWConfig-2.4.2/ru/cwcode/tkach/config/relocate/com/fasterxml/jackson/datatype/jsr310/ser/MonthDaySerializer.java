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
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.MonthDay;

public class MonthDaySerializer extends JSR310FormattedSerializerBase<MonthDay>
{
    private static final long serialVersionUID = 1L;
    public static final MonthDaySerializer INSTANCE;
    
    protected MonthDaySerializer() {
        this((DateTimeFormatter)null);
    }
    
    public MonthDaySerializer(final DateTimeFormatter formatter) {
        super(MonthDay.class, formatter);
    }
    
    private MonthDaySerializer(final MonthDaySerializer base, final Boolean useTimestamp, final DateTimeFormatter formatter) {
        super(base, useTimestamp, formatter, null);
    }
    
    @Override
    protected MonthDaySerializer withFormat(final Boolean useTimestamp, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        return new MonthDaySerializer(this, useTimestamp, formatter);
    }
    
    @Override
    public void serialize(final MonthDay value, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        if (this._useTimestampExplicitOnly(provider)) {
            g.writeStartArray();
            this._serializeAsArrayContents(value, g, provider);
            g.writeEndArray();
        }
        else {
            g.writeString((this._formatter == null) ? value.toString() : value.format(this._formatter));
        }
    }
    
    @Override
    public void serializeWithType(final MonthDay value, final JsonGenerator g, final SerializerProvider provider, final TypeSerializer typeSer) throws IOException {
        final WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer.typeId(value, this.serializationShape(provider)));
        if (typeIdDef != null && typeIdDef.valueShape == JsonToken.START_ARRAY) {
            this._serializeAsArrayContents(value, g, provider);
        }
        else {
            g.writeString((this._formatter == null) ? value.toString() : value.format(this._formatter));
        }
        typeSer.writeTypeSuffix(g, typeIdDef);
    }
    
    protected void _serializeAsArrayContents(final MonthDay value, final JsonGenerator g, final SerializerProvider provider) throws IOException {
        g.writeNumber(value.getMonthValue());
        g.writeNumber(value.getDayOfMonth());
    }
    
    @Override
    protected JsonToken serializationShape(final SerializerProvider provider) {
        return this._useTimestampExplicitOnly(provider) ? JsonToken.START_ARRAY : JsonToken.VALUE_STRING;
    }
    
    static {
        INSTANCE = new MonthDaySerializer();
    }
}
