// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JacksonStdImpl;

@JacksonStdImpl
public class ToEmptyObjectSerializer extends StdSerializer<Object>
{
    protected ToEmptyObjectSerializer(final Class<?> raw) {
        super(raw, false);
    }
    
    public ToEmptyObjectSerializer(final JavaType type) {
        super(type);
    }
    
    @Override
    public void serialize(final Object value, final JsonGenerator gen, final SerializerProvider ctxt) throws IOException {
        gen.writeStartObject(value, 0);
        gen.writeEndObject();
    }
    
    @Override
    public void serializeWithType(final Object value, final JsonGenerator gen, final SerializerProvider ctxt, final TypeSerializer typeSer) throws IOException {
        final WritableTypeId typeIdDef = typeSer.writeTypePrefix(gen, typeSer.typeId(value, JsonToken.START_OBJECT));
        typeSer.writeTypeSuffix(gen, typeIdDef);
    }
    
    @Override
    public boolean isEmpty(final SerializerProvider provider, final Object value) {
        return true;
    }
    
    @Deprecated
    @Override
    public JsonNode getSchema(final SerializerProvider provider, final Type typeHint) throws JsonMappingException {
        return null;
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        visitor.expectObjectFormat(typeHint);
    }
}
