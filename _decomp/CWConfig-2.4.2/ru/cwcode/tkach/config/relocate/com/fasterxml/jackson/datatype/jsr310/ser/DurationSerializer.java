// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Type;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.DecimalUtils;
import java.math.BigDecimal;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter;
import java.time.Duration;

public class DurationSerializer extends JSR310FormattedSerializerBase<Duration>
{
    private static final long serialVersionUID = 1L;
    public static final DurationSerializer INSTANCE;
    private DurationUnitConverter _durationUnitConverter;
    
    protected DurationSerializer() {
        super(Duration.class);
    }
    
    protected DurationSerializer(final DurationSerializer base, final Boolean useTimestamp, final DateTimeFormatter dtf) {
        super(base, useTimestamp, dtf, null);
    }
    
    protected DurationSerializer(final DurationSerializer base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter dtf) {
        super(base, useTimestamp, useNanoseconds, dtf, null);
    }
    
    protected DurationSerializer(final DurationSerializer base, final DurationUnitConverter converter) {
        super(base, base._useTimestamp, base._useNanoseconds, base._formatter, base._shape);
        this._durationUnitConverter = converter;
    }
    
    @Override
    protected DurationSerializer withFormat(final Boolean useTimestamp, final DateTimeFormatter dtf, final JsonFormat.Shape shape) {
        return new DurationSerializer(this, useTimestamp, dtf);
    }
    
    protected DurationSerializer withConverter(final DurationUnitConverter converter) {
        return new DurationSerializer(this, converter);
    }
    
    @Override
    protected SerializationFeature getTimestampsFeature() {
        return SerializationFeature.WRITE_DURATIONS_AS_TIMESTAMPS;
    }
    
    @Override
    public JsonSerializer<?> createContextual(final SerializerProvider prov, final BeanProperty property) throws JsonMappingException {
        DurationSerializer ser = (DurationSerializer)super.createContextual(prov, property);
        final JsonFormat.Value format = this.findFormatOverrides(prov, property, this.handledType());
        if (format != null && format.hasPattern()) {
            final String pattern = format.getPattern();
            final DurationUnitConverter p = DurationUnitConverter.from(pattern);
            if (p == null) {
                prov.reportBadDefinition(this.handledType(), String.format("Bad 'pattern' definition (\"%s\") for `Duration`: expected one of [%s]", pattern, DurationUnitConverter.descForAllowed()));
            }
            ser = ser.withConverter(p);
        }
        return ser;
    }
    
    @Override
    public void serialize(final Duration duration, final JsonGenerator generator, final SerializerProvider provider) throws IOException {
        if (this.useTimestamp(provider)) {
            if (this._durationUnitConverter != null) {
                generator.writeNumber(this._durationUnitConverter.convert(duration));
            }
            else if (this.useNanoseconds(provider)) {
                generator.writeNumber(this._toNanos(duration));
            }
            else {
                generator.writeNumber(duration.toMillis());
            }
        }
        else {
            generator.writeString(duration.toString());
        }
    }
    
    private BigDecimal _toNanos(Duration duration) {
        BigDecimal bd;
        if (duration.isNegative()) {
            duration = duration.abs();
            bd = DecimalUtils.toBigDecimal(duration.getSeconds(), duration.getNano()).negate();
        }
        else {
            bd = DecimalUtils.toBigDecimal(duration.getSeconds(), duration.getNano());
        }
        return bd;
    }
    
    @Override
    protected void _acceptTimestampVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        final JsonIntegerFormatVisitor v2 = visitor.expectIntegerFormat(typeHint);
        if (v2 != null) {
            v2.numberType(JsonParser.NumberType.LONG);
            final SerializerProvider provider = visitor.getProvider();
            if (provider == null || !this.useNanoseconds(provider)) {
                v2.format(JsonValueFormat.UTC_MILLISEC);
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
    
    @Override
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId, final Boolean writeNanoseconds) {
        return new DurationSerializer(this, this._useTimestamp, writeNanoseconds, this._formatter);
    }
    
    @Override
    protected DateTimeFormatter _useDateTimeFormatter(final SerializerProvider prov, final JsonFormat.Value format) {
        return null;
    }
    
    static {
        INSTANCE = new DurationSerializer();
    }
}
