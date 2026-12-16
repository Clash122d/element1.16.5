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
import java.time.MonthDay;

public class MonthDayDeserializer extends JSR310DateTimeDeserializerBase<MonthDay>
{
    private static final long serialVersionUID = 1L;
    public static final MonthDayDeserializer INSTANCE;
    
    public MonthDayDeserializer() {
        this((DateTimeFormatter)null);
    }
    
    public MonthDayDeserializer(final DateTimeFormatter formatter) {
        super(MonthDay.class, formatter);
    }
    
    protected MonthDayDeserializer(final MonthDayDeserializer base, final Boolean leniency) {
        super(base, leniency);
    }
    
    protected MonthDayDeserializer(final MonthDayDeserializer base, final Boolean leniency, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        super(base, leniency, formatter, shape);
    }
    
    @Override
    protected MonthDayDeserializer withLeniency(final Boolean leniency) {
        return new MonthDayDeserializer(this, leniency);
    }
    
    @Override
    protected MonthDayDeserializer withDateFormat(final DateTimeFormatter dtf) {
        return new MonthDayDeserializer(this, this._isLenient, dtf, this._shape);
    }
    
    @Override
    public MonthDay deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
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
                final MonthDay parsed = this.deserialize(parser, context);
                if (parser.nextToken() != JsonToken.END_ARRAY) {
                    this.handleMissingEndArrayForSingle(parser, context);
                }
                return parsed;
            }
            if (t != JsonToken.VALUE_NUMBER_INT) {
                ((JSR310DeserializerBase<Object>)this)._reportWrongToken(context, JsonToken.VALUE_NUMBER_INT, "month");
            }
            final int month = parser.getIntValue();
            int day = parser.nextIntValue(-1);
            if (day == -1) {
                if (!parser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
                    ((JSR310DeserializerBase<Object>)this)._reportWrongToken(context, JsonToken.VALUE_NUMBER_INT, "day");
                }
                day = parser.getIntValue();
            }
            if (parser.nextToken() != JsonToken.END_ARRAY) {
                throw context.wrongTokenException(parser, this.handledType(), JsonToken.END_ARRAY, "Expected array to end");
            }
            return MonthDay.of(month, day);
        }
        else {
            if (parser.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
                return (MonthDay)parser.getEmbeddedObject();
            }
            return this._handleUnexpectedToken(context, parser, JsonToken.VALUE_STRING, JsonToken.START_ARRAY);
        }
    }
    
    protected MonthDay _fromString(final JsonParser p, final DeserializationContext ctxt, final String string0) throws IOException {
        final String string = string0.trim();
        if (string.length() == 0) {
            return this._fromEmptyString(p, ctxt, string);
        }
        try {
            if (this._formatter == null) {
                return MonthDay.parse(string);
            }
            return MonthDay.parse(string, this._formatter);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, e, string);
        }
    }
    
    static {
        INSTANCE = new MonthDayDeserializer();
    }
}
