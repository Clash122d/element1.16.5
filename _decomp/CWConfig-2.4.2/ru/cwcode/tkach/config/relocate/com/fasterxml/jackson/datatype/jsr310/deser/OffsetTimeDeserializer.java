// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.time.DateTimeException;
import java.io.IOException;
import java.time.ZoneOffset;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import java.util.Objects;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.OffsetTime;

public class OffsetTimeDeserializer extends JSR310DateTimeDeserializerBase<OffsetTime>
{
    private static final long serialVersionUID = 1L;
    public static final OffsetTimeDeserializer INSTANCE;
    protected final Boolean _readTimestampsAsNanosOverride;
    
    protected OffsetTimeDeserializer() {
        this(DateTimeFormatter.ISO_OFFSET_TIME);
    }
    
    protected OffsetTimeDeserializer(final DateTimeFormatter dtf) {
        super(OffsetTime.class, dtf);
        this._readTimestampsAsNanosOverride = null;
    }
    
    protected OffsetTimeDeserializer(final OffsetTimeDeserializer base, final Boolean leniency) {
        super(base, leniency);
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
    }
    
    protected OffsetTimeDeserializer(final OffsetTimeDeserializer base, final Boolean leniency, final DateTimeFormatter formatter, final JsonFormat.Shape shape, final Boolean readTimestampsAsNanosOverride) {
        super(base, leniency, formatter, shape);
        this._readTimestampsAsNanosOverride = readTimestampsAsNanosOverride;
    }
    
    @Override
    protected OffsetTimeDeserializer withDateFormat(final DateTimeFormatter dtf) {
        return new OffsetTimeDeserializer(this, this._isLenient, dtf, this._shape, this._readTimestampsAsNanosOverride);
    }
    
    @Override
    protected OffsetTimeDeserializer withLeniency(final Boolean leniency) {
        return new OffsetTimeDeserializer(this, leniency);
    }
    
    @Override
    protected JSR310DateTimeDeserializerBase<?> _withFormatOverrides(final DeserializationContext ctxt, final BeanProperty property, final JsonFormat.Value formatOverrides) {
        final OffsetTimeDeserializer deser = (OffsetTimeDeserializer)super._withFormatOverrides(ctxt, property, formatOverrides);
        final Boolean readTimestampsAsNanosOverride = formatOverrides.getFeature(JsonFormat.Feature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
        if (!Objects.equals(readTimestampsAsNanosOverride, deser._readTimestampsAsNanosOverride)) {
            return new OffsetTimeDeserializer(deser, deser._isLenient, deser._formatter, deser._shape, readTimestampsAsNanosOverride);
        }
        return deser;
    }
    
    @Override
    public OffsetTime deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
        if (parser.hasToken(JsonToken.VALUE_STRING)) {
            return this._fromString(parser, context, parser.getText());
        }
        if (parser.isExpectedStartObjectToken()) {
            return this._fromString(parser, context, context.extractScalarFromObject(parser, this, this.handledType()));
        }
        if (!parser.isExpectedStartArrayToken()) {
            if (parser.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
                return (OffsetTime)parser.getEmbeddedObject();
            }
            if (parser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
                this._throwNoNumericTimestampNeedTimeZone(parser, context);
            }
            throw context.wrongTokenException(parser, this.handledType(), JsonToken.START_ARRAY, "Expected array or string.");
        }
        else {
            JsonToken t = parser.nextToken();
            if (t != JsonToken.VALUE_NUMBER_INT) {
                if (t == JsonToken.END_ARRAY) {
                    return null;
                }
                if ((t == JsonToken.VALUE_STRING || t == JsonToken.VALUE_EMBEDDED_OBJECT) && context.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                    final OffsetTime parsed = this.deserialize(parser, context);
                    if (parser.nextToken() != JsonToken.END_ARRAY) {
                        this.handleMissingEndArrayForSingle(parser, context);
                    }
                    return parsed;
                }
                context.reportInputMismatch(this.handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", t);
            }
            final int hour = parser.getIntValue();
            int minute = parser.nextIntValue(-1);
            if (minute == -1) {
                t = parser.getCurrentToken();
                if (t == JsonToken.END_ARRAY) {
                    return null;
                }
                if (t != JsonToken.VALUE_NUMBER_INT) {
                    ((JSR310DeserializerBase<Object>)this)._reportWrongToken(context, JsonToken.VALUE_NUMBER_INT, "minutes");
                }
                minute = parser.getIntValue();
            }
            int partialSecond = 0;
            int second = 0;
            if (parser.nextToken() == JsonToken.VALUE_NUMBER_INT) {
                second = parser.getIntValue();
                if (parser.nextToken() == JsonToken.VALUE_NUMBER_INT) {
                    partialSecond = parser.getIntValue();
                    if (partialSecond < 1000 && !this.shouldReadTimestampsAsNanoseconds(context)) {
                        partialSecond *= 1000000;
                    }
                    parser.nextToken();
                }
            }
            if (parser.getCurrentToken() == JsonToken.VALUE_STRING) {
                final OffsetTime result = OffsetTime.of(hour, minute, second, partialSecond, ZoneOffset.of(parser.getText()));
                if (parser.nextToken() != JsonToken.END_ARRAY) {
                    ((JSR310DeserializerBase<Object>)this)._reportWrongToken(context, JsonToken.END_ARRAY, "timezone");
                }
                return result;
            }
            throw context.wrongTokenException(parser, this.handledType(), JsonToken.VALUE_STRING, "Expected string for TimeZone after numeric values");
        }
    }
    
    protected boolean shouldReadTimestampsAsNanoseconds(final DeserializationContext context) {
        return (this._readTimestampsAsNanosOverride != null) ? this._readTimestampsAsNanosOverride : context.isEnabled(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }
    
    protected OffsetTime _fromString(final JsonParser p, final DeserializationContext ctxt, final String string0) throws IOException {
        final String string = string0.trim();
        if (string.length() == 0) {
            return this._fromEmptyString(p, ctxt, string);
        }
        try {
            return OffsetTime.parse(string, this._formatter);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, e, string);
        }
    }
    
    static {
        INSTANCE = new OffsetTimeDeserializer();
    }
}
