// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.module;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.io.IOException;
import java.util.List;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class MessageArrSerializer extends JsonSerializer<MessageArr>
{
    @Override
    public void serialize(final MessageArr value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        final List<String> list = value.toList();
        gen.writeArray(list.toArray(new String[0]), 0, list.size());
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        visitor.expectArrayFormat(typeHint);
    }
}
