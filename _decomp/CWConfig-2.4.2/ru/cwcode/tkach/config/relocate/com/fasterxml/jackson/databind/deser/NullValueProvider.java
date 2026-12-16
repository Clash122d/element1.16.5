// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.util.AccessPattern;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public interface NullValueProvider
{
    Object getNullValue(final DeserializationContext p0) throws JsonMappingException;
    
    AccessPattern getNullAccessPattern();
    
    default Object getAbsentValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this.getNullValue(ctxt);
    }
}
