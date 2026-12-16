// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.json;

import java.math.BigDecimal;
import java.math.BigInteger;
import com.fasterxml.jackson.databind.node.TextNode;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.List;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import lonelibs.com.jayway.jsonpath.JsonPathException;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import lonelibs.com.jayway.jsonpath.InvalidJsonException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonJsonNodeJsonProvider extends AbstractJsonProvider
{
    private static final ObjectMapper defaultObjectMapper;
    protected ObjectMapper objectMapper;
    
    public ObjectMapper getObjectMapper() {
        return this.objectMapper;
    }
    
    public JacksonJsonNodeJsonProvider() {
        this(JacksonJsonNodeJsonProvider.defaultObjectMapper);
    }
    
    public JacksonJsonNodeJsonProvider(final ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    
    @Override
    public Object parse(final String json) throws InvalidJsonException {
        try {
            return this.objectMapper.readTree(json);
        }
        catch (final IOException e) {
            throw new InvalidJsonException(e, json);
        }
    }
    
    @Override
    public Object parse(final byte[] json) throws InvalidJsonException {
        try {
            return this.objectMapper.readTree(json);
        }
        catch (final IOException e) {
            throw new InvalidJsonException(e, new String(json, StandardCharsets.UTF_8));
        }
    }
    
    @Override
    public Object parse(final InputStream jsonStream, final String charset) throws InvalidJsonException {
        try {
            return this.objectMapper.readTree((Reader)new InputStreamReader(jsonStream, charset));
        }
        catch (final IOException e) {
            throw new InvalidJsonException(e);
        }
    }
    
    @Override
    public String toJson(final Object obj) {
        if (!(obj instanceof JsonNode)) {
            throw new JsonPathException("Not a JSON Node");
        }
        return obj.toString();
    }
    
    @Override
    public Object createArray() {
        return JsonNodeFactory.instance.arrayNode();
    }
    
    @Override
    public Object createMap() {
        return JsonNodeFactory.instance.objectNode();
    }
    
    @Override
    public Object unwrap(final Object o) {
        if (o == null) {
            return null;
        }
        if (!(o instanceof JsonNode)) {
            return o;
        }
        final JsonNode e = (JsonNode)o;
        if (e.isValueNode()) {
            if (e.isTextual()) {
                return e.asText();
            }
            if (e.isBoolean()) {
                return e.asBoolean();
            }
            if (e.isInt()) {
                return e.asInt();
            }
            if (e.isLong()) {
                return e.asLong();
            }
            if (e.isBigInteger()) {
                return e.bigIntegerValue();
            }
            if (e.isDouble()) {
                return e.doubleValue();
            }
            if (e.isFloat()) {
                return e.floatValue();
            }
            if (e.isBigDecimal()) {
                return e.decimalValue();
            }
            if (e.isNull()) {
                return null;
            }
        }
        return o;
    }
    
    @Override
    public boolean isArray(final Object obj) {
        return obj instanceof ArrayNode || obj instanceof List;
    }
    
    @Override
    public Object getArrayIndex(final Object obj, final int idx) {
        return this.toJsonArray(obj).get(idx);
    }
    
    @Override
    public void setArrayIndex(final Object array, final int index, final Object newValue) {
        if (!this.isArray(array)) {
            throw new UnsupportedOperationException();
        }
        final ArrayNode arrayNode = this.toJsonArray(array);
        if (index == arrayNode.size()) {
            arrayNode.add(this.createJsonElement(newValue));
        }
        else {
            arrayNode.set(index, this.createJsonElement(newValue));
        }
    }
    
    @Override
    public Object getMapValue(final Object obj, final String key) {
        final ObjectNode jsonObject = this.toJsonObject(obj);
        final Object o = jsonObject.get(key);
        if (!jsonObject.has(key)) {
            return JacksonJsonNodeJsonProvider.UNDEFINED;
        }
        return o;
    }
    
    @Override
    public void setProperty(final Object obj, final Object key, final Object value) {
        if (this.isMap(obj)) {
            this.setValueInObjectNode((ObjectNode)obj, key, value);
        }
        else {
            final ArrayNode array = (ArrayNode)obj;
            int index;
            if (key != null) {
                index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
            }
            else {
                index = array.size();
            }
            if (index == array.size()) {
                array.add(this.createJsonElement(value));
            }
            else {
                array.set(index, this.createJsonElement(value));
            }
        }
    }
    
    @Override
    public void removeProperty(final Object obj, final Object key) {
        if (this.isMap(obj)) {
            this.toJsonObject(obj).remove(key.toString());
        }
        else {
            final ArrayNode array = this.toJsonArray(obj);
            final int index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
            array.remove(index);
        }
    }
    
    @Override
    public boolean isMap(final Object obj) {
        return obj instanceof ObjectNode;
    }
    
    @Override
    public Collection<String> getPropertyKeys(final Object obj) {
        final List<String> keys = new ArrayList<String>();
        final Iterator<String> iter = this.toJsonObject(obj).fieldNames();
        while (iter.hasNext()) {
            keys.add(iter.next());
        }
        return keys;
    }
    
    @Override
    public int length(final Object obj) {
        if (this.isArray(obj)) {
            return this.toJsonArray(obj).size();
        }
        if (this.isMap(obj)) {
            return this.toJsonObject(obj).size();
        }
        if (obj instanceof TextNode) {
            final TextNode element = (TextNode)obj;
            return element.size();
        }
        throw new JsonPathException("length operation can not applied to " + ((obj != null) ? obj.getClass().getName() : "null"));
    }
    
    @Override
    public Iterable<?> toIterable(final Object obj) {
        final ArrayNode arr = this.toJsonArray(obj);
        final Iterator<?> iterator = arr.iterator();
        return new Iterable<Object>() {
            @Override
            public Iterator<Object> iterator() {
                return new Iterator<Object>() {
                    @Override
                    public boolean hasNext() {
                        return iterator.hasNext();
                    }
                    
                    @Override
                    public Object next() {
                        return JacksonJsonNodeJsonProvider.this.unwrap(iterator.next());
                    }
                };
            }
        };
    }
    
    private JsonNode createJsonElement(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof JsonNode) {
            return (JsonNode)o;
        }
        return this.objectMapper.valueToTree(o);
    }
    
    private ArrayNode toJsonArray(final Object o) {
        return (ArrayNode)o;
    }
    
    private ObjectNode toJsonObject(final Object o) {
        return (ObjectNode)o;
    }
    
    private void setValueInObjectNode(final ObjectNode objectNode, final Object key, final Object value) {
        if (value instanceof JsonNode) {
            objectNode.set(key.toString(), (JsonNode)value);
        }
        else if (value instanceof String) {
            objectNode.put(key.toString(), (String)value);
        }
        else if (value instanceof Integer) {
            objectNode.put(key.toString(), (Integer)value);
        }
        else if (value instanceof Long) {
            objectNode.put(key.toString(), (Long)value);
        }
        else if (value instanceof Short) {
            objectNode.put(key.toString(), (Short)value);
        }
        else if (value instanceof BigInteger) {
            objectNode.put(key.toString(), (BigInteger)value);
        }
        else if (value instanceof Double) {
            objectNode.put(key.toString(), (Double)value);
        }
        else if (value instanceof Float) {
            objectNode.put(key.toString(), (Float)value);
        }
        else if (value instanceof BigDecimal) {
            objectNode.put(key.toString(), (BigDecimal)value);
        }
        else if (value instanceof Boolean) {
            objectNode.put(key.toString(), (Boolean)value);
        }
        else if (value instanceof byte[]) {
            objectNode.put(key.toString(), (byte[])value);
        }
        else if (value == null) {
            objectNode.set(key.toString(), (JsonNode)null);
        }
        else {
            objectNode.set(key.toString(), this.createJsonElement(value));
        }
    }
    
    static {
        defaultObjectMapper = new ObjectMapper();
    }
}
