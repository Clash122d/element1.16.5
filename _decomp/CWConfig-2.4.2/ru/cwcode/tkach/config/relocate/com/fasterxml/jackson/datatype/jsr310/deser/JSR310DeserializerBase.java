// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import java.time.DateTimeException;
import java.util.Arrays;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.io.NumberInput;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.type.LogicalType;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.cfg.CoercionAction;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer;

abstract class JSR310DeserializerBase<T> extends StdScalarDeserializer<T>
{
    private static final long serialVersionUID = 1L;
    protected final boolean _isLenient;
    
    protected JSR310DeserializerBase(final Class<T> supportedType) {
        super(supportedType);
        this._isLenient = true;
    }
    
    protected JSR310DeserializerBase(final Class<T> supportedType, final Boolean leniency) {
        super(supportedType);
        this._isLenient = !Boolean.FALSE.equals(leniency);
    }
    
    protected JSR310DeserializerBase(final JSR310DeserializerBase<T> base) {
        super(base);
        this._isLenient = base._isLenient;
    }
    
    protected JSR310DeserializerBase(final JSR310DeserializerBase<T> base, final Boolean leniency) {
        super(base);
        this._isLenient = !Boolean.FALSE.equals(leniency);
    }
    
    protected abstract JSR310DeserializerBase<T> withLeniency(final Boolean p0);
    
    protected boolean isLenient() {
        return this._isLenient;
    }
    
    protected T _fromEmptyString(final JsonParser p, final DeserializationContext ctxt, final String str) throws IOException {
        final CoercionAction act = this._checkFromStringCoercion(ctxt, str);
        switch (act) {
            case AsEmpty: {
                return (T)this.getEmptyValue(ctxt);
            }
            default: {
                if (!this._isLenient) {
                    return this._failForNotLenient(p, ctxt, JsonToken.VALUE_STRING);
                }
                return null;
            }
        }
    }
    
    @Override
    public LogicalType logicalType() {
        return LogicalType.DateTime;
    }
    
    @Override
    public Object deserializeWithType(final JsonParser parser, final DeserializationContext context, final TypeDeserializer typeDeserializer) throws IOException {
        return typeDeserializer.deserializeTypedFromAny(parser, context);
    }
    
    protected boolean _isValidTimestampString(final String str) {
        return this._isIntNumber(str) && NumberInput.inLongRange(str, str.charAt(0) == '-');
    }
    
    protected <BOGUS> BOGUS _reportWrongToken(final DeserializationContext context, final JsonToken exp, final String unit) throws IOException {
        context.reportWrongTokenException(this, exp, "Expected %s for '%s' of %s value", exp.name(), unit, this.handledType().getName());
        return null;
    }
    
    protected <BOGUS> BOGUS _reportWrongToken(final JsonParser parser, final DeserializationContext context, final JsonToken... expTypes) throws IOException {
        return context.reportInputMismatch(this.handledType(), "Unexpected token (%s), expected one of %s for %s value", parser.getCurrentToken(), Arrays.asList(expTypes).toString(), this.handledType().getName());
    }
    
    protected <R> R _handleDateTimeException(final DeserializationContext context, final DateTimeException e0, final String value) throws JsonMappingException {
        try {
            return (R)context.handleWeirdStringValue(this.handledType(), value, "Failed to deserialize %s: (%s) %s", this.handledType().getName(), e0.getClass().getName(), e0.getMessage());
        }
        catch (final JsonMappingException e) {
            e.initCause(e0);
            throw e;
        }
        catch (final IOException e2) {
            if (null == e2.getCause()) {
                e2.initCause(e0);
            }
            throw JsonMappingException.fromUnexpectedIOE(e2);
        }
    }
    
    protected <R> R _handleUnexpectedToken(final DeserializationContext context, final JsonParser parser, final String message, final Object... args) throws JsonMappingException {
        try {
            return (R)context.handleUnexpectedToken(this.handledType(), parser.getCurrentToken(), parser, message, args);
        }
        catch (final JsonMappingException e) {
            throw e;
        }
        catch (final IOException e2) {
            throw JsonMappingException.fromUnexpectedIOE(e2);
        }
    }
    
    protected <R> R _handleUnexpectedToken(final DeserializationContext context, final JsonParser parser, final JsonToken... expTypes) throws JsonMappingException {
        return this._handleUnexpectedToken(context, parser, "Unexpected token (%s), expected one of %s for %s value", parser.currentToken(), Arrays.asList(expTypes), this.handledType().getName());
    }
    
    protected T _failForNotLenient(final JsonParser p, final DeserializationContext ctxt, final JsonToken expToken) throws IOException {
        return (T)ctxt.handleUnexpectedToken(this.handledType(), expToken, p, "Cannot deserialize instance of %s out of %s token: not allowed because 'strict' mode set for property or type (enable 'lenient' handling to allow)", ClassUtil.nameOf(this.handledType()), p.currentToken());
    }
    
    protected DateTimeException _peelDTE(DateTimeException e) {
        while (true) {
            final Throwable t = e.getCause();
            if (t == null || !(t instanceof DateTimeException)) {
                break;
            }
            e = (DateTimeException)t;
        }
        return e;
    }
}
