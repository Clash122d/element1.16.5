// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.module;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.ObjectCodec;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class MessageDeserializer extends JsonDeserializer<Message>
{
    @Override
    public Message deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final ObjectCodec codec = p.getCodec();
        final JsonNode node = codec.readTree(p);
        if (node.has("message")) {
            return new Message(node.get("message").asText());
        }
        return new Message(node.asText());
    }
}
