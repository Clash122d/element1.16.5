// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.TreeNode;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.RawValue;
import java.util.Arrays;
import java.util.Collection;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.DatatypeFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.JsonNodeFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonPointer;
import java.util.Objects;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import java.io.Serializable;

public class ObjectNode extends ContainerNode<ObjectNode> implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected final Map<String, JsonNode> _children;
    
    public ObjectNode(final JsonNodeFactory nc) {
        super(nc);
        this._children = new LinkedHashMap<String, JsonNode>();
    }
    
    public ObjectNode(final JsonNodeFactory nc, final Map<String, JsonNode> children) {
        super(nc);
        this._children = Objects.requireNonNull(children, "Must not pass `null` for 'children' argument");
    }
    
    @Override
    protected JsonNode _at(final JsonPointer ptr) {
        return this.get(ptr.getMatchingProperty());
    }
    
    @Override
    public ObjectNode deepCopy() {
        final ObjectNode ret = this.objectNode();
        for (final Map.Entry<String, JsonNode> entry : this._children.entrySet()) {
            ret._children.put(entry.getKey(), entry.getValue().deepCopy());
        }
        return ret;
    }
    
    @Deprecated
    @Override
    public ObjectNode with(final String exprOrProperty) {
        final JsonPointer ptr = this._jsonPointerIfValid(exprOrProperty);
        if (ptr != null) {
            return this.withObject(ptr);
        }
        final JsonNode n = this._children.get(exprOrProperty);
        if (n == null) {
            final ObjectNode result = this.objectNode();
            this._children.put(exprOrProperty, result);
            return result;
        }
        if (n instanceof ObjectNode) {
            return (ObjectNode)n;
        }
        throw new UnsupportedOperationException("Property '" + exprOrProperty + "' has value that is not of type `ObjectNode` (but `" + n.getClass().getName() + "`)");
    }
    
    @Override
    public ObjectNode withObject(final String exprOrProperty) {
        final JsonPointer ptr = this._jsonPointerIfValid(exprOrProperty);
        if (ptr != null) {
            return this.withObject(ptr);
        }
        return this.withObjectProperty(exprOrProperty);
    }
    
    @Override
    public ObjectNode withObjectProperty(final String propName) {
        final JsonNode child = this._children.get(propName);
        if (child == null || child.isNull()) {
            return this.putObject(propName);
        }
        if (child.isObject()) {
            return (ObjectNode)child;
        }
        return this._reportWrongNodeType("Cannot replace `JsonNode` of type `%s` with `ObjectNode` for property \"%s\" (default mode `OverwriteMode.%s`)", child.getClass().getName(), propName, OverwriteMode.NULLS);
    }
    
    @Override
    public ArrayNode withArray(final String exprOrProperty) {
        final JsonPointer ptr = this._jsonPointerIfValid(exprOrProperty);
        if (ptr != null) {
            return this.withArray(ptr);
        }
        final JsonNode n = this._children.get(exprOrProperty);
        if (n == null) {
            final ArrayNode result = this.arrayNode();
            this._children.put(exprOrProperty, result);
            return result;
        }
        if (n instanceof ArrayNode) {
            return (ArrayNode)n;
        }
        throw new UnsupportedOperationException("Property '" + exprOrProperty + "' has value that is not of type `ArrayNode` (but `" + n.getClass().getName() + "`)");
    }
    
    @Override
    public ArrayNode withArrayProperty(final String propName) {
        final JsonNode child = this._children.get(propName);
        if (child == null || child.isNull()) {
            return this.putArray(propName);
        }
        if (child.isArray()) {
            return (ArrayNode)child;
        }
        return this._reportWrongNodeType("Cannot replace `JsonNode` of type `%s` with `ArrayNode` for property \"%s\" with (default mode `OverwriteMode.%s`)", child.getClass().getName(), propName, OverwriteMode.NULLS);
    }
    
    @Override
    protected ObjectNode _withObject(final JsonPointer origPtr, final JsonPointer currentPtr, final OverwriteMode overwriteMode, final boolean preferIndex) {
        if (currentPtr.matches()) {
            return this;
        }
        final JsonNode n = this._at(currentPtr);
        if (n != null && n instanceof BaseJsonNode) {
            final ObjectNode found = ((BaseJsonNode)n)._withObject(origPtr, currentPtr.tail(), overwriteMode, preferIndex);
            if (found != null) {
                return found;
            }
            this._withXxxVerifyReplace(origPtr, currentPtr, overwriteMode, preferIndex, n);
        }
        return this._withObjectAddTailProperty(currentPtr, preferIndex);
    }
    
    @Override
    protected ArrayNode _withArray(final JsonPointer origPtr, final JsonPointer currentPtr, final OverwriteMode overwriteMode, final boolean preferIndex) {
        if (currentPtr.matches()) {
            return null;
        }
        final JsonNode n = this._at(currentPtr);
        if (n != null && n instanceof BaseJsonNode) {
            final ArrayNode found = ((BaseJsonNode)n)._withArray(origPtr, currentPtr.tail(), overwriteMode, preferIndex);
            if (found != null) {
                return found;
            }
            this._withXxxVerifyReplace(origPtr, currentPtr, overwriteMode, preferIndex, n);
        }
        return this._withArrayAddTailProperty(currentPtr, preferIndex);
    }
    
    protected ObjectNode _withObjectAddTailProperty(JsonPointer tail, final boolean preferIndex) {
        final String propName = tail.getMatchingProperty();
        tail = tail.tail();
        if (tail.matches()) {
            return this.putObject(propName);
        }
        if (preferIndex && tail.mayMatchElement()) {
            return this.putArray(propName)._withObjectAddTailElement(tail, preferIndex);
        }
        return this.putObject(propName)._withObjectAddTailProperty(tail, preferIndex);
    }
    
    protected ArrayNode _withArrayAddTailProperty(JsonPointer tail, final boolean preferIndex) {
        final String propName = tail.getMatchingProperty();
        tail = tail.tail();
        if (tail.matches()) {
            return this.putArray(propName);
        }
        if (preferIndex && tail.mayMatchElement()) {
            return this.putArray(propName)._withArrayAddTailElement(tail, preferIndex);
        }
        return this.putObject(propName)._withArrayAddTailProperty(tail, preferIndex);
    }
    
    @Override
    public boolean isEmpty(final SerializerProvider serializers) {
        return this._children.isEmpty();
    }
    
    @Override
    public JsonNodeType getNodeType() {
        return JsonNodeType.OBJECT;
    }
    
    @Override
    public final boolean isObject() {
        return true;
    }
    
    @Override
    public JsonToken asToken() {
        return JsonToken.START_OBJECT;
    }
    
    @Override
    public int size() {
        return this._children.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this._children.isEmpty();
    }
    
    @Override
    public Iterator<JsonNode> elements() {
        return this._children.values().iterator();
    }
    
    @Override
    public JsonNode get(final int index) {
        return null;
    }
    
    @Override
    public JsonNode get(final String propertyName) {
        return this._children.get(propertyName);
    }
    
    @Override
    public Iterator<String> fieldNames() {
        return this._children.keySet().iterator();
    }
    
    @Override
    public JsonNode path(final int index) {
        return MissingNode.getInstance();
    }
    
    @Override
    public JsonNode path(final String propertyName) {
        final JsonNode n = this._children.get(propertyName);
        if (n != null) {
            return n;
        }
        return MissingNode.getInstance();
    }
    
    @Override
    public JsonNode required(final String propertyName) {
        final JsonNode n = this._children.get(propertyName);
        if (n != null) {
            return n;
        }
        return this._reportRequiredViolation("No value for property '%s' of `ObjectNode`", propertyName);
    }
    
    @Override
    public Iterator<Map.Entry<String, JsonNode>> fields() {
        return this._children.entrySet().iterator();
    }
    
    @Override
    public Set<Map.Entry<String, JsonNode>> properties() {
        return this._children.entrySet();
    }
    
    @Override
    public boolean equals(final Comparator<JsonNode> comparator, final JsonNode o) {
        if (!(o instanceof ObjectNode)) {
            return false;
        }
        final ObjectNode other = (ObjectNode)o;
        final Map<String, JsonNode> m1 = this._children;
        final Map<String, JsonNode> m2 = other._children;
        final int len = m1.size();
        if (m2.size() != len) {
            return false;
        }
        for (final Map.Entry<String, JsonNode> entry : m1.entrySet()) {
            final JsonNode v2 = m2.get(entry.getKey());
            if (v2 == null || !entry.getValue().equals(comparator, v2)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public JsonNode findValue(final String propertyName) {
        final JsonNode jsonNode = this._children.get(propertyName);
        if (jsonNode != null) {
            return jsonNode;
        }
        for (final JsonNode child : this._children.values()) {
            final JsonNode value = child.findValue(propertyName);
            if (value != null) {
                return value;
            }
        }
        return null;
    }
    
    @Override
    public List<JsonNode> findValues(final String propertyName, List<JsonNode> foundSoFar) {
        for (final Map.Entry<String, JsonNode> entry : this._children.entrySet()) {
            if (propertyName.equals(entry.getKey())) {
                if (foundSoFar == null) {
                    foundSoFar = new ArrayList<JsonNode>();
                }
                foundSoFar.add(entry.getValue());
            }
            else {
                foundSoFar = entry.getValue().findValues(propertyName, foundSoFar);
            }
        }
        return foundSoFar;
    }
    
    @Override
    public List<String> findValuesAsText(final String propertyName, List<String> foundSoFar) {
        for (final Map.Entry<String, JsonNode> entry : this._children.entrySet()) {
            if (propertyName.equals(entry.getKey())) {
                if (foundSoFar == null) {
                    foundSoFar = new ArrayList<String>();
                }
                foundSoFar.add(entry.getValue().asText());
            }
            else {
                foundSoFar = entry.getValue().findValuesAsText(propertyName, foundSoFar);
            }
        }
        return foundSoFar;
    }
    
    @Override
    public ObjectNode findParent(final String propertyName) {
        final JsonNode jsonNode = this._children.get(propertyName);
        if (jsonNode != null) {
            return this;
        }
        for (final JsonNode child : this._children.values()) {
            final JsonNode value = child.findParent(propertyName);
            if (value != null) {
                return (ObjectNode)value;
            }
        }
        return null;
    }
    
    @Override
    public List<JsonNode> findParents(final String propertyName, List<JsonNode> foundSoFar) {
        for (final Map.Entry<String, JsonNode> entry : this._children.entrySet()) {
            if (propertyName.equals(entry.getKey())) {
                if (foundSoFar == null) {
                    foundSoFar = new ArrayList<JsonNode>();
                }
                foundSoFar.add(this);
            }
            else {
                foundSoFar = entry.getValue().findParents(propertyName, foundSoFar);
            }
        }
        return foundSoFar;
    }
    
    @Override
    public void serialize(final JsonGenerator g, final SerializerProvider provider) throws IOException {
        if (provider != null) {
            final boolean trimEmptyArray = !provider.isEnabled(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS);
            final boolean skipNulls = !provider.isEnabled(JsonNodeFeature.WRITE_NULL_PROPERTIES);
            if (trimEmptyArray || skipNulls) {
                g.writeStartObject(this);
                this.serializeFilteredContents(g, provider, trimEmptyArray, skipNulls);
                g.writeEndObject();
                return;
            }
        }
        g.writeStartObject(this);
        for (final Map.Entry<String, JsonNode> en : this._contentsToSerialize(provider).entrySet()) {
            final JsonNode value = en.getValue();
            g.writeFieldName(en.getKey());
            value.serialize(g, provider);
        }
        g.writeEndObject();
    }
    
    @Override
    public void serializeWithType(final JsonGenerator g, final SerializerProvider provider, final TypeSerializer typeSer) throws IOException {
        boolean trimEmptyArray = false;
        boolean skipNulls = false;
        if (provider != null) {
            trimEmptyArray = !provider.isEnabled(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS);
            skipNulls = !provider.isEnabled(JsonNodeFeature.WRITE_NULL_PROPERTIES);
        }
        final WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer.typeId(this, JsonToken.START_OBJECT));
        if (trimEmptyArray || skipNulls) {
            this.serializeFilteredContents(g, provider, trimEmptyArray, skipNulls);
        }
        else {
            for (final Map.Entry<String, JsonNode> en : this._contentsToSerialize(provider).entrySet()) {
                final JsonNode value = en.getValue();
                g.writeFieldName(en.getKey());
                value.serialize(g, provider);
            }
        }
        typeSer.writeTypeSuffix(g, typeIdDef);
    }
    
    protected void serializeFilteredContents(final JsonGenerator g, final SerializerProvider ctxt, final boolean trimEmptyArray, final boolean skipNulls) throws IOException {
        for (final Map.Entry<String, JsonNode> en : this._contentsToSerialize(ctxt).entrySet()) {
            final JsonNode value = en.getValue();
            if (trimEmptyArray && value.isArray() && value.isEmpty(ctxt)) {
                continue;
            }
            if (skipNulls && value.isNull()) {
                continue;
            }
            g.writeFieldName(en.getKey());
            value.serialize(g, ctxt);
        }
    }
    
    protected Map<String, JsonNode> _contentsToSerialize(final SerializerProvider ctxt) {
        if (ctxt.isEnabled(JsonNodeFeature.WRITE_PROPERTIES_SORTED) && !this._children.isEmpty() && !(this._children instanceof TreeMap)) {
            return new TreeMap<String, JsonNode>(this._children);
        }
        return this._children;
    }
    
    public <T extends JsonNode> T set(final String propertyName, JsonNode value) {
        if (value == null) {
            value = this.nullNode();
        }
        this._children.put(propertyName, value);
        return (T)this;
    }
    
    public <T extends JsonNode> T setAll(final Map<String, ? extends JsonNode> properties) {
        for (final Map.Entry<String, ? extends JsonNode> en : properties.entrySet()) {
            JsonNode n = (JsonNode)en.getValue();
            if (n == null) {
                n = this.nullNode();
            }
            this._children.put(en.getKey(), n);
        }
        return (T)this;
    }
    
    public <T extends JsonNode> T setAll(final ObjectNode other) {
        this._children.putAll(other._children);
        return (T)this;
    }
    
    public JsonNode replace(final String propertyName, JsonNode value) {
        if (value == null) {
            value = this.nullNode();
        }
        return this._children.put(propertyName, value);
    }
    
    public <T extends JsonNode> T without(final String propertyName) {
        this._children.remove(propertyName);
        return (T)this;
    }
    
    public <T extends JsonNode> T without(final Collection<String> propertyNames) {
        this._children.keySet().removeAll(propertyNames);
        return (T)this;
    }
    
    @Deprecated
    public JsonNode put(final String propertyName, JsonNode value) {
        if (value == null) {
            value = this.nullNode();
        }
        return this._children.put(propertyName, value);
    }
    
    public JsonNode putIfAbsent(final String propertyName, JsonNode value) {
        if (value == null) {
            value = this.nullNode();
        }
        return this._children.putIfAbsent(propertyName, value);
    }
    
    public JsonNode remove(final String propertyName) {
        return this._children.remove(propertyName);
    }
    
    public ObjectNode remove(final Collection<String> propertyNames) {
        this._children.keySet().removeAll(propertyNames);
        return this;
    }
    
    @Override
    public ObjectNode removeAll() {
        this._children.clear();
        return this;
    }
    
    @Deprecated
    public JsonNode putAll(final Map<String, ? extends JsonNode> properties) {
        return this.setAll(properties);
    }
    
    @Deprecated
    public JsonNode putAll(final ObjectNode other) {
        return this.setAll(other);
    }
    
    public ObjectNode retain(final Collection<String> propertyNames) {
        this._children.keySet().retainAll(propertyNames);
        return this;
    }
    
    public ObjectNode retain(final String... propertyNames) {
        return this.retain(Arrays.asList(propertyNames));
    }
    
    public ArrayNode putArray(final String propertyName) {
        final ArrayNode n = this.arrayNode();
        this._put(propertyName, n);
        return n;
    }
    
    public ObjectNode putObject(final String propertyName) {
        final ObjectNode n = this.objectNode();
        this._put(propertyName, n);
        return n;
    }
    
    public ObjectNode putPOJO(final String propertyName, final Object pojo) {
        return this._put(propertyName, this.pojoNode(pojo));
    }
    
    public ObjectNode putRawValue(final String propertyName, final RawValue raw) {
        return this._put(propertyName, this.rawValueNode(raw));
    }
    
    public ObjectNode putNull(final String propertyName) {
        this._children.put(propertyName, this.nullNode());
        return this;
    }
    
    public ObjectNode put(final String propertyName, final short v) {
        return this._put(propertyName, this.numberNode(v));
    }
    
    public ObjectNode put(final String fieldName, final Short v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.numberNode((short)v));
    }
    
    public ObjectNode put(final String fieldName, final int v) {
        return this._put(fieldName, this.numberNode(v));
    }
    
    public ObjectNode put(final String fieldName, final Integer v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.numberNode((int)v));
    }
    
    public ObjectNode put(final String fieldName, final long v) {
        return this._put(fieldName, this.numberNode(v));
    }
    
    public ObjectNode put(final String fieldName, final Long v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.numberNode((long)v));
    }
    
    public ObjectNode put(final String fieldName, final float v) {
        return this._put(fieldName, this.numberNode(v));
    }
    
    public ObjectNode put(final String fieldName, final Float v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.numberNode((float)v));
    }
    
    public ObjectNode put(final String fieldName, final double v) {
        return this._put(fieldName, this.numberNode(v));
    }
    
    public ObjectNode put(final String fieldName, final Double v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.numberNode((double)v));
    }
    
    public ObjectNode put(final String fieldName, final BigDecimal v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.numberNode(v));
    }
    
    public ObjectNode put(final String fieldName, final BigInteger v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.numberNode(v));
    }
    
    public ObjectNode put(final String fieldName, final String v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.textNode(v));
    }
    
    public ObjectNode put(final String fieldName, final boolean v) {
        return this._put(fieldName, this.booleanNode(v));
    }
    
    public ObjectNode put(final String fieldName, final Boolean v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.booleanNode(v));
    }
    
    public ObjectNode put(final String fieldName, final byte[] v) {
        return this._put(fieldName, (v == null) ? this.nullNode() : this.binaryNode(v));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o != null && o instanceof ObjectNode && this._childrenEqual((ObjectNode)o));
    }
    
    protected boolean _childrenEqual(final ObjectNode other) {
        return this._children.equals(other._children);
    }
    
    @Override
    public int hashCode() {
        return this._children.hashCode();
    }
    
    protected ObjectNode _put(final String fieldName, final JsonNode value) {
        this._children.put(fieldName, value);
        return this;
    }
}
