// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.type.LogicalType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.MapperFeature;
import java.util.Locale;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeFormatterBuilder;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.ContextualDeserializer;

public abstract class JSR310DateTimeDeserializerBase<T> extends JSR310DeserializerBase<T> implements ContextualDeserializer
{
    protected final DateTimeFormatter _formatter;
    protected final JsonFormat.Shape _shape;
    
    protected JSR310DateTimeDeserializerBase(final Class<T> supportedType, final DateTimeFormatter f) {
        super(supportedType);
        this._formatter = f;
        this._shape = null;
    }
    
    public JSR310DateTimeDeserializerBase(final Class<T> supportedType, final DateTimeFormatter f, final Boolean leniency) {
        super(supportedType, leniency);
        this._formatter = f;
        this._shape = null;
    }
    
    protected JSR310DateTimeDeserializerBase(final JSR310DateTimeDeserializerBase<T> base, final DateTimeFormatter f) {
        super(base);
        this._formatter = f;
        this._shape = base._shape;
    }
    
    protected JSR310DateTimeDeserializerBase(final JSR310DateTimeDeserializerBase<T> base, final Boolean leniency) {
        super(base, leniency);
        this._formatter = base._formatter;
        this._shape = base._shape;
    }
    
    protected JSR310DateTimeDeserializerBase(final JSR310DateTimeDeserializerBase<T> base, final JsonFormat.Shape shape) {
        super(base);
        this._formatter = base._formatter;
        this._shape = shape;
    }
    
    protected JSR310DateTimeDeserializerBase(final JSR310DateTimeDeserializerBase<T> base, final Boolean leniency, final DateTimeFormatter formatter, final JsonFormat.Shape shape) {
        super(base, leniency);
        this._formatter = formatter;
        this._shape = shape;
    }
    
    protected abstract JSR310DateTimeDeserializerBase<T> withDateFormat(final DateTimeFormatter p0);
    
    @Override
    protected abstract JSR310DateTimeDeserializerBase<T> withLeniency(final Boolean p0);
    
    protected JSR310DateTimeDeserializerBase<T> withShape(final JsonFormat.Shape shape) {
        return this;
    }
    
    @Override
    public JsonDeserializer<?> createContextual(final DeserializationContext ctxt, final BeanProperty property) throws JsonMappingException {
        final JsonFormat.Value format = this.findFormatOverrides(ctxt, property, this.handledType());
        return (format == null) ? this : this._withFormatOverrides(ctxt, property, format);
    }
    
    protected JSR310DateTimeDeserializerBase<?> _withFormatOverrides(final DeserializationContext ctxt, final BeanProperty property, final JsonFormat.Value formatOverrides) {
        JSR310DateTimeDeserializerBase<?> deser = this;
        if (formatOverrides.hasLenient()) {
            final Boolean leniency = formatOverrides.getLenient();
            if (leniency != null) {
                deser = deser.withLeniency(leniency);
            }
        }
        if (formatOverrides.hasPattern()) {
            final String pattern = formatOverrides.getPattern();
            final Locale locale = formatOverrides.hasLocale() ? formatOverrides.getLocale() : ctxt.getLocale();
            final DateTimeFormatterBuilder builder = new DateTimeFormatterBuilder();
            if (this.acceptCaseInsensitiveValues(ctxt, formatOverrides)) {
                builder.parseCaseInsensitive();
            }
            builder.appendPattern(pattern);
            DateTimeFormatter df;
            if (locale == null) {
                df = builder.toFormatter();
            }
            else {
                df = builder.toFormatter(locale);
            }
            if (!deser.isLenient()) {
                df = df.withResolverStyle(ResolverStyle.STRICT);
            }
            if (formatOverrides.hasTimeZone()) {
                df = df.withZone(formatOverrides.getTimeZone().toZoneId());
            }
            deser = deser.withDateFormat(df);
        }
        final JsonFormat.Shape shape = formatOverrides.getShape();
        if (shape != null && shape != this._shape) {
            deser = deser.withShape(shape);
        }
        return deser;
    }
    
    private boolean acceptCaseInsensitiveValues(final DeserializationContext ctxt, final JsonFormat.Value format) {
        Boolean enabled = format.getFeature(JsonFormat.Feature.ACCEPT_CASE_INSENSITIVE_VALUES);
        if (enabled == null) {
            enabled = ctxt.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES);
        }
        return enabled;
    }
    
    protected void _throwNoNumericTimestampNeedTimeZone(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        ctxt.reportInputMismatch(this.handledType(), "raw timestamp (%d) not allowed for `%s`: need additional information such as an offset or time-zone (see class Javadocs)", p.getNumberValue(), this.handledType().getName());
    }
}
