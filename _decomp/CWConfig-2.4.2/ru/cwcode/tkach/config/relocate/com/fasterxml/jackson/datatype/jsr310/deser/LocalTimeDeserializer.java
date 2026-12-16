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
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import java.util.Objects;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.LocalTime;

public class LocalTimeDeserializer extends JSR310DateTimeDeserializerBase<LocalTime>
{
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DEFAULT_FORMATTER;
    public static final LocalTimeDeserializer INSTANCE;
    protected final Boolean _readTimestampsAsNanosOverride;
    
    protected LocalTimeDeserializer() {
        this(LocalTimeDeserializer.DEFAULT_FORMATTER);
    }
    
    public LocalTimeDeserializer(final DateTimeFormatter formatter) {
        super(LocalTime.class, formatter);
        this._readTimestampsAsNanosOverride = null;
    }
    
    protected LocalTimeDeserializer(final LocalTimeDeserializer base, final Boolean leniency) {
        super(base, leniency);
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
    }
    
    protected LocalTimeDeserializer(final LocalTimeDeserializer base, final Boolean leniency, final DateTimeFormatter formatter, final JsonFormat.Shape shape, final Boolean readTimestampsAsNanosOverride) {
        super(base, leniency, formatter, shape);
        this._readTimestampsAsNanosOverride = readTimestampsAsNanosOverride;
    }
    
    @Override
    protected LocalTimeDeserializer withDateFormat(final DateTimeFormatter dtf) {
        return new LocalTimeDeserializer(this, this._isLenient, dtf, this._shape, this._readTimestampsAsNanosOverride);
    }
    
    @Override
    protected LocalTimeDeserializer withLeniency(final Boolean leniency) {
        return new LocalTimeDeserializer(this, leniency);
    }
    
    @Override
    protected JSR310DateTimeDeserializerBase<?> _withFormatOverrides(final DeserializationContext ctxt, final BeanProperty property, final JsonFormat.Value formatOverrides) {
        final LocalTimeDeserializer deser = (LocalTimeDeserializer)super._withFormatOverrides(ctxt, property, formatOverrides);
        final Boolean readTimestampsAsNanosOverride = formatOverrides.getFeature(JsonFormat.Feature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
        if (!Objects.equals(readTimestampsAsNanosOverride, deser._readTimestampsAsNanosOverride)) {
            return new LocalTimeDeserializer(deser, deser._isLenient, deser._formatter, deser._shape, readTimestampsAsNanosOverride);
        }
        return deser;
    }
    
    @Override
    public LocalTime deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
        if (parser.hasToken(JsonToken.VALUE_STRING)) {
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
            if (context.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS) && (t == JsonToken.VALUE_STRING || t == JsonToken.VALUE_EMBEDDED_OBJECT)) {
                final LocalTime parsed = this.deserialize(parser, context);
                if (parser.nextToken() != JsonToken.END_ARRAY) {
                    this.handleMissingEndArrayForSingle(parser, context);
                }
                return parsed;
            }
            if (t == JsonToken.VALUE_NUMBER_INT) {
                final int hour = parser.getIntValue();
                parser.nextToken();
                final int minute = parser.getIntValue();
                t = parser.nextToken();
                LocalTime result;
                if (t == JsonToken.END_ARRAY) {
                    result = LocalTime.of(hour, minute);
                }
                else {
                    final int second = parser.getIntValue();
                    t = parser.nextToken();
                    if (t == JsonToken.END_ARRAY) {
                        result = LocalTime.of(hour, minute, second);
                    }
                    else {
                        int partialSecond = parser.getIntValue();
                        if (partialSecond < 1000 && !this.shouldReadTimestampsAsNanoseconds(context)) {
                            partialSecond *= 1000000;
                        }
                        t = parser.nextToken();
                        if (t != JsonToken.END_ARRAY) {
                            throw context.wrongTokenException(parser, this.handledType(), JsonToken.END_ARRAY, "Expected array to end");
                        }
                        result = LocalTime.of(hour, minute, second, partialSecond);
                    }
                }
                return result;
            }
            context.reportInputMismatch(this.handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", t);
        }
        if (parser.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
            return (LocalTime)parser.getEmbeddedObject();
        }
        if (parser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            this._throwNoNumericTimestampNeedTimeZone(parser, context);
        }
        return this._handleUnexpectedToken(context, parser, "Expected array or string.", new Object[0]);
    }
    
    protected boolean shouldReadTimestampsAsNanoseconds(final DeserializationContext context) {
        return (this._readTimestampsAsNanosOverride != null) ? this._readTimestampsAsNanosOverride : context.isEnabled(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }
    
    protected LocalTime _fromString(final JsonParser p, final DeserializationContext ctxt, final String string0) throws IOException {
        final String string = string0.trim();
        if (string.length() == 0) {
            return this._fromEmptyString(p, ctxt, string);
        }
        final DateTimeFormatter format = this._formatter;
        try {
            if (format == LocalTimeDeserializer.DEFAULT_FORMATTER && string.contains("T")) {
                return LocalTime.parse(string, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            }
            return LocalTime.parse(string, format);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, e, string);
        }
    }
    
    static {
        DEFAULT_FORMATTER = DateTimeFormatter.ISO_LOCAL_TIME;
        INSTANCE = new LocalTimeDeserializer();
    }
}
