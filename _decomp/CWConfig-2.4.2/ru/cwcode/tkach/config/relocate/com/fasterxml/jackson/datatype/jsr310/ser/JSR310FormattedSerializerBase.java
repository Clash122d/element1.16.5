// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser;

import java.util.Locale;
import java.util.Collection;
import java.util.List;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Type;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.ContextualSerializer;

abstract class JSR310FormattedSerializerBase<T> extends JSR310SerializerBase<T> implements ContextualSerializer
{
    private static final long serialVersionUID = 1L;
    protected final Boolean _useTimestamp;
    protected final Boolean _useNanoseconds;
    protected final DateTimeFormatter _formatter;
    protected final JsonFormat.Shape _shape;
    protected transient volatile JavaType _integerListType;
    
    protected JSR310FormattedSerializerBase(final Class<T> supportedType) {
        this(supportedType, null);
    }
    
    protected JSR310FormattedSerializerBase(final Class<T> supportedType, final DateTimeFormatter formatter) {
        super(supportedType);
        this._useTimestamp = null;
        this._useNanoseconds = null;
        this._shape = null;
        this._formatter = formatter;
    }
    
    protected JSR310FormattedSerializerBase(final JSR310FormattedSerializerBase<?> base, final Boolean useTimestamp, final DateTimeFormatter dtf, final JsonFormat.Shape shape) {
        this(base, useTimestamp, null, dtf, shape);
    }
    
    protected JSR310FormattedSerializerBase(final JSR310FormattedSerializerBase<?> base, final Boolean useTimestamp, final Boolean useNanoseconds, final DateTimeFormatter dtf, final JsonFormat.Shape shape) {
        super(base.handledType());
        this._useTimestamp = useTimestamp;
        this._useNanoseconds = useNanoseconds;
        this._formatter = dtf;
        this._shape = shape;
    }
    
    protected abstract JSR310FormattedSerializerBase<?> withFormat(final Boolean p0, final DateTimeFormatter p1, final JsonFormat.Shape p2);
    
    @Deprecated
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId) {
        return this;
    }
    
    protected JSR310FormattedSerializerBase<?> withFeatures(final Boolean writeZoneId, final Boolean writeNanoseconds) {
        return this;
    }
    
    @Override
    public JsonSerializer<?> createContextual(final SerializerProvider prov, final BeanProperty property) throws JsonMappingException {
        final JsonFormat.Value format = this.findFormatOverrides(prov, property, this.handledType());
        if (format != null) {
            Boolean useTimestamp = null;
            final JsonFormat.Shape shape = format.getShape();
            if (shape == JsonFormat.Shape.ARRAY || shape.isNumeric()) {
                useTimestamp = Boolean.TRUE;
            }
            else {
                useTimestamp = ((shape == JsonFormat.Shape.STRING) ? Boolean.FALSE : null);
            }
            DateTimeFormatter dtf = this._formatter;
            if (format.hasPattern()) {
                dtf = this._useDateTimeFormatter(prov, format);
            }
            JSR310FormattedSerializerBase<?> ser = this;
            if (shape != this._shape || useTimestamp != this._useTimestamp || dtf != this._formatter) {
                ser = ser.withFormat(useTimestamp, dtf, shape);
            }
            final Boolean writeZoneId = format.getFeature(JsonFormat.Feature.WRITE_DATES_WITH_ZONE_ID);
            final Boolean writeNanoseconds = format.getFeature(JsonFormat.Feature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS);
            if (writeZoneId != null || writeNanoseconds != null) {
                ser = ser.withFeatures(writeZoneId, writeNanoseconds);
            }
            return ser;
        }
        return this;
    }
    
    @Deprecated
    @Override
    public JsonNode getSchema(final SerializerProvider provider, final Type typeHint) {
        return this.createSchemaNode(provider.isEnabled(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS) ? "array" : "string", true);
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        if (this.useTimestamp(visitor.getProvider())) {
            this._acceptTimestampVisitor(visitor, typeHint);
        }
        else {
            final JsonStringFormatVisitor v2 = visitor.expectStringFormat(typeHint);
            if (v2 != null) {
                v2.format(JsonValueFormat.DATE_TIME);
            }
        }
    }
    
    protected void _acceptTimestampVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        final JsonArrayFormatVisitor v2 = visitor.expectArrayFormat(this._integerListType(visitor.getProvider()));
        if (v2 != null) {
            v2.itemsFormat(JsonFormatTypes.INTEGER);
        }
    }
    
    protected JavaType _integerListType(final SerializerProvider prov) {
        JavaType t = this._integerListType;
        if (t == null) {
            t = prov.getTypeFactory().constructCollectionType(List.class, Integer.class);
            this._integerListType = t;
        }
        return t;
    }
    
    protected SerializationFeature getTimestampsFeature() {
        return SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
    }
    
    protected boolean useTimestamp(final SerializerProvider provider) {
        if (this._useTimestamp != null) {
            return this._useTimestamp;
        }
        if (this._shape != null) {
            if (this._shape == JsonFormat.Shape.STRING) {
                return false;
            }
            if (this._shape == JsonFormat.Shape.NUMBER_INT) {
                return true;
            }
        }
        return this._formatter == null && provider != null && provider.isEnabled(this.getTimestampsFeature());
    }
    
    protected boolean _useTimestampExplicitOnly(final SerializerProvider provider) {
        return this._useTimestamp != null && this._useTimestamp;
    }
    
    protected boolean useNanoseconds(final SerializerProvider provider) {
        if (this._useNanoseconds != null) {
            return this._useNanoseconds;
        }
        if (this._shape != null) {
            if (this._shape == JsonFormat.Shape.NUMBER_INT) {
                return false;
            }
            if (this._shape == JsonFormat.Shape.NUMBER_FLOAT) {
                return true;
            }
        }
        return provider != null && provider.isEnabled(SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }
    
    protected DateTimeFormatter _useDateTimeFormatter(final SerializerProvider prov, final JsonFormat.Value format) {
        final String pattern = format.getPattern();
        final Locale locale = format.hasLocale() ? format.getLocale() : prov.getLocale();
        DateTimeFormatter dtf;
        if (locale == null) {
            dtf = DateTimeFormatter.ofPattern(pattern);
        }
        else {
            dtf = DateTimeFormatter.ofPattern(pattern, locale);
        }
        if (format.hasTimeZone()) {
            dtf = dtf.withZone(format.getTimeZone().toZoneId());
        }
        return dtf;
    }
}
