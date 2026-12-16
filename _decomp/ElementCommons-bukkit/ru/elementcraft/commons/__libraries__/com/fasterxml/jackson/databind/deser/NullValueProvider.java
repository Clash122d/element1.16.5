// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.AccessPattern;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;

public interface NullValueProvider
{
    Object getNullValue(final DeserializationContext p0) throws JsonMappingException;
    
    AccessPattern getNullAccessPattern();
    
    default Object getAbsentValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this.getNullValue(ctxt);
    }
}
