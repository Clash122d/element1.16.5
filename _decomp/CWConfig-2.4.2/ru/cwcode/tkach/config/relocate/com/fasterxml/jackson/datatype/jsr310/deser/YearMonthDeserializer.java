// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.time.DateTimeException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.YearMonth;

public class YearMonthDeserializer extends JSR310DateTimeDeserializerBase<YearMonth>
{
    private static final long serialVersionUID = 1L;
    public static final YearMonthDeserializer INSTANCE;
    
    public YearMonthDeserializer() {
        this(DateTimeFormatter.ofPattern("u-MM"));
    }
    
    public YearMonthDeserializer(final DateTimeFormatter formatter) {
        super(YearMonth.class, formatter);
    }
    
    protected YearMonthDeserializer(final YearMonthDeserializer base, final Boolean leniency) {
        super(base, leniency);
    }
    
    public YearMonthDeserializer(final YearMonthDeserializer base, final Boolean leniency, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        super(base, leniency, formatter, shape);
    }
    
    @Override
    protected YearMonthDeserializer withDateFormat(final DateTimeFormatter dtf) {
        return new YearMonthDeserializer(this, this._isLenient, dtf, this._shape);
    }
    
    @Override
    protected YearMonthDeserializer withLeniency(final Boolean leniency) {
        return new YearMonthDeserializer(this, leniency);
    }
    
    @Override
    public YearMonth deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
        if (parser.hasToken(JsonToken.VALUE_STRING)) {
            return this._fromString(parser, context, parser.getText());
        }
        if (parser.isExpectedStartObjectToken()) {
            return this._fromString(parser, context, context.extractScalarFromObject(parser, this, this.handledType()));
        }
        if (parser.isExpectedStartArrayToken()) {
            final JsonToken t = parser.nextToken();
            if (t == JsonToken.END_ARRAY) {
                return null;
            }
            if ((t == JsonToken.VALUE_STRING || t == JsonToken.VALUE_EMBEDDED_OBJECT) && context.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                final YearMonth parsed = this.deserialize(parser, context);
                if (parser.nextToken() != JsonToken.END_ARRAY) {
                    this.handleMissingEndArrayForSingle(parser, context);
                }
                return parsed;
            }
            if (t != JsonToken.VALUE_NUMBER_INT) {
                ((JSR310DeserializerBase<Object>)this)._reportWrongToken(context, JsonToken.VALUE_NUMBER_INT, "years");
            }
            final int year = parser.getIntValue();
            int month = parser.nextIntValue(-1);
            if (month == -1) {
                if (!parser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
                    ((JSR310DeserializerBase<Object>)this)._reportWrongToken(context, JsonToken.VALUE_NUMBER_INT, "months");
                }
                month = parser.getIntValue();
            }
            if (parser.nextToken() != JsonToken.END_ARRAY) {
                throw context.wrongTokenException(parser, this.handledType(), JsonToken.END_ARRAY, "Expected array to end");
            }
            return YearMonth.of(year, month);
        }
        else {
            if (parser.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
                return (YearMonth)parser.getEmbeddedObject();
            }
            return this._handleUnexpectedToken(context, parser, JsonToken.VALUE_STRING, JsonToken.START_ARRAY);
        }
    }
    
    protected YearMonth _fromString(final JsonParser p, final DeserializationContext ctxt, final String string0) throws IOException {
        final String string = string0.trim();
        if (string.length() == 0) {
            return this._fromEmptyString(p, ctxt, string);
        }
        try {
            return YearMonth.parse(string, this._formatter);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, e, string);
        }
    }
    
    static {
        INSTANCE = new YearMonthDeserializer();
    }
}
