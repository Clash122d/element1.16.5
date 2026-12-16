// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.JsonNodeCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.JsonNodeFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ArrayNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import java.util.stream.Collector;

public abstract class JacksonCollectors
{
    public static Collector<JsonNode, ArrayNode, ArrayNode> toArrayNode() {
        return toArrayNode(JsonNodeFactory.instance);
    }
    
    public static Collector<JsonNode, ArrayNode, ArrayNode> toArrayNode(final JsonNodeCreator nodeCreator) {
        return Collector.of(nodeCreator::arrayNode, ArrayNode::add, ArrayNode::addAll, new Collector.Characteristics[0]);
    }
}
