// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializable;

@JacksonStdImpl
public class SerializableSerializer extends StdSerializer<JsonSerializable>
{
    public static final SerializableSerializer instance;
    
    protected SerializableSerializer() {
        super(JsonSerializable.class);
    }
    
    @Override
    public boolean isEmpty(final SerializerProvider serializers, final JsonSerializable value) {
        return value instanceof JsonSerializable.Base && ((JsonSerializable.Base)value).isEmpty(serializers);
    }
    
    @Override
    public void serialize(final JsonSerializable value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        value.serialize(gen, serializers);
    }
    
    @Override
    public final void serializeWithType(final JsonSerializable value, final JsonGenerator gen, final SerializerProvider serializers, final TypeSerializer typeSer) throws IOException {
        value.serializeWithType(gen, serializers, typeSer);
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        visitor.expectAnyFormat(typeHint);
    }
    
    static {
        instance = new SerializableSerializer();
    }
}
