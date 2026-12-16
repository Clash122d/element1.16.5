// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.AccessPattern;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.LogicalType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.NameTransformer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.NullValueProvider;

public abstract class JsonDeserializer<T> implements NullValueProvider
{
    public abstract T deserialize(final JsonParser p0, final DeserializationContext p1) throws IOException, JacksonException;
    
    public T deserialize(final JsonParser p, final DeserializationContext ctxt, final T intoValue) throws IOException, JacksonException {
        ctxt.handleBadMerge(this);
        return this.deserialize(p, ctxt);
    }
    
    public Object deserializeWithType(final JsonParser p, final DeserializationContext ctxt, final TypeDeserializer typeDeserializer) throws IOException, JacksonException {
        return typeDeserializer.deserializeTypedFromAny(p, ctxt);
    }
    
    public Object deserializeWithType(final JsonParser p, final DeserializationContext ctxt, final TypeDeserializer typeDeserializer, final T intoValue) throws IOException, JacksonException {
        ctxt.handleBadMerge(this);
        return this.deserializeWithType(p, ctxt, typeDeserializer);
    }
    
    public JsonDeserializer<T> unwrappingDeserializer(final NameTransformer unwrapper) {
        return this;
    }
    
    public JsonDeserializer<?> replaceDelegatee(final JsonDeserializer<?> delegatee) {
        throw new UnsupportedOperationException();
    }
    
    public Class<?> handledType() {
        return null;
    }
    
    public LogicalType logicalType() {
        return null;
    }
    
    public boolean isCachable() {
        return false;
    }
    
    public JsonDeserializer<?> getDelegatee() {
        return null;
    }
    
    public Collection<Object> getKnownPropertyNames() {
        return null;
    }
    
    @Override
    public T getNullValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this.getNullValue();
    }
    
    @Override
    public AccessPattern getNullAccessPattern() {
        return AccessPattern.CONSTANT;
    }
    
    @Override
    public Object getAbsentValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this.getNullValue(ctxt);
    }
    
    public Object getEmptyValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this.getNullValue(ctxt);
    }
    
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.DYNAMIC;
    }
    
    public ObjectIdReader getObjectIdReader() {
        return null;
    }
    
    public SettableBeanProperty findBackReference(final String refName) {
        throw new IllegalArgumentException("Cannot handle managed/back reference '" + refName + "': type: value deserializer of type " + this.getClass().getName() + " does not support them");
    }
    
    public Boolean supportsUpdate(final DeserializationConfig config) {
        return null;
    }
    
    @Deprecated
    public T getNullValue() {
        return null;
    }
    
    @Deprecated
    public Object getEmptyValue() {
        return this.getNullValue();
    }
    
    public abstract static class None extends JsonDeserializer<Object>
    {
        private None() {
        }
    }
}
