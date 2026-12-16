// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ValueInstantiator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import java.util.concurrent.atomic.AtomicReference;

public class AtomicReferenceDeserializer extends ReferenceTypeDeserializer<AtomicReference<Object>>
{
    private static final long serialVersionUID = 1L;
    
    public AtomicReferenceDeserializer(final JavaType fullType, final ValueInstantiator inst, final TypeDeserializer typeDeser, final JsonDeserializer<?> deser) {
        super(fullType, inst, typeDeser, deser);
    }
    
    public AtomicReferenceDeserializer withResolved(final TypeDeserializer typeDeser, final JsonDeserializer<?> valueDeser) {
        return new AtomicReferenceDeserializer(this._fullType, this._valueInstantiator, typeDeser, valueDeser);
    }
    
    @Override
    public AtomicReference<Object> getNullValue(final DeserializationContext ctxt) throws JsonMappingException {
        return new AtomicReference<Object>(this._valueDeserializer.getNullValue(ctxt));
    }
    
    @Override
    public Object getEmptyValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this.getNullValue(ctxt);
    }
    
    @Override
    public Object getAbsentValue(final DeserializationContext ctxt) throws JsonMappingException {
        return null;
    }
    
    @Override
    public AtomicReference<Object> referenceValue(final Object contents) {
        return new AtomicReference<Object>(contents);
    }
    
    @Override
    public Object getReferenced(final AtomicReference<Object> reference) {
        return reference.get();
    }
    
    @Override
    public AtomicReference<Object> updateReference(final AtomicReference<Object> reference, final Object contents) {
        reference.set(contents);
        return reference;
    }
    
    @Override
    public Boolean supportsUpdate(final DeserializationConfig config) {
        return Boolean.TRUE;
    }
}
