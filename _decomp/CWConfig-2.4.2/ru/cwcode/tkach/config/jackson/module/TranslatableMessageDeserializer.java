// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.module;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import java.util.Iterator;
import java.util.HashMap;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ObjectMapper;
import ru.cwcode.tkach.locale.translatable.TranslatableMessage;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class TranslatableMessageDeserializer extends JsonDeserializer<TranslatableMessage>
{
    ObjectMapper mapper;
    
    public TranslatableMessageDeserializer() {
        this.mapper = new ObjectMapper();
    }
    
    @Override
    public TranslatableMessage deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final JsonNode node = p.getCodec().readTree(p);
        final String defaultText = node.get("default").asText();
        final HashMap<String, String> translates = new HashMap<String, String>();
        final JsonNode translatesNode = node.get("translates");
        final Iterator<String> fieldNames = translatesNode.fieldNames();
        while (fieldNames.hasNext()) {
            final String fieldName = fieldNames.next();
            final JsonNode fieldValue = translatesNode.get(fieldName);
            translates.put(fieldName, fieldValue.asText());
        }
        final TranslatableMessage translatableMessage = new TranslatableMessage(defaultText);
        translatableMessage.setTranslates(translates);
        return translatableMessage;
    }
}
