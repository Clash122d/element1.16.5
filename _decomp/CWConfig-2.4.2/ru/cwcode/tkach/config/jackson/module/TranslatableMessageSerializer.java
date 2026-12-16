// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.module;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import java.util.Map;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.locale.translatable.TranslatableMessage;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class TranslatableMessageSerializer extends JsonSerializer<TranslatableMessage>
{
    @Override
    public void serialize(final TranslatableMessage value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        gen.writeStartObject();
        gen.writeFieldName("default");
        gen.writeString(value.getText());
        gen.writeFieldName("translates");
        serializers.defaultSerializeValue(value.getTranslates(), gen);
        gen.writeEndObject();
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        final JsonObjectFormatVisitor objectVisitor = visitor.expectObjectFormat(typeHint);
        objectVisitor.property("default", visitor.getProvider().findValueSerializer(String.class), typeHint);
        objectVisitor.property("translates", visitor.getProvider().findValueSerializer(Map.class), typeHint);
    }
}
