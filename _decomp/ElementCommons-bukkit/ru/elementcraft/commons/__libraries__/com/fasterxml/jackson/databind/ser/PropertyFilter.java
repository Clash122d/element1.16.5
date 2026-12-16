// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ObjectNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;

public interface PropertyFilter
{
    void serializeAsField(final Object p0, final JsonGenerator p1, final SerializerProvider p2, final PropertyWriter p3) throws Exception;
    
    void serializeAsElement(final Object p0, final JsonGenerator p1, final SerializerProvider p2, final PropertyWriter p3) throws Exception;
    
    @Deprecated
    void depositSchemaProperty(final PropertyWriter p0, final ObjectNode p1, final SerializerProvider p2) throws JsonMappingException;
    
    void depositSchemaProperty(final PropertyWriter p0, final JsonObjectFormatVisitor p1, final SerializerProvider p2) throws JsonMappingException;
}
