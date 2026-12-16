// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.TreeNode;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.RawValue;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonPointer;
import java.util.Objects;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.io.Serializable;

public class ArrayNode extends ContainerNode<ArrayNode> implements Serializable
{
    private static final long serialVersionUID = 1L;
    private final List<JsonNode> _children;
    
    public ArrayNode(final JsonNodeFactory nf) {
        super(nf);
        this._children = new ArrayList<JsonNode>();
    }
    
    public ArrayNode(final JsonNodeFactory nf, final int capacity) {
        super(nf);
        this._children = new ArrayList<JsonNode>(capacity);
    }
    
    public ArrayNode(final JsonNodeFactory nf, final List<JsonNode> children) {
        super(nf);
        this._children = Objects.requireNonNull(children, "Must not pass `null` for 'children' argument");
    }
    
    @Override
    protected JsonNode _at(final JsonPointer ptr) {
        return this.get(ptr.getMatchingIndex());
    }
    
    @Override
    public ArrayNode deepCopy() {
        final ArrayNode ret = this.arrayNode(this._children.size());
        for (final JsonNode element : this._children) {
            ret._children.add(element.deepCopy());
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
        return super.with(exprOrProperty);
    }
    
    @Override
    public ArrayNode withArray(final String exprOrProperty) {
        final JsonPointer ptr = this._jsonPointerIfValid(exprOrProperty);
        if (ptr != null) {
            return this.withArray(ptr);
        }
        return super.withArray(exprOrProperty);
    }
    
    @Override
    protected ObjectNode _withObject(final JsonPointer origPtr, final JsonPointer currentPtr, final OverwriteMode overwriteMode, final boolean preferIndex) {
        if (currentPtr.matches()) {
            return null;
        }
        final JsonNode n = this._at(currentPtr);
        if (n != null && n instanceof BaseJsonNode) {
            final ObjectNode found = ((BaseJsonNode)n)._withObject(origPtr, currentPtr.tail(), overwriteMode, preferIndex);
            if (found != null) {
                return found;
            }
            this._withXxxVerifyReplace(origPtr, currentPtr, overwriteMode, preferIndex, n);
        }
        return this._withObjectAddTailElement(currentPtr, preferIndex);
    }
    
    @Override
    protected ArrayNode _withArray(final JsonPointer origPtr, final JsonPointer currentPtr, final OverwriteMode overwriteMode, final boolean preferIndex) {
        if (currentPtr.matches()) {
            return this;
        }
        final JsonNode n = this._at(currentPtr);
        if (n != null && n instanceof BaseJsonNode) {
            final ArrayNode found = ((BaseJsonNode)n)._withArray(origPtr, currentPtr.tail(), overwriteMode, preferIndex);
            if (found != null) {
                return found;
            }
            this._withXxxVerifyReplace(origPtr, currentPtr, overwriteMode, preferIndex, n);
        }
        return this._withArrayAddTailElement(currentPtr, preferIndex);
    }
    
    protected ObjectNode _withObjectAddTailElement(JsonPointer tail, final boolean preferIndex) {
        final int index = tail.getMatchingIndex();
        if (index < 0) {
            return null;
        }
        tail = tail.tail();
        if (tail.matches()) {
            final ObjectNode result = this.objectNode();
            this._withXxxSetArrayElement(index, result);
            return result;
        }
        if (preferIndex && tail.mayMatchElement()) {
            final ArrayNode next = this.arrayNode();
            this._withXxxSetArrayElement(index, next);
            return next._withObjectAddTailElement(tail, preferIndex);
        }
        final ObjectNode next2 = this.objectNode();
        this._withXxxSetArrayElement(index, next2);
        return next2._withObjectAddTailProperty(tail, preferIndex);
    }
    
    protected ArrayNode _withArrayAddTailElement(JsonPointer tail, final boolean preferIndex) {
        final int index = tail.getMatchingIndex();
        if (index < 0) {
            return null;
        }
        tail = tail.tail();
        if (tail.matches()) {
            final ArrayNode result = this.arrayNode();
            this._withXxxSetArrayElement(index, result);
            return result;
        }
        if (preferIndex && tail.mayMatchElement()) {
            final ArrayNode next = this.arrayNode();
            this._withXxxSetArrayElement(index, next);
            return next._withArrayAddTailElement(tail, preferIndex);
        }
        final ObjectNode next2 = this.objectNode();
        this._withXxxSetArrayElement(index, next2);
        return next2._withArrayAddTailProperty(tail, preferIndex);
    }
    
    protected void _withXxxSetArrayElement(final int index, final JsonNode value) {
        if (index >= this.size()) {
            final int max = this._nodeFactory.getMaxElementIndexForInsert();
            if (index > max) {
                this._reportWrongNodeOperation("Too big Array index (%d; max %d) to use for insert with `JsonPointer`", index, max);
            }
            while (index >= this.size()) {
                this.addNull();
            }
        }
        this.set(index, value);
    }
    
    @Override
    public boolean isEmpty(final SerializerProvider serializers) {
        return this._children.isEmpty();
    }
    
    @Override
    public JsonNodeType getNodeType() {
        return JsonNodeType.ARRAY;
    }
    
    @Override
    public boolean isArray() {
        return true;
    }
    
    @Override
    public JsonToken asToken() {
        return JsonToken.START_ARRAY;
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
        return this._children.listIterator();
    }
    
    @Override
    public JsonNode get(final int index) {
        if (index >= 0 && index < this._children.size()) {
            return this._children.get(index);
        }
        return null;
    }
    
    @Override
    public JsonNode get(final String fieldName) {
        return null;
    }
    
    @Override
    public JsonNode path(final String fieldName) {
        return MissingNode.getInstance();
    }
    
    @Override
    public JsonNode path(final int index) {
        if (index >= 0 && index < this._children.size()) {
            return this._children.get(index);
        }
        return MissingNode.getInstance();
    }
    
    @Override
    public JsonNode required(final int index) {
        if (index >= 0 && index < this._children.size()) {
            return this._children.get(index);
        }
        return this._reportRequiredViolation("No value at index #%d [0, %d) of `ArrayNode`", index, this._children.size());
    }
    
    @Override
    public boolean equals(final Comparator<JsonNode> comparator, final JsonNode o) {
        if (!(o instanceof ArrayNode)) {
            return false;
        }
        final ArrayNode other = (ArrayNode)o;
        final int len = this._children.size();
        if (other.size() != len) {
            return false;
        }
        final List<JsonNode> l1 = this._children;
        final List<JsonNode> l2 = other._children;
        for (int i = 0; i < len; ++i) {
            if (!l1.get(i).equals(comparator, l2.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void serialize(final JsonGenerator g, final SerializerProvider provider) throws IOException {
        final List<JsonNode> c = this._children;
        final int size = c.size();
        g.writeStartArray(this, size);
        for (int i = 0; i < size; ++i) {
            final JsonNode value = c.get(i);
            value.serialize(g, provider);
        }
        g.writeEndArray();
    }
    
    @Override
    public void serializeWithType(final JsonGenerator g, final SerializerProvider provider, final TypeSerializer typeSer) throws IOException {
        final WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer.typeId(this, JsonToken.START_ARRAY));
        for (final JsonNode n : this._children) {
            ((BaseJsonNode)n).serialize(g, provider);
        }
        typeSer.writeTypeSuffix(g, typeIdDef);
    }
    
    @Override
    public JsonNode findValue(final String fieldName) {
        for (final JsonNode node : this._children) {
            final JsonNode value = node.findValue(fieldName);
            if (value != null) {
                return value;
            }
        }
        return null;
    }
    
    @Override
    public List<JsonNode> findValues(final String fieldName, List<JsonNode> foundSoFar) {
        for (final JsonNode node : this._children) {
            foundSoFar = node.findValues(fieldName, foundSoFar);
        }
        return foundSoFar;
    }
    
    @Override
    public List<String> findValuesAsText(final String fieldName, List<String> foundSoFar) {
        for (final JsonNode node : this._children) {
            foundSoFar = node.findValuesAsText(fieldName, foundSoFar);
        }
        return foundSoFar;
    }
    
    @Override
    public ObjectNode findParent(final String fieldName) {
        for (final JsonNode node : this._children) {
            final JsonNode parent = node.findParent(fieldName);
            if (parent != null) {
                return (ObjectNode)parent;
            }
        }
        return null;
    }
    
    @Override
    public List<JsonNode> findParents(final String fieldName, List<JsonNode> foundSoFar) {
        for (final JsonNode node : this._children) {
            foundSoFar = node.findParents(fieldName, foundSoFar);
        }
        return foundSoFar;
    }
    
    public JsonNode set(final int index, JsonNode value) {
        if (value == null) {
            value = this.nullNode();
        }
        if (index < 0 || index >= this._children.size()) {
            throw new IndexOutOfBoundsException("Illegal index " + index + ", array size " + this.size());
        }
        return this._children.set(index, value);
    }
    
    public ArrayNode add(JsonNode value) {
        if (value == null) {
            value = this.nullNode();
        }
        this._add(value);
        return this;
    }
    
    public ArrayNode addAll(final ArrayNode other) {
        this._children.addAll(other._children);
        return this;
    }
    
    public ArrayNode addAll(final Collection<? extends JsonNode> nodes) {
        for (final JsonNode node : nodes) {
            this.add(node);
        }
        return this;
    }
    
    public ArrayNode insert(final int index, JsonNode value) {
        if (value == null) {
            value = this.nullNode();
        }
        this._insert(index, value);
        return this;
    }
    
    public JsonNode remove(final int index) {
        if (index >= 0 && index < this._children.size()) {
            return this._children.remove(index);
        }
        return null;
    }
    
    @Override
    public ArrayNode removeAll() {
        this._children.clear();
        return this;
    }
    
    public ArrayNode addArray() {
        final ArrayNode n = this.arrayNode();
        this._add(n);
        return n;
    }
    
    public ObjectNode addObject() {
        final ObjectNode n = this.objectNode();
        this._add(n);
        return n;
    }
    
    public ArrayNode addPOJO(final Object pojo) {
        return this._add((pojo == null) ? this.nullNode() : this.pojoNode(pojo));
    }
    
    public ArrayNode addRawValue(final RawValue raw) {
        return this._add((raw == null) ? this.nullNode() : this.rawValueNode(raw));
    }
    
    public ArrayNode addNull() {
        return this._add(this.nullNode());
    }
    
    public ArrayNode add(final short v) {
        return this._add(this.numberNode(v));
    }
    
    public ArrayNode add(final Short v) {
        return this._add((v == null) ? this.nullNode() : this.numberNode((short)v));
    }
    
    public ArrayNode add(final int v) {
        return this._add(this.numberNode(v));
    }
    
    public ArrayNode add(final Integer v) {
        return this._add((v == null) ? this.nullNode() : this.numberNode((int)v));
    }
    
    public ArrayNode add(final long v) {
        return this._add(this.numberNode(v));
    }
    
    public ArrayNode add(final Long v) {
        return this._add((v == null) ? this.nullNode() : this.numberNode((long)v));
    }
    
    public ArrayNode add(final float v) {
        return this._add(this.numberNode(v));
    }
    
    public ArrayNode add(final Float v) {
        return this._add((v == null) ? this.nullNode() : this.numberNode((float)v));
    }
    
    public ArrayNode add(final double v) {
        return this._add(this.numberNode(v));
    }
    
    public ArrayNode add(final Double v) {
        return this._add((v == null) ? this.nullNode() : this.numberNode((double)v));
    }
    
    public ArrayNode add(final BigDecimal v) {
        return this._add((v == null) ? this.nullNode() : this.numberNode(v));
    }
    
    public ArrayNode add(final BigInteger v) {
        return this._add((v == null) ? this.nullNode() : this.numberNode(v));
    }
    
    public ArrayNode add(final String v) {
        return this._add((v == null) ? this.nullNode() : this.textNode(v));
    }
    
    public ArrayNode add(final boolean v) {
        return this._add(this.booleanNode(v));
    }
    
    public ArrayNode add(final Boolean v) {
        return this._add((v == null) ? this.nullNode() : this.booleanNode(v));
    }
    
    public ArrayNode add(final byte[] v) {
        return this._add((v == null) ? this.nullNode() : this.binaryNode(v));
    }
    
    public ArrayNode insertArray(final int index) {
        final ArrayNode n = this.arrayNode();
        this._insert(index, n);
        return n;
    }
    
    public ObjectNode insertObject(final int index) {
        final ObjectNode n = this.objectNode();
        this._insert(index, n);
        return n;
    }
    
    public ArrayNode insertNull(final int index) {
        return this._insert(index, this.nullNode());
    }
    
    public ArrayNode insertPOJO(final int index, final Object pojo) {
        return this._insert(index, (pojo == null) ? this.nullNode() : this.pojoNode(pojo));
    }
    
    public ArrayNode insertRawValue(final int index, final RawValue raw) {
        return this._insert(index, (raw == null) ? this.nullNode() : this.rawValueNode(raw));
    }
    
    public ArrayNode insert(final int index, final short v) {
        return this._insert(index, this.numberNode(v));
    }
    
    public ArrayNode insert(final int index, final Short value) {
        return this._insert(index, (value == null) ? this.nullNode() : this.numberNode((short)value));
    }
    
    public ArrayNode insert(final int index, final int v) {
        return this._insert(index, this.numberNode(v));
    }
    
    public ArrayNode insert(final int index, final Integer v) {
        return this._insert(index, (v == null) ? this.nullNode() : this.numberNode((int)v));
    }
    
    public ArrayNode insert(final int index, final long v) {
        return this._insert(index, this.numberNode(v));
    }
    
    public ArrayNode insert(final int index, final Long v) {
        return this._insert(index, (v == null) ? this.nullNode() : this.numberNode((long)v));
    }
    
    public ArrayNode insert(final int index, final float v) {
        return this._insert(index, this.numberNode(v));
    }
    
    public ArrayNode insert(final int index, final Float v) {
        return this._insert(index, (v == null) ? this.nullNode() : this.numberNode((float)v));
    }
    
    public ArrayNode insert(final int index, final double v) {
        return this._insert(index, this.numberNode(v));
    }
    
    public ArrayNode insert(final int index, final Double v) {
        return this._insert(index, (v == null) ? this.nullNode() : this.numberNode((double)v));
    }
    
    public ArrayNode insert(final int index, final BigDecimal v) {
        return this._insert(index, (v == null) ? this.nullNode() : this.numberNode(v));
    }
    
    public ArrayNode insert(final int index, final BigInteger v) {
        return this._insert(index, (v == null) ? this.nullNode() : this.numberNode(v));
    }
    
    public ArrayNode insert(final int index, final String v) {
        return this._insert(index, (v == null) ? this.nullNode() : this.textNode(v));
    }
    
    public ArrayNode insert(final int index, final boolean v) {
        return this._insert(index, this.booleanNode(v));
    }
    
    public ArrayNode insert(final int index, final Boolean value) {
        if (value == null) {
            return this.insertNull(index);
        }
        return this._insert(index, this.booleanNode(value));
    }
    
    public ArrayNode insert(final int index, final byte[] v) {
        if (v == null) {
            return this.insertNull(index);
        }
        return this._insert(index, this.binaryNode(v));
    }
    
    public ArrayNode setNull(final int index) {
        return this._set(index, this.nullNode());
    }
    
    public ArrayNode setPOJO(final int index, final Object pojo) {
        return this._set(index, (pojo == null) ? this.nullNode() : this.pojoNode(pojo));
    }
    
    public ArrayNode setRawValue(final int index, final RawValue raw) {
        return this._set(index, (raw == null) ? this.nullNode() : this.rawValueNode(raw));
    }
    
    public ArrayNode set(final int index, final short v) {
        return this._set(index, this.numberNode(v));
    }
    
    public ArrayNode set(final int index, final Short v) {
        return this._set(index, (v == null) ? this.nullNode() : this.numberNode((short)v));
    }
    
    public ArrayNode set(final int index, final int v) {
        return this._set(index, this.numberNode(v));
    }
    
    public ArrayNode set(final int index, final Integer v) {
        return this._set(index, (v == null) ? this.nullNode() : this.numberNode((int)v));
    }
    
    public ArrayNode set(final int index, final long v) {
        return this._set(index, this.numberNode(v));
    }
    
    public ArrayNode set(final int index, final Long v) {
        return this._set(index, (v == null) ? this.nullNode() : this.numberNode((long)v));
    }
    
    public ArrayNode set(final int index, final float v) {
        return this._set(index, this.numberNode(v));
    }
    
    public ArrayNode set(final int index, final Float v) {
        return this._set(index, (v == null) ? this.nullNode() : this.numberNode((float)v));
    }
    
    public ArrayNode set(final int index, final double v) {
        return this._set(index, this.numberNode(v));
    }
    
    public ArrayNode set(final int index, final Double v) {
        return this._set(index, (v == null) ? this.nullNode() : this.numberNode((double)v));
    }
    
    public ArrayNode set(final int index, final BigDecimal v) {
        return this._set(index, (v == null) ? this.nullNode() : this.numberNode(v));
    }
    
    public ArrayNode set(final int index, final BigInteger v) {
        return this._set(index, (v == null) ? this.nullNode() : this.numberNode(v));
    }
    
    public ArrayNode set(final int index, final String v) {
        return this._set(index, (v == null) ? this.nullNode() : this.textNode(v));
    }
    
    public ArrayNode set(final int index, final boolean v) {
        return this._set(index, this.booleanNode(v));
    }
    
    public ArrayNode set(final int index, final Boolean v) {
        return this._set(index, (v == null) ? this.nullNode() : this.booleanNode(v));
    }
    
    public ArrayNode set(final int index, final byte[] v) {
        return this._set(index, (v == null) ? this.nullNode() : this.binaryNode(v));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o != null && o instanceof ArrayNode && this._children.equals(((ArrayNode)o)._children));
    }
    
    protected boolean _childrenEqual(final ArrayNode other) {
        return this._children.equals(other._children);
    }
    
    @Override
    public int hashCode() {
        return this._children.hashCode();
    }
    
    protected ArrayNode _set(final int index, final JsonNode node) {
        if (index < 0 || index >= this._children.size()) {
            throw new IndexOutOfBoundsException("Illegal index " + index + ", array size " + this.size());
        }
        this._children.set(index, node);
        return this;
    }
    
    protected ArrayNode _add(final JsonNode node) {
        this._children.add(node);
        return this;
    }
    
    protected ArrayNode _insert(final int index, final JsonNode node) {
        if (index < 0) {
            this._children.add(0, node);
        }
        else if (index >= this._children.size()) {
            this._children.add(node);
        }
        else {
            this._children.add(index, node);
        }
        return this;
    }
}
