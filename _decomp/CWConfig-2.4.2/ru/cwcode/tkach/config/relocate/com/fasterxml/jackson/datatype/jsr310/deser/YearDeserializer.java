// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.time.DateTimeException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.io.NumberInput;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.StreamReadCapability;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.Year;

public class YearDeserializer extends JSR310DateTimeDeserializerBase<Year>
{
    private static final long serialVersionUID = 1L;
    public static final YearDeserializer INSTANCE;
    
    public YearDeserializer() {
        this((DateTimeFormatter)null);
    }
    
    public YearDeserializer(final DateTimeFormatter formatter) {
        super(Year.class, formatter);
    }
    
    protected YearDeserializer(final YearDeserializer base, final Boolean leniency) {
        super(base, leniency);
    }
    
    public YearDeserializer(final YearDeserializer base, final Boolean leniency, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        super(base, leniency, formatter, shape);
    }
    
    @Override
    protected YearDeserializer withDateFormat(final DateTimeFormatter dtf) {
        return new YearDeserializer(this, this._isLenient, dtf, this._shape);
    }
    
    @Override
    protected YearDeserializer withLeniency(final Boolean leniency) {
        return new YearDeserializer(this, leniency);
    }
    
    @Override
    public Year deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
        final JsonToken t = parser.currentToken();
        if (t == JsonToken.VALUE_STRING) {
            return this._fromString(parser, context, parser.getText());
        }
        if (t == JsonToken.START_OBJECT) {
            return this._fromString(parser, context, context.extractScalarFromObject(parser, this, this.handledType()));
        }
        if (t == JsonToken.VALUE_NUMBER_INT) {
            return this._fromNumber(context, parser.getIntValue());
        }
        if (t == JsonToken.VALUE_EMBEDDED_OBJECT) {
            return (Year)parser.getEmbeddedObject();
        }
        if (parser.hasToken(JsonToken.START_ARRAY)) {
            return this._deserializeFromArray(parser, context);
        }
        return this._handleUnexpectedToken(context, parser, JsonToken.VALUE_STRING, JsonToken.VALUE_NUMBER_INT);
    }
    
    protected Year _fromString(final JsonParser p, final DeserializationContext ctxt, final String string0) throws IOException {
        final String string = string0.trim();
        if (string.length() == 0) {
            return this._fromEmptyString(p, ctxt, string);
        }
        if (ctxt.isEnabled(StreamReadCapability.UNTYPED_SCALARS) && this._isValidTimestampString(string)) {
            return this._fromNumber(ctxt, NumberInput.parseInt(string));
        }
        try {
            if (this._formatter == null) {
                return Year.parse(string);
            }
            return Year.parse(string, this._formatter);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, e, string);
        }
    }
    
    protected Year _fromNumber(final DeserializationContext ctxt, final int value) {
        return Year.of(value);
    }
    
    static {
        INSTANCE = new YearDeserializer();
    }
}
