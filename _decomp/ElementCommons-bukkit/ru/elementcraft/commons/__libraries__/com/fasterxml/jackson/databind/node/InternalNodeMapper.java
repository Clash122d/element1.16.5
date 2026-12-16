// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node;

import java.util.Arrays;
import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectReader;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectWriter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.json.JsonMapper;

final class InternalNodeMapper
{
    private static final JsonMapper JSON_MAPPER;
    private static final ObjectWriter STD_WRITER;
    private static final ObjectWriter PRETTY_WRITER;
    private static final ObjectReader NODE_READER;
    
    public static String nodeToString(final BaseJsonNode n) {
        try {
            return InternalNodeMapper.STD_WRITER.writeValueAsString(_wrapper(n));
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String nodeToPrettyString(final BaseJsonNode n) {
        try {
            return InternalNodeMapper.PRETTY_WRITER.writeValueAsString(_wrapper(n));
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static byte[] valueToBytes(final Object value) throws IOException {
        return InternalNodeMapper.JSON_MAPPER.writeValueAsBytes(value);
    }
    
    public static JsonNode bytesToNode(final byte[] json) throws IOException {
        return InternalNodeMapper.NODE_READER.readValue(json);
    }
    
    private static JsonSerializable _wrapper(final BaseJsonNode root) {
        return new WrapperForSerializer(root);
    }
    
    static {
        JSON_MAPPER = new JsonMapper();
        STD_WRITER = InternalNodeMapper.JSON_MAPPER.writer();
        PRETTY_WRITER = InternalNodeMapper.JSON_MAPPER.writer().withDefaultPrettyPrinter();
        NODE_READER = InternalNodeMapper.JSON_MAPPER.readerFor(JsonNode.class);
    }
    
    protected static class WrapperForSerializer extends JsonSerializable.Base
    {
        protected final BaseJsonNode _root;
        protected SerializerProvider _context;
        
        public WrapperForSerializer(final BaseJsonNode root) {
            this._root = root;
        }
        
        @Override
        public void serialize(final JsonGenerator g, final SerializerProvider ctxt) throws IOException {
            this._context = ctxt;
            this._serializeNonRecursive(g, this._root);
        }
        
        @Override
        public void serializeWithType(final JsonGenerator g, final SerializerProvider ctxt, final TypeSerializer typeSer) throws IOException {
            this.serialize(g, ctxt);
        }
        
        protected void _serializeNonRecursive(final JsonGenerator g, final JsonNode node) throws IOException {
            if (node instanceof ObjectNode) {
                g.writeStartObject(this, node.size());
                this._serializeNonRecursive(g, new IteratorStack(), node.fields());
            }
            else if (node instanceof ArrayNode) {
                g.writeStartArray(this, node.size());
                this._serializeNonRecursive(g, new IteratorStack(), node.elements());
            }
            else {
                node.serialize(g, this._context);
            }
        }
        
        protected void _serializeNonRecursive(final JsonGenerator g, final IteratorStack stack, final Iterator<?> rootIterator) throws IOException {
            Iterator<?> currIt = rootIterator;
            while (true) {
                if (currIt.hasNext()) {
                    final Object elem = currIt.next();
                    JsonNode value;
                    if (elem instanceof Map.Entry) {
                        final Map.Entry<String, JsonNode> en = (Map.Entry<String, JsonNode>)elem;
                        g.writeFieldName(en.getKey());
                        value = en.getValue();
                    }
                    else {
                        value = (JsonNode)elem;
                    }
                    if (value instanceof ObjectNode) {
                        stack.push(currIt);
                        currIt = value.fields();
                        g.writeStartObject(value, value.size());
                    }
                    else if (value instanceof ArrayNode) {
                        stack.push(currIt);
                        currIt = value.elements();
                        g.writeStartArray(value, value.size());
                    }
                    else if (value instanceof POJONode) {
                        try {
                            value.serialize(g, this._context);
                        }
                        catch (final IOException | RuntimeException e) {
                            g.writeString(String.format("[ERROR: (%s) %s]", e.getClass().getName(), e.getMessage()));
                        }
                    }
                    else {
                        value.serialize(g, this._context);
                    }
                }
                else {
                    if (g.getOutputContext().inArray()) {
                        g.writeEndArray();
                    }
                    else {
                        g.writeEndObject();
                    }
                    currIt = stack.popOrNull();
                    if (currIt == null) {
                        break;
                    }
                    continue;
                }
            }
        }
    }
    
    static final class IteratorStack
    {
        private Iterator<?>[] _stack;
        private int _top;
        private int _end;
        
        public IteratorStack() {
        }
        
        public void push(final Iterator<?> it) {
            if (this._top < this._end) {
                this._stack[this._top++] = it;
                return;
            }
            if (this._stack == null) {
                this._end = 10;
                this._stack = new Iterator[this._end];
            }
            else {
                this._end += Math.min(4000, Math.max(20, this._end >> 1));
                this._stack = Arrays.copyOf(this._stack, this._end);
            }
            this._stack[this._top++] = it;
        }
        
        public Iterator<?> popOrNull() {
            if (this._top == 0) {
                return null;
            }
            final Iterator<?>[] stack = this._stack;
            final int top = this._top - 1;
            this._top = top;
            return stack[top];
        }
    }
}
