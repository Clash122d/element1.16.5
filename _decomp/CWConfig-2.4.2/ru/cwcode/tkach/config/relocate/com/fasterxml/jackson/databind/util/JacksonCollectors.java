// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.util;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.node.JsonNodeCreator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.node.JsonNodeFactory;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.node.ArrayNode;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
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
