// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.type.LogicalType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationFeature;
import java.time.DateTimeException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.io.NumberInput;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.StreamReadCapability;
import java.io.IOException;
import java.math.BigDecimal;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import java.util.function.BiFunction;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.DecimalUtils;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import java.util.Objects;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import java.time.Duration;

public class DurationDeserializer extends JSR310DeserializerBase<Duration> implements ContextualDeserializer
{
    private static final long serialVersionUID = 1L;
    public static final DurationDeserializer INSTANCE;
    protected final DurationUnitConverter _durationUnitConverter;
    protected final Boolean _readTimestampsAsNanosOverride;
    
    public DurationDeserializer() {
        super(Duration.class);
        this._durationUnitConverter = null;
        this._readTimestampsAsNanosOverride = null;
    }
    
    protected DurationDeserializer(final DurationDeserializer base, final Boolean leniency) {
        super(base, leniency);
        this._durationUnitConverter = base._durationUnitConverter;
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
    }
    
    protected DurationDeserializer(final DurationDeserializer base, final DurationUnitConverter converter) {
        super(base, base._isLenient);
        this._durationUnitConverter = converter;
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
    }
    
    protected DurationDeserializer(final DurationDeserializer base, final Boolean leniency, final DurationUnitConverter converter, final Boolean readTimestampsAsNanosOverride) {
        super(base, leniency);
        this._durationUnitConverter = converter;
        this._readTimestampsAsNanosOverride = readTimestampsAsNanosOverride;
    }
    
    @Override
    protected DurationDeserializer withLeniency(final Boolean leniency) {
        return new DurationDeserializer(this, leniency);
    }
    
    protected DurationDeserializer withConverter(final DurationUnitConverter converter) {
        return new DurationDeserializer(this, converter);
    }
    
    @Override
    public JsonDeserializer<?> createContextual(final DeserializationContext ctxt, final BeanProperty property) throws JsonMappingException {
        final JsonFormat.Value format = this.findFormatOverrides(ctxt, property, this.handledType());
        final DurationDeserializer deser = this;
        boolean leniency = this._isLenient;
        DurationUnitConverter unitConverter = this._durationUnitConverter;
        Boolean timestampsAsNanosOverride = this._readTimestampsAsNanosOverride;
        if (format != null) {
            if (format.hasLenient()) {
                leniency = format.getLenient();
            }
            if (format.hasPattern()) {
                final String pattern = format.getPattern();
                unitConverter = DurationUnitConverter.from(pattern);
                if (unitConverter == null) {
                    ctxt.reportBadDefinition(this.getValueType(ctxt), String.format("Bad 'pattern' definition (\"%s\") for `Duration`: expected one of [%s]", pattern, DurationUnitConverter.descForAllowed()));
                }
            }
            timestampsAsNanosOverride = format.getFeature(JsonFormat.Feature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
        }
        if (leniency != this._isLenient || !Objects.equals(unitConverter, this._durationUnitConverter) || !Objects.equals(timestampsAsNanosOverride, this._readTimestampsAsNanosOverride)) {
            return new DurationDeserializer(this, leniency, unitConverter, timestampsAsNanosOverride);
        }
        return deser;
    }
    
    @Override
    public Duration deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
        switch (parser.currentTokenId()) {
            case 8: {
                final BigDecimal value = parser.getDecimalValue();
                return DecimalUtils.extractSecondsAndNanos(value, (BiFunction<Long, Integer, Duration>)Duration::ofSeconds);
            }
            case 7: {
                return this._fromTimestamp(context, parser.getLongValue());
            }
            case 6: {
                return this._fromString(parser, context, parser.getText());
            }
            case 1: {
                return this._fromString(parser, context, context.extractScalarFromObject(parser, this, this.handledType()));
            }
            case 12: {
                return (Duration)parser.getEmbeddedObject();
            }
            case 3: {
                return this._deserializeFromArray(parser, context);
            }
            default: {
                return this._handleUnexpectedToken(context, parser, JsonToken.VALUE_STRING, JsonToken.VALUE_NUMBER_INT, JsonToken.VALUE_NUMBER_FLOAT);
            }
        }
    }
    
    protected Duration _fromString(final JsonParser parser, final DeserializationContext ctxt, final String value0) throws IOException {
        final String value = value0.trim();
        if (value.length() == 0) {
            return this._fromEmptyString(parser, ctxt, value);
        }
        if (ctxt.isEnabled(StreamReadCapability.UNTYPED_SCALARS) && this._isValidTimestampString(value)) {
            return this._fromTimestamp(ctxt, NumberInput.parseLong(value));
        }
        try {
            return Duration.parse(value);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, e, value);
        }
    }
    
    protected Duration _fromTimestamp(final DeserializationContext ctxt, final long ts) {
        if (this._durationUnitConverter != null) {
            return this._durationUnitConverter.convert(ts);
        }
        if (this.shouldReadTimestampsAsNanoseconds(ctxt)) {
            return Duration.ofSeconds(ts);
        }
        return Duration.ofMillis(ts);
    }
    
    protected boolean shouldReadTimestampsAsNanoseconds(final DeserializationContext context) {
        return (this._readTimestampsAsNanosOverride != null) ? this._readTimestampsAsNanosOverride : context.isEnabled(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }
    
    static {
        INSTANCE = new DurationDeserializer();
    }
}
