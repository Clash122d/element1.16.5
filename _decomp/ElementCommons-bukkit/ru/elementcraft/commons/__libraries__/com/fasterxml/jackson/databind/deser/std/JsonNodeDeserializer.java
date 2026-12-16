// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JacksonException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.LogicalType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.JsonNodeFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ContainerNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ArrayNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ObjectNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;

public class JsonNodeDeserializer extends BaseNodeDeserializer<JsonNode>
{
    private static final JsonNodeDeserializer instance;
    
    protected JsonNodeDeserializer() {
        super(JsonNode.class, null);
    }
    
    protected JsonNodeDeserializer(final JsonNodeDeserializer base, final boolean mergeArrays, final boolean mergeObjects) {
        super(base, mergeArrays, mergeObjects);
    }
    
    @Override
    protected JsonDeserializer<?> _createWithMerge(final boolean mergeArrays, final boolean mergeObjects) {
        return new JsonNodeDeserializer(this, mergeArrays, mergeObjects);
    }
    
    public static JsonDeserializer<? extends JsonNode> getDeserializer(final Class<?> nodeClass) {
        if (nodeClass == ObjectNode.class) {
            return ObjectDeserializer.getInstance();
        }
        if (nodeClass == ArrayNode.class) {
            return ArrayDeserializer.getInstance();
        }
        return JsonNodeDeserializer.instance;
    }
    
    @Override
    public JsonNode getNullValue(final DeserializationContext ctxt) {
        return ctxt.getNodeFactory().nullNode();
    }
    
    @Override
    public Object getAbsentValue(final DeserializationContext ctxt) {
        return null;
    }
    
    @Override
    public JsonNode deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final ContainerStack stack = new ContainerStack();
        final JsonNodeFactory nodeF = ctxt.getNodeFactory();
        switch (p.currentTokenId()) {
            case 1: {
                return this._deserializeContainerNoRecursion(p, ctxt, nodeF, stack, nodeF.objectNode());
            }
            case 2: {
                return nodeF.objectNode();
            }
            case 3: {
                return this._deserializeContainerNoRecursion(p, ctxt, nodeF, stack, nodeF.arrayNode());
            }
            case 5: {
                return this._deserializeObjectAtName(p, ctxt, nodeF, stack);
            }
            default: {
                return this._deserializeAnyScalar(p, ctxt);
            }
        }
    }
    
    @Override
    public Boolean supportsUpdate(final DeserializationConfig config) {
        return this._supportsUpdates;
    }
    
    static {
        instance = new JsonNodeDeserializer();
    }
    
    static final class ObjectDeserializer extends BaseNodeDeserializer<ObjectNode>
    {
        private static final long serialVersionUID = 1L;
        protected static final ObjectDeserializer _instance;
        
        protected ObjectDeserializer() {
            super(ObjectNode.class, true);
        }
        
        public static ObjectDeserializer getInstance() {
            return ObjectDeserializer._instance;
        }
        
        protected ObjectDeserializer(final ObjectDeserializer base, final boolean mergeArrays, final boolean mergeObjects) {
            super(base, mergeArrays, mergeObjects);
        }
        
        @Override
        protected JsonDeserializer<?> _createWithMerge(final boolean mergeArrays, final boolean mergeObjects) {
            return new ObjectDeserializer(this, mergeArrays, mergeObjects);
        }
        
        @Override
        public ObjectNode deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
            final JsonNodeFactory nodeF = ctxt.getNodeFactory();
            if (p.isExpectedStartObjectToken()) {
                final ObjectNode root = nodeF.objectNode();
                this._deserializeContainerNoRecursion(p, ctxt, nodeF, new ContainerStack(), root);
                return root;
            }
            if (p.hasToken(JsonToken.FIELD_NAME)) {
                return this._deserializeObjectAtName(p, ctxt, nodeF, new ContainerStack());
            }
            if (p.hasToken(JsonToken.END_OBJECT)) {
                return nodeF.objectNode();
            }
            return (ObjectNode)ctxt.handleUnexpectedToken(ObjectNode.class, p);
        }
        
        @Override
        public ObjectNode deserialize(final JsonParser p, final DeserializationContext ctxt, final ObjectNode node) throws IOException {
            if (p.isExpectedStartObjectToken() || p.hasToken(JsonToken.FIELD_NAME)) {
                return (ObjectNode)this.updateObject(p, ctxt, node, new ContainerStack());
            }
            return (ObjectNode)ctxt.handleUnexpectedToken(ObjectNode.class, p);
        }
        
        static {
            _instance = new ObjectDeserializer();
        }
    }
    
    static final class ArrayDeserializer extends BaseNodeDeserializer<ArrayNode>
    {
        private static final long serialVersionUID = 1L;
        protected static final ArrayDeserializer _instance;
        
        protected ArrayDeserializer() {
            super(ArrayNode.class, true);
        }
        
        public static ArrayDeserializer getInstance() {
            return ArrayDeserializer._instance;
        }
        
        protected ArrayDeserializer(final ArrayDeserializer base, final boolean mergeArrays, final boolean mergeObjects) {
            super(base, mergeArrays, mergeObjects);
        }
        
        @Override
        protected JsonDeserializer<?> _createWithMerge(final boolean mergeArrays, final boolean mergeObjects) {
            return new ArrayDeserializer(this, mergeArrays, mergeObjects);
        }
        
        @Override
        public ArrayNode deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
            if (p.isExpectedStartArrayToken()) {
                final JsonNodeFactory nodeF = ctxt.getNodeFactory();
                final ArrayNode arrayNode = nodeF.arrayNode();
                this._deserializeContainerNoRecursion(p, ctxt, nodeF, new ContainerStack(), arrayNode);
                return arrayNode;
            }
            return (ArrayNode)ctxt.handleUnexpectedToken(ArrayNode.class, p);
        }
        
        @Override
        public ArrayNode deserialize(final JsonParser p, final DeserializationContext ctxt, final ArrayNode arrayNode) throws IOException {
            if (p.isExpectedStartArrayToken()) {
                this._deserializeContainerNoRecursion(p, ctxt, ctxt.getNodeFactory(), new ContainerStack(), arrayNode);
                return arrayNode;
            }
            return (ArrayNode)ctxt.handleUnexpectedToken(ArrayNode.class, p);
        }
        
        static {
            _instance = new ArrayDeserializer();
        }
    }
}
