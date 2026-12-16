// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import java.time.DateTimeException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.cfg.CoercionAction;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class LocalDateDeserializer extends JSR310DateTimeDeserializerBase<LocalDate>
{
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DEFAULT_FORMATTER;
    public static final LocalDateDeserializer INSTANCE;
    
    protected LocalDateDeserializer() {
        this(LocalDateDeserializer.DEFAULT_FORMATTER);
    }
    
    public LocalDateDeserializer(final DateTimeFormatter dtf) {
        super(LocalDate.class, dtf);
    }
    
    public LocalDateDeserializer(final LocalDateDeserializer base, final DateTimeFormatter dtf) {
        super(base, dtf);
    }
    
    protected LocalDateDeserializer(final LocalDateDeserializer base, final Boolean leniency) {
        super(base, leniency);
    }
    
    protected LocalDateDeserializer(final LocalDateDeserializer base, final JsonFormat.Shape shape) {
        super(base, shape);
    }
    
    @Override
    protected LocalDateDeserializer withDateFormat(final DateTimeFormatter dtf) {
        return new LocalDateDeserializer(this, dtf);
    }
    
    @Override
    protected LocalDateDeserializer withLeniency(final Boolean leniency) {
        return new LocalDateDeserializer(this, leniency);
    }
    
    @Override
    protected LocalDateDeserializer withShape(final JsonFormat.Shape shape) {
        return new LocalDateDeserializer(this, shape);
    }
    
    @Override
    public LocalDate deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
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
            if (context.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS) && (t == JsonToken.VALUE_STRING || t == JsonToken.VALUE_EMBEDDED_OBJECT)) {
                final LocalDate parsed = this.deserialize(parser, context);
                if (parser.nextToken() != JsonToken.END_ARRAY) {
                    this.handleMissingEndArrayForSingle(parser, context);
                }
                return parsed;
            }
            if (t == JsonToken.VALUE_NUMBER_INT) {
                final int year = parser.getIntValue();
                final int month = parser.nextIntValue(-1);
                final int day = parser.nextIntValue(-1);
                if (parser.nextToken() != JsonToken.END_ARRAY) {
                    throw context.wrongTokenException(parser, this.handledType(), JsonToken.END_ARRAY, "Expected array to end");
                }
                return LocalDate.of(year, month, day);
            }
            else {
                context.reportInputMismatch(this.handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", t);
            }
        }
        if (parser.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
            return (LocalDate)parser.getEmbeddedObject();
        }
        if (!parser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            return this._handleUnexpectedToken(context, parser, "Expected array or string.", new Object[0]);
        }
        final CoercionAction act = context.findCoercionAction(this.logicalType(), this._valueClass, CoercionInputShape.Integer);
        this._checkCoercionFail(context, act, this.handledType(), parser.getLongValue(), "Integer value (" + parser.getLongValue() + ")");
        if (this._shape == JsonFormat.Shape.NUMBER_INT || this.isLenient()) {
            return LocalDate.ofEpochDay(parser.getLongValue());
        }
        return this._failForNotLenient(parser, context, JsonToken.VALUE_STRING);
    }
    
    protected LocalDate _fromString(final JsonParser p, final DeserializationContext ctxt, final String string0) throws IOException {
        final String string = string0.trim();
        if (string.length() == 0) {
            return this._fromEmptyString(p, ctxt, string);
        }
        try {
            final DateTimeFormatter format = this._formatter;
            if (format != LocalDateDeserializer.DEFAULT_FORMATTER || string.length() <= 10 || string.charAt(10) != 'T') {
                return LocalDate.parse(string, format);
            }
            if (!this.isLenient()) {
                final JavaType t = this.getValueType(ctxt);
                return (LocalDate)ctxt.handleWeirdStringValue(t.getRawClass(), string, "Should not contain time component when 'strict' mode set for property or type (enable 'lenient' handling to allow)", new Object[0]);
            }
            if (string.endsWith("Z")) {
                return LocalDate.parse(string.substring(0, string.length() - 1), DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            }
            return LocalDate.parse(string, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, e, string);
        }
    }
    
    static {
        DEFAULT_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
        INSTANCE = new LocalDateDeserializer();
    }
}
