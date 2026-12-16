// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.RawValue;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import java.io.Serializable;

public class JsonNodeFactory implements Serializable, JsonNodeCreator
{
    private static final long serialVersionUID = 1L;
    protected static final int MAX_ELEMENT_INDEX_FOR_INSERT = 9999;
    @Deprecated
    private final boolean _cfgBigDecimalExact;
    public static final JsonNodeFactory instance;
    
    public JsonNodeFactory(final boolean bigDecimalExact) {
        this._cfgBigDecimalExact = bigDecimalExact;
    }
    
    protected JsonNodeFactory() {
        this(false);
    }
    
    @Deprecated
    public static JsonNodeFactory withExactBigDecimals(final boolean bigDecimalExact) {
        return new JsonNodeFactory(bigDecimalExact);
    }
    
    public int getMaxElementIndexForInsert() {
        return 9999;
    }
    
    public boolean willStripTrailingBigDecimalZeroes() {
        return !this._cfgBigDecimalExact;
    }
    
    @Override
    public BooleanNode booleanNode(final boolean v) {
        return v ? BooleanNode.getTrue() : BooleanNode.getFalse();
    }
    
    @Override
    public NullNode nullNode() {
        return NullNode.getInstance();
    }
    
    public JsonNode missingNode() {
        return MissingNode.getInstance();
    }
    
    @Override
    public NumericNode numberNode(final byte v) {
        return IntNode.valueOf(v);
    }
    
    @Override
    public ValueNode numberNode(final Byte value) {
        return (value == null) ? this.nullNode() : IntNode.valueOf(value);
    }
    
    @Override
    public NumericNode numberNode(final short v) {
        return ShortNode.valueOf(v);
    }
    
    @Override
    public ValueNode numberNode(final Short value) {
        return (value == null) ? this.nullNode() : ShortNode.valueOf(value);
    }
    
    @Override
    public NumericNode numberNode(final int v) {
        return IntNode.valueOf(v);
    }
    
    @Override
    public ValueNode numberNode(final Integer value) {
        return (value == null) ? this.nullNode() : IntNode.valueOf(value);
    }
    
    @Override
    public NumericNode numberNode(final long v) {
        return LongNode.valueOf(v);
    }
    
    @Override
    public ValueNode numberNode(final Long v) {
        if (v == null) {
            return this.nullNode();
        }
        return LongNode.valueOf(v);
    }
    
    @Override
    public ValueNode numberNode(final BigInteger v) {
        if (v == null) {
            return this.nullNode();
        }
        return BigIntegerNode.valueOf(v);
    }
    
    @Override
    public NumericNode numberNode(final float v) {
        return FloatNode.valueOf(v);
    }
    
    @Override
    public ValueNode numberNode(final Float value) {
        return (value == null) ? this.nullNode() : FloatNode.valueOf(value);
    }
    
    @Override
    public NumericNode numberNode(final double v) {
        return DoubleNode.valueOf(v);
    }
    
    @Override
    public ValueNode numberNode(final Double value) {
        return (value == null) ? this.nullNode() : DoubleNode.valueOf(value);
    }
    
    @Override
    public ValueNode numberNode(final BigDecimal v) {
        if (v == null) {
            return this.nullNode();
        }
        return DecimalNode.valueOf(v);
    }
    
    @Override
    public TextNode textNode(final String text) {
        return TextNode.valueOf(text);
    }
    
    @Override
    public BinaryNode binaryNode(final byte[] data) {
        return BinaryNode.valueOf(data);
    }
    
    @Override
    public BinaryNode binaryNode(final byte[] data, final int offset, final int length) {
        return BinaryNode.valueOf(data, offset, length);
    }
    
    @Override
    public ArrayNode arrayNode() {
        return new ArrayNode(this);
    }
    
    @Override
    public ArrayNode arrayNode(final int capacity) {
        return new ArrayNode(this, capacity);
    }
    
    @Override
    public ObjectNode objectNode() {
        return new ObjectNode(this);
    }
    
    @Override
    public ValueNode pojoNode(final Object pojo) {
        return new POJONode(pojo);
    }
    
    @Override
    public ValueNode rawValueNode(final RawValue value) {
        return new POJONode(value);
    }
    
    protected boolean _inIntRange(final long l) {
        final int i = (int)l;
        final long l2 = i;
        return l2 == l;
    }
    
    static {
        instance = new JsonNodeFactory();
    }
}
