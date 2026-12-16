// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Type;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.Year;

public class YearSerializer extends JSR310FormattedSerializerBase<Year>
{
    private static final long serialVersionUID = 1L;
    public static final YearSerializer INSTANCE;
    
    protected YearSerializer() {
        this((DateTimeFormatter)null);
    }
    
    public YearSerializer(final DateTimeFormatter formatter) {
        super(Year.class, formatter);
    }
    
    protected YearSerializer(final YearSerializer base, final Boolean useTimestamp, final DateTimeFormatter formatter) {
        super(base, useTimestamp, formatter, null);
    }
    
    @Override
    protected YearSerializer withFormat(final Boolean useTimestamp, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        return new YearSerializer(this, useTimestamp, formatter);
    }
    
    @Override
    public void serialize(final Year year, final JsonGenerator generator, final SerializerProvider provider) throws IOException {
        if (this.useTimestamp(provider)) {
            generator.writeNumber(year.getValue());
        }
        else {
            final String str = (this._formatter == null) ? year.toString() : year.format(this._formatter);
            generator.writeString(str);
        }
    }
    
    @Override
    protected void _acceptTimestampVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        final JsonIntegerFormatVisitor v2 = visitor.expectIntegerFormat(typeHint);
        if (v2 != null) {
            v2.numberType(JsonParser.NumberType.LONG);
        }
    }
    
    @Override
    protected JsonToken serializationShape(final SerializerProvider provider) {
        return this.useTimestamp(provider) ? JsonToken.VALUE_NUMBER_INT : JsonToken.VALUE_STRING;
    }
    
    static {
        INSTANCE = new YearSerializer();
    }
}
