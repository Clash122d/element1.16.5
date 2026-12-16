// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.AccessPattern;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.LogicalType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JacksonException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.NameTransformer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.Converter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ContextualDeserializer;

public class StdDelegatingDeserializer<T> extends StdDeserializer<T> implements ContextualDeserializer, ResolvableDeserializer
{
    private static final long serialVersionUID = 1L;
    protected final Converter<Object, T> _converter;
    protected final JavaType _delegateType;
    protected final JsonDeserializer<Object> _delegateDeserializer;
    
    public StdDelegatingDeserializer(final Converter<?, T> converter) {
        super(Object.class);
        this._converter = (Converter<Object, T>)converter;
        this._delegateType = null;
        this._delegateDeserializer = null;
    }
    
    public StdDelegatingDeserializer(final Converter<Object, T> converter, final JavaType delegateType, final JsonDeserializer<?> delegateDeserializer) {
        super(delegateType);
        this._converter = converter;
        this._delegateType = delegateType;
        this._delegateDeserializer = (JsonDeserializer<Object>)delegateDeserializer;
    }
    
    protected StdDelegatingDeserializer(final StdDelegatingDeserializer<T> src) {
        super(src);
        this._converter = src._converter;
        this._delegateType = src._delegateType;
        this._delegateDeserializer = src._delegateDeserializer;
    }
    
    protected StdDelegatingDeserializer<T> withDelegate(final Converter<Object, T> converter, final JavaType delegateType, final JsonDeserializer<?> delegateDeserializer) {
        ClassUtil.verifyMustOverride(StdDelegatingDeserializer.class, this, "withDelegate");
        return new StdDelegatingDeserializer<T>(converter, delegateType, delegateDeserializer);
    }
    
    @Override
    public JsonDeserializer<T> unwrappingDeserializer(final NameTransformer unwrapper) {
        ClassUtil.verifyMustOverride(StdDelegatingDeserializer.class, this, "unwrappingDeserializer");
        return this.replaceDelegatee(this._delegateDeserializer.unwrappingDeserializer(unwrapper));
    }
    
    @Override
    public JsonDeserializer<T> replaceDelegatee(final JsonDeserializer<?> delegatee) {
        ClassUtil.verifyMustOverride(StdDelegatingDeserializer.class, this, "replaceDelegatee");
        if (delegatee == this._delegateDeserializer) {
            return this;
        }
        return new StdDelegatingDeserializer((Converter<Object, Object>)this._converter, this._delegateType, delegatee);
    }
    
    @Override
    public void resolve(final DeserializationContext ctxt) throws JsonMappingException {
        if (this._delegateDeserializer != null && this._delegateDeserializer instanceof ResolvableDeserializer) {
            ((ResolvableDeserializer)this._delegateDeserializer).resolve(ctxt);
        }
    }
    
    @Override
    public JsonDeserializer<?> createContextual(final DeserializationContext ctxt, final BeanProperty property) throws JsonMappingException {
        if (this._delegateDeserializer == null) {
            final JavaType delegateType = this._converter.getInputType(ctxt.getTypeFactory());
            return this.withDelegate(this._converter, delegateType, ctxt.findContextualValueDeserializer(delegateType, property));
        }
        final JsonDeserializer<?> deser = ctxt.handleSecondaryContextualization(this._delegateDeserializer, property, this._delegateType);
        if (deser != this._delegateDeserializer) {
            return this.withDelegate(this._converter, this._delegateType, deser);
        }
        return this;
    }
    
    @Override
    public T deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final Object delegateValue = this._delegateDeserializer.deserialize(p, ctxt);
        if (delegateValue == null) {
            return null;
        }
        return this.convertValue(delegateValue);
    }
    
    @Override
    public Object deserializeWithType(final JsonParser p, final DeserializationContext ctxt, final TypeDeserializer typeDeserializer) throws IOException {
        final Object delegateValue = this._delegateDeserializer.deserialize(p, ctxt);
        if (delegateValue == null) {
            return null;
        }
        return this.convertValue(delegateValue);
    }
    
    @Override
    public T deserialize(final JsonParser p, final DeserializationContext ctxt, final Object intoValue) throws IOException {
        if (this._delegateType.getRawClass().isAssignableFrom(intoValue.getClass())) {
            return (T)this._delegateDeserializer.deserialize(p, ctxt, intoValue);
        }
        return (T)this._handleIncompatibleUpdateValue(p, ctxt, intoValue);
    }
    
    @Override
    public Object deserializeWithType(final JsonParser p, final DeserializationContext ctxt, final TypeDeserializer typeDeserializer, final T intoValue) throws IOException, JacksonException {
        if (!this._delegateType.getRawClass().isAssignableFrom(intoValue.getClass())) {
            return this._handleIncompatibleUpdateValue(p, ctxt, intoValue);
        }
        return this._delegateDeserializer.deserialize(p, ctxt, intoValue);
    }
    
    protected Object _handleIncompatibleUpdateValue(final JsonParser p, final DeserializationContext ctxt, final Object intoValue) throws IOException {
        throw new UnsupportedOperationException(String.format("Cannot update object of type %s (using deserializer for type %s)", intoValue.getClass().getName(), this._delegateType));
    }
    
    @Override
    public Class<?> handledType() {
        return this._delegateDeserializer.handledType();
    }
    
    @Override
    public LogicalType logicalType() {
        return this._delegateDeserializer.logicalType();
    }
    
    @Override
    public boolean isCachable() {
        return this._delegateDeserializer != null && this._delegateDeserializer.isCachable();
    }
    
    @Override
    public JsonDeserializer<?> getDelegatee() {
        return this._delegateDeserializer;
    }
    
    @Override
    public Collection<Object> getKnownPropertyNames() {
        return this._delegateDeserializer.getKnownPropertyNames();
    }
    
    @Override
    public T getNullValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this._convertIfNonNull(this._delegateDeserializer.getNullValue(ctxt));
    }
    
    @Override
    public AccessPattern getNullAccessPattern() {
        return this._delegateDeserializer.getNullAccessPattern();
    }
    
    @Override
    public Object getAbsentValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this._convertIfNonNull(this._delegateDeserializer.getAbsentValue(ctxt));
    }
    
    @Override
    public Object getEmptyValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this._convertIfNonNull(this._delegateDeserializer.getEmptyValue(ctxt));
    }
    
    @Override
    public AccessPattern getEmptyAccessPattern() {
        return this._delegateDeserializer.getEmptyAccessPattern();
    }
    
    @Override
    public Boolean supportsUpdate(final DeserializationConfig config) {
        return this._delegateDeserializer.supportsUpdate(config);
    }
    
    protected T convertValue(final Object delegateValue) {
        return this._converter.convert(delegateValue);
    }
    
    protected T _convertIfNonNull(final Object delegateValue) {
        return (delegateValue == null) ? null : this._converter.convert(delegateValue);
    }
}
