// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import java.time.DateTimeException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import java.util.Objects;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

public class LocalDateTimeDeserializer extends JSR310DateTimeDeserializerBase<LocalDateTime>
{
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DEFAULT_FORMATTER;
    public static final LocalDateTimeDeserializer INSTANCE;
    protected final Boolean _readTimestampsAsNanosOverride;
    
    protected LocalDateTimeDeserializer() {
        this(LocalDateTimeDeserializer.DEFAULT_FORMATTER);
    }
    
    public LocalDateTimeDeserializer(final DateTimeFormatter formatter) {
        super(LocalDateTime.class, formatter);
        this._readTimestampsAsNanosOverride = null;
    }
    
    protected LocalDateTimeDeserializer(final LocalDateTimeDeserializer base, final Boolean leniency) {
        super(base, leniency);
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
    }
    
    protected LocalDateTimeDeserializer(final LocalDateTimeDeserializer base, final Boolean leniency, final DateTimeFormatter formatter, final JsonFormat.Shape shape, final Boolean readTimestampsAsNanosOverride) {
        super(base, leniency, formatter, shape);
        this._readTimestampsAsNanosOverride = readTimestampsAsNanosOverride;
    }
    
    @Override
    protected LocalDateTimeDeserializer withDateFormat(final DateTimeFormatter dtf) {
        return new LocalDateTimeDeserializer(this, this._isLenient, dtf, this._shape, this._readTimestampsAsNanosOverride);
    }
    
    @Override
    protected LocalDateTimeDeserializer withLeniency(final Boolean leniency) {
        return new LocalDateTimeDeserializer(this, leniency);
    }
    
    @Override
    protected JSR310DateTimeDeserializerBase<?> _withFormatOverrides(final DeserializationContext ctxt, final BeanProperty property, final JsonFormat.Value formatOverrides) {
        final LocalDateTimeDeserializer deser = (LocalDateTimeDeserializer)super._withFormatOverrides(ctxt, property, formatOverrides);
        final Boolean readTimestampsAsNanosOverride = formatOverrides.getFeature(JsonFormat.Feature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
        if (!Objects.equals(readTimestampsAsNanosOverride, deser._readTimestampsAsNanosOverride)) {
            return new LocalDateTimeDeserializer(deser, deser._isLenient, deser._formatter, deser._shape, readTimestampsAsNanosOverride);
        }
        return deser;
    }
    
    @Override
    public LocalDateTime deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
        if (parser.hasTokenId(6)) {
            return this._fromString(parser, context, parser.getText());
        }
        if (parser.isExpectedStartObjectToken()) {
            return this._fromString(parser, context, context.extractScalarFromObject(parser, this, this.handledType()));
        }
        if (parser.isExpectedStartArrayToken()) {
            JsonToken t = parser.nextToken();
            if (t == JsonToken.END_ARRAY) {
                return null;
            }
            if ((t == JsonToken.VALUE_STRING || t == JsonToken.VALUE_EMBEDDED_OBJECT) && context.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                final LocalDateTime parsed = this.deserialize(parser, context);
                if (parser.nextToken() != JsonToken.END_ARRAY) {
                    this.handleMissingEndArrayForSingle(parser, context);
                }
                return parsed;
            }
            if (t == JsonToken.VALUE_NUMBER_INT) {
                final int year = parser.getIntValue();
                final int month = parser.nextIntValue(-1);
                final int day = parser.nextIntValue(-1);
                final int hour = parser.nextIntValue(-1);
                final int minute = parser.nextIntValue(-1);
                t = parser.nextToken();
                LocalDateTime result;
                if (t == JsonToken.END_ARRAY) {
                    result = LocalDateTime.of(year, month, day, hour, minute);
                }
                else {
                    final int second = parser.getIntValue();
                    t = parser.nextToken();
                    if (t == JsonToken.END_ARRAY) {
                        result = LocalDateTime.of(year, month, day, hour, minute, second);
                    }
                    else {
                        int partialSecond = parser.getIntValue();
                        if (partialSecond < 1000 && !this.shouldReadTimestampsAsNanoseconds(context)) {
                            partialSecond *= 1000000;
                        }
                        if (parser.nextToken() != JsonToken.END_ARRAY) {
                            throw context.wrongTokenException(parser, this.handledType(), JsonToken.END_ARRAY, "Expected array to end");
                        }
                        result = LocalDateTime.of(year, month, day, hour, minute, second, partialSecond);
                    }
                }
                return result;
            }
            context.reportInputMismatch(this.handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", t);
        }
        if (parser.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
            return (LocalDateTime)parser.getEmbeddedObject();
        }
        if (parser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            this._throwNoNumericTimestampNeedTimeZone(parser, context);
        }
        return this._handleUnexpectedToken(context, parser, "Expected array or string.", new Object[0]);
    }
    
    protected boolean shouldReadTimestampsAsNanoseconds(final DeserializationContext context) {
        return (this._readTimestampsAsNanosOverride != null) ? this._readTimestampsAsNanosOverride : context.isEnabled(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }
    
    protected LocalDateTime _fromString(final JsonParser p, final DeserializationContext ctxt, final String string0) throws IOException {
        final String string = string0.trim();
        if (string.length() == 0) {
            return this._fromEmptyString(p, ctxt, string);
        }
        try {
            if (this._formatter != LocalDateTimeDeserializer.DEFAULT_FORMATTER || string.length() <= 10 || string.charAt(10) != 'T' || !string.endsWith("Z")) {
                return LocalDateTime.parse(string, this._formatter);
            }
            if (this.isLenient()) {
                return LocalDateTime.parse(string.substring(0, string.length() - 1), this._formatter);
            }
            final JavaType t = this.getValueType(ctxt);
            return (LocalDateTime)ctxt.handleWeirdStringValue(t.getRawClass(), string, "Should not contain offset when 'strict' mode set for property or type (enable 'lenient' handling to allow)", new Object[0]);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, e, string);
        }
    }
    
    static {
        DEFAULT_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        INSTANCE = new LocalDateTimeDeserializer();
    }
}
