// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.AccessPattern;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.NullValueProvider;

public class NullsAsEmptyProvider implements NullValueProvider, Serializable
{
    private static final long serialVersionUID = 1L;
    protected final JsonDeserializer<?> _deserializer;
    
    public NullsAsEmptyProvider(final JsonDeserializer<?> deser) {
        this._deserializer = deser;
    }
    
    @Override
    public AccessPattern getNullAccessPattern() {
        return AccessPattern.DYNAMIC;
    }
    
    @Override
    public Object getNullValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this._deserializer.getEmptyValue(ctxt);
    }
}
