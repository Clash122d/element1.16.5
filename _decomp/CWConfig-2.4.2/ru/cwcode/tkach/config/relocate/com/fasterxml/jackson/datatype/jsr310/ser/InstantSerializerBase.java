// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Type;
import java.time.temporal.TemporalAccessor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonNumberFormatVisitor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.DecimalUtils;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;

public abstract class InstantSerializerBase<T extends Temporal> extends JSR310FormattedSerializerBase<T>
{
    private final DateTimeFormatter defaultFormat;
    private final ToLongFunction<T> getEpochMillis;
    private final ToLongFunction<T> getEpochSeconds;
    private final ToIntFunction<T> getNanoseconds;
    
    protected InstantSerializerBase(final Class<T> supportedType, final ToLongFunction<T> getEpochMillis, final ToLongFunction<T> getEpochSeconds, final ToIntFunction<T> getNanoseconds, final DateTimeFormatter formatter) {
        super(supportedType, null);
        this.defaultFormat = formatter;
        this.getEpochMillis = getEpochMillis;
        this.getEpochSeconds = getEpochSeconds;
        this.getNanoseconds = getNanoseconds;
    }
    
    protected InstantSerializerBase(final InstantSerializerBase<T> base, final Boolean useTimestamp, final DateTimeFormatter dtf) {
        this(base, useTimestamp, base._useNanoseconds, dtf);
    }
    
    protected InstantSerializerBase(final InstantSerializerBase<T> base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter dtf) {
        this(base, useTimestamp, useNanoseconds, dtf, base._shape);
    }
    
    protected InstantSerializerBase(final InstantSerializerBase<T> base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter dtf, final JsonFormat.Shape shape) {
        super(base, useTimestamp, useNanoseconds, dtf, shape);
        this.defaultFormat = base.defaultFormat;
        this.getEpochMillis = base.getEpochMillis;
        this.getEpochSeconds = base.getEpochSeconds;
        this.getNanoseconds = base.getNanoseconds;
    }
    
    @Override
    protected abstract JSR310FormattedSerializerBase<?> withFormat(final Boolean p0, final DateTimeFormatter p1, final JsonFormat.Shape p2);
    
    @Override
    public void serialize(final T value, final JsonGenerator generator, final SerializerProvider provider) throws IOException {
        if (!this.useTimestamp(provider)) {
            generator.writeString(this.formatValue(value, provider));
            return;
        }
        if (this.useNanoseconds(provider)) {
            generator.writeNumber(DecimalUtils.toBigDecimal(this.getEpochSeconds.applyAsLong(value), this.getNanoseconds.applyAsInt(value)));
            return;
        }
        generator.writeNumber(this.getEpochMillis.applyAsLong(value));
    }
    
    @Override
    protected void _acceptTimestampVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        if (this.useNanoseconds(visitor.getProvider())) {
            final JsonNumberFormatVisitor v2 = visitor.expectNumberFormat(typeHint);
            if (v2 != null) {
                v2.numberType(JsonParser.NumberType.BIG_DECIMAL);
            }
        }
        else {
            final JsonIntegerFormatVisitor v3 = visitor.expectIntegerFormat(typeHint);
            if (v3 != null) {
                v3.numberType(JsonParser.NumberType.LONG);
                v3.format(JsonValueFormat.UTC_MILLISEC);
            }
        }
    }
    
    @Override
    protected JsonToken serializationShape(final SerializerProvider provider) {
        if (!this.useTimestamp(provider)) {
            return JsonToken.VALUE_STRING;
        }
        if (this.useNanoseconds(provider)) {
            return JsonToken.VALUE_NUMBER_FLOAT;
        }
        return JsonToken.VALUE_NUMBER_INT;
    }
    
    protected String formatValue(final T value, final SerializerProvider provider) {
        DateTimeFormatter formatter = (this._formatter != null) ? this._formatter : this.defaultFormat;
        if (formatter != null) {
            if (formatter.getZone() == null && provider.getConfig().hasExplicitTimeZone() && provider.isEnabled(SerializationFeature.WRITE_DATES_WITH_CONTEXT_TIME_ZONE)) {
                formatter = formatter.withZone(provider.getTimeZone().toZoneId());
            }
            return formatter.format(value);
        }
        return value.toString();
    }
}
