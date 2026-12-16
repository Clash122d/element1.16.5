// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.module;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class MessageSerializer extends JsonSerializer<Message>
{
    @Override
    public void serialize(final Message value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        gen.writeString(value.serialize());
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        visitor.expectStringFormat(typeHint);
    }
}
