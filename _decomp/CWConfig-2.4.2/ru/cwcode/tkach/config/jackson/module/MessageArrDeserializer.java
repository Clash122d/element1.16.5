// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.module;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.ObjectCodec;
import java.util.ArrayList;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class MessageArrDeserializer extends JsonDeserializer<MessageArr>
{
    @Override
    public MessageArr deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final ObjectCodec codec = p.getCodec();
        JsonNode node = codec.readTree(p);
        if (node.has("message")) {
            node = node.get("message");
        }
        final List<String> values = new ArrayList<String>();
        for (final JsonNode jsonNode : node) {
            values.add(jsonNode.asText());
        }
        return new MessageArr((String[])values.toArray(new String[0]));
    }
}
