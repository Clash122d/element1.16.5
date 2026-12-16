// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.RawValue;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.DatatypeFeatures;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.DatatypeFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.JsonNodeFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ContainerNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamReadCapability;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.JsonNodeFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ObjectNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ArrayNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.LogicalType;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;

abstract class BaseNodeDeserializer<T extends JsonNode> extends StdDeserializer<T> implements ContextualDeserializer
{
    protected final Boolean _supportsUpdates;
    protected final boolean _mergeArrays;
    protected final boolean _mergeObjects;
    
    public BaseNodeDeserializer(final Class<T> vc, final Boolean supportsUpdates) {
        super(vc);
        this._supportsUpdates = supportsUpdates;
        this._mergeArrays = true;
        this._mergeObjects = true;
    }
    
    protected BaseNodeDeserializer(final BaseNodeDeserializer<?> base, final boolean mergeArrays, final boolean mergeObjects) {
        super(base);
        this._supportsUpdates = base._supportsUpdates;
        this._mergeArrays = mergeArrays;
        this._mergeObjects = mergeObjects;
    }
    
    @Override
    public Object deserializeWithType(final JsonParser p, final DeserializationContext ctxt, final TypeDeserializer typeDeserializer) throws IOException {
        return typeDeserializer.deserializeTypedFromAny(p, ctxt);
    }
    
    @Override
    public LogicalType logicalType() {
        return LogicalType.Untyped;
    }
    
    @Override
    public boolean isCachable() {
        return true;
    }
    
    @Override
    public Boolean supportsUpdate(final DeserializationConfig config) {
        return this._supportsUpdates;
    }
    
    @Override
    public JsonDeserializer<?> createContextual(final DeserializationContext ctxt, final BeanProperty property) throws JsonMappingException {
        final DeserializationConfig cfg = ctxt.getConfig();
        final Boolean mergeArr = cfg.getDefaultMergeable(ArrayNode.class);
        final Boolean mergeObj = cfg.getDefaultMergeable(ObjectNode.class);
        final Boolean mergeNode = cfg.getDefaultMergeable(JsonNode.class);
        final boolean mergeArrays = _shouldMerge(mergeArr, mergeNode);
        final boolean mergeObjects = _shouldMerge(mergeObj, mergeNode);
        if (mergeArrays != this._mergeArrays || mergeObjects != this._mergeObjects) {
            return this._createWithMerge(mergeArrays, mergeObjects);
        }
        return this;
    }
    
    private static boolean _shouldMerge(final Boolean specificMerge, final Boolean generalMerge) {
        if (specificMerge != null) {
            return specificMerge;
        }
        return generalMerge == null || generalMerge;
    }
    
    protected abstract JsonDeserializer<?> _createWithMerge(final boolean p0, final boolean p1);
    
    protected void _handleDuplicateField(final JsonParser p, final DeserializationContext ctxt, final JsonNodeFactory nodeFactory, final String fieldName, final ObjectNode objectNode, final JsonNode oldValue, final JsonNode newValue) throws IOException {
        if (ctxt.isEnabled(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)) {
            ctxt.reportInputMismatch(JsonNode.class, "Duplicate field '%s' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled", fieldName);
        }
        if (ctxt.isEnabled(StreamReadCapability.DUPLICATE_PROPERTIES)) {
            if (oldValue.isArray()) {
                ((ArrayNode)oldValue).add(newValue);
                objectNode.replace(fieldName, oldValue);
            }
            else {
                final ArrayNode arr = nodeFactory.arrayNode();
                arr.add(oldValue);
                arr.add(newValue);
                objectNode.replace(fieldName, arr);
            }
        }
    }
    
    protected final ObjectNode _deserializeObjectAtName(final JsonParser p, final DeserializationContext ctxt, final JsonNodeFactory nodeFactory, final ContainerStack stack) throws IOException {
        final ObjectNode node = nodeFactory.objectNode();
        for (String key = p.currentName(); key != null; key = p.nextFieldName()) {
            JsonToken t = p.nextToken();
            if (t == null) {
                t = JsonToken.NOT_AVAILABLE;
            }
            JsonNode value = null;
            switch (t.id()) {
                case 1: {
                    value = this._deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, nodeFactory.objectNode());
                    break;
                }
                case 3: {
                    value = this._deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, nodeFactory.arrayNode());
                    break;
                }
                default: {
                    value = this._deserializeAnyScalar(p, ctxt);
                    break;
                }
            }
            final JsonNode old = node.replace(key, value);
            if (old != null) {
                this._handleDuplicateField(p, ctxt, nodeFactory, key, node, old, value);
            }
        }
        return node;
    }
    
    protected final JsonNode updateObject(final JsonParser p, final DeserializationContext ctxt, final ObjectNode node, final ContainerStack stack) throws IOException {
        String key;
        if (p.isExpectedStartObjectToken()) {
            key = p.nextFieldName();
        }
        else {
            if (!p.hasToken(JsonToken.FIELD_NAME)) {
                return this.deserialize(p, ctxt);
            }
            key = p.currentName();
        }
        final JsonNodeFactory nodeFactory = ctxt.getNodeFactory();
        while (key != null) {
            JsonToken t = p.nextToken();
            final JsonNode old = node.get(key);
            Label_0373: {
                if (old != null) {
                    if (old instanceof ObjectNode) {
                        if (t == JsonToken.START_OBJECT && this._mergeObjects) {
                            final JsonNode newValue = this.updateObject(p, ctxt, (ObjectNode)old, stack);
                            if (newValue != old) {
                                node.set(key, newValue);
                            }
                            break Label_0373;
                        }
                    }
                    else if (old instanceof ArrayNode && t == JsonToken.START_ARRAY && this._mergeArrays) {
                        this._deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, (ContainerNode<?>)old);
                        break Label_0373;
                    }
                }
                if (t == null) {
                    t = JsonToken.NOT_AVAILABLE;
                }
                JsonNode value = null;
                switch (t.id()) {
                    case 1: {
                        value = this._deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, nodeFactory.objectNode());
                        break;
                    }
                    case 3: {
                        value = this._deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, nodeFactory.arrayNode());
                        break;
                    }
                    case 6: {
                        value = nodeFactory.textNode(p.getText());
                        break;
                    }
                    case 7: {
                        value = this._fromInt(p, ctxt, nodeFactory);
                        break;
                    }
                    case 9: {
                        value = nodeFactory.booleanNode(true);
                        break;
                    }
                    case 10: {
                        value = nodeFactory.booleanNode(false);
                        break;
                    }
                    case 11: {
                        if (!ctxt.isEnabled(JsonNodeFeature.READ_NULL_PROPERTIES)) {
                            break Label_0373;
                        }
                        value = nodeFactory.nullNode();
                        break;
                    }
                    default: {
                        value = this._deserializeRareScalar(p, ctxt);
                        break;
                    }
                }
                node.set(key, value);
            }
            key = p.nextFieldName();
        }
        return node;
    }
    
    protected final ContainerNode<?> _deserializeContainerNoRecursion(final JsonParser p, final DeserializationContext ctxt, final JsonNodeFactory nodeFactory, final ContainerStack stack, final ContainerNode<?> root) throws IOException {
        ContainerNode<?> curr = root;
        final int intCoercionFeats = ctxt.getDeserializationFeatures() & BaseNodeDeserializer.F_MASK_INT_COERCIONS;
    Label_0608:
        do {
            Label_0601: {
                if (curr instanceof ObjectNode) {
                    ObjectNode currObject = (ObjectNode)curr;
                    for (String propName = p.nextFieldName(); propName != null; propName = p.nextFieldName()) {
                        JsonToken t = p.nextToken();
                        if (t == null) {
                            t = JsonToken.NOT_AVAILABLE;
                        }
                        JsonNode value = null;
                        switch (t.id()) {
                            case 1: {
                                final ObjectNode newOb = nodeFactory.objectNode();
                                final JsonNode old = currObject.replace(propName, newOb);
                                if (old != null) {
                                    this._handleDuplicateField(p, ctxt, nodeFactory, propName, currObject, old, newOb);
                                }
                                stack.push(curr);
                                currObject = (ObjectNode)(curr = newOb);
                                continue;
                            }
                            case 3: {
                                final ArrayNode newOb2 = nodeFactory.arrayNode();
                                final JsonNode old = currObject.replace(propName, newOb2);
                                if (old != null) {
                                    this._handleDuplicateField(p, ctxt, nodeFactory, propName, currObject, old, newOb2);
                                }
                                stack.push(curr);
                                curr = newOb2;
                                continue Label_0608;
                            }
                            case 6: {
                                value = nodeFactory.textNode(p.getText());
                                break;
                            }
                            case 7: {
                                value = this._fromInt(p, intCoercionFeats, nodeFactory);
                                break;
                            }
                            case 8: {
                                value = this._fromFloat(p, ctxt, nodeFactory);
                                break;
                            }
                            case 9: {
                                value = nodeFactory.booleanNode(true);
                                break;
                            }
                            case 10: {
                                value = nodeFactory.booleanNode(false);
                                break;
                            }
                            case 11: {
                                if (!ctxt.isEnabled(JsonNodeFeature.READ_NULL_PROPERTIES)) {
                                    continue;
                                }
                                value = nodeFactory.nullNode();
                                break;
                            }
                            default: {
                                value = this._deserializeRareScalar(p, ctxt);
                                break;
                            }
                        }
                        final JsonNode old2 = currObject.replace(propName, value);
                        if (old2 != null) {
                            this._handleDuplicateField(p, ctxt, nodeFactory, propName, currObject, old2, value);
                        }
                    }
                }
                else {
                    final ArrayNode currArray = (ArrayNode)curr;
                    while (true) {
                        JsonToken t2 = p.nextToken();
                        if (t2 == null) {
                            t2 = JsonToken.NOT_AVAILABLE;
                        }
                        switch (t2.id()) {
                            case 1: {
                                stack.push(curr);
                                curr = nodeFactory.objectNode();
                                currArray.add(curr);
                                continue Label_0608;
                            }
                            case 3: {
                                stack.push(curr);
                                curr = nodeFactory.arrayNode();
                                currArray.add(curr);
                                continue Label_0608;
                            }
                            case 4: {
                                break Label_0601;
                            }
                            case 6: {
                                currArray.add(nodeFactory.textNode(p.getText()));
                                continue;
                            }
                            case 7: {
                                currArray.add(this._fromInt(p, intCoercionFeats, nodeFactory));
                                continue;
                            }
                            case 8: {
                                currArray.add(this._fromFloat(p, ctxt, nodeFactory));
                                continue;
                            }
                            case 9: {
                                currArray.add(nodeFactory.booleanNode(true));
                                continue;
                            }
                            case 10: {
                                currArray.add(nodeFactory.booleanNode(false));
                                continue;
                            }
                            case 11: {
                                currArray.add(nodeFactory.nullNode());
                                continue;
                            }
                            default: {
                                currArray.add(this._deserializeRareScalar(p, ctxt));
                                continue;
                            }
                        }
                    }
                }
            }
            curr = stack.popOrNull();
        } while (curr != null);
        return root;
    }
    
    protected final JsonNode _deserializeAnyScalar(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final JsonNodeFactory nodeF = ctxt.getNodeFactory();
        switch (p.currentTokenId()) {
            case 2: {
                return nodeF.objectNode();
            }
            case 6: {
                return nodeF.textNode(p.getText());
            }
            case 7: {
                return this._fromInt(p, ctxt, nodeF);
            }
            case 8: {
                return this._fromFloat(p, ctxt, nodeF);
            }
            case 9: {
                return nodeF.booleanNode(true);
            }
            case 10: {
                return nodeF.booleanNode(false);
            }
            case 11: {
                return nodeF.nullNode();
            }
            case 12: {
                return this._fromEmbedded(p, ctxt);
            }
            default: {
                return (JsonNode)ctxt.handleUnexpectedToken(this.handledType(), p);
            }
        }
    }
    
    protected final JsonNode _deserializeRareScalar(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        switch (p.currentTokenId()) {
            case 2: {
                return ctxt.getNodeFactory().objectNode();
            }
            case 8: {
                return this._fromFloat(p, ctxt, ctxt.getNodeFactory());
            }
            case 12: {
                return this._fromEmbedded(p, ctxt);
            }
            default: {
                return (JsonNode)ctxt.handleUnexpectedToken(this.handledType(), p);
            }
        }
    }
    
    protected final JsonNode _fromInt(final JsonParser p, final int coercionFeatures, final JsonNodeFactory nodeFactory) throws IOException {
        if (coercionFeatures != 0) {
            if (DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.enabledIn(coercionFeatures)) {
                return nodeFactory.numberNode(p.getBigIntegerValue());
            }
            return nodeFactory.numberNode(p.getLongValue());
        }
        else {
            final JsonParser.NumberType nt = p.getNumberType();
            if (nt == JsonParser.NumberType.INT) {
                return nodeFactory.numberNode(p.getIntValue());
            }
            if (nt == JsonParser.NumberType.LONG) {
                return nodeFactory.numberNode(p.getLongValue());
            }
            return nodeFactory.numberNode(p.getBigIntegerValue());
        }
    }
    
    protected final JsonNode _fromInt(final JsonParser p, final DeserializationContext ctxt, final JsonNodeFactory nodeFactory) throws IOException {
        final int feats = ctxt.getDeserializationFeatures();
        JsonParser.NumberType nt;
        if ((feats & BaseNodeDeserializer.F_MASK_INT_COERCIONS) != 0x0) {
            if (DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.enabledIn(feats)) {
                nt = JsonParser.NumberType.BIG_INTEGER;
            }
            else if (DeserializationFeature.USE_LONG_FOR_INTS.enabledIn(feats)) {
                nt = JsonParser.NumberType.LONG;
            }
            else {
                nt = p.getNumberType();
            }
        }
        else {
            nt = p.getNumberType();
        }
        if (nt == JsonParser.NumberType.INT) {
            return nodeFactory.numberNode(p.getIntValue());
        }
        if (nt == JsonParser.NumberType.LONG) {
            return nodeFactory.numberNode(p.getLongValue());
        }
        return nodeFactory.numberNode(p.getBigIntegerValue());
    }
    
    protected final JsonNode _fromFloat(final JsonParser p, final DeserializationContext ctxt, final JsonNodeFactory nodeFactory) throws IOException {
        final JsonParser.NumberTypeFP nt = p.getNumberTypeFP();
        if (nt == JsonParser.NumberTypeFP.BIG_DECIMAL) {
            return this._fromBigDecimal(ctxt, nodeFactory, p.getDecimalValue());
        }
        if (ctxt.isEnabled(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)) {
            if (!p.isNaN()) {
                return this._fromBigDecimal(ctxt, nodeFactory, p.getDecimalValue());
            }
            if (ctxt.isEnabled(JsonNodeFeature.FAIL_ON_NAN_TO_BIG_DECIMAL_COERCION)) {
                return (JsonNode)ctxt.handleWeirdNumberValue(this.handledType(), p.getDoubleValue(), "Cannot convert NaN into BigDecimal", new Object[0]);
            }
            return nodeFactory.numberNode(p.getDoubleValue());
        }
        else {
            if (nt == JsonParser.NumberTypeFP.FLOAT32) {
                return nodeFactory.numberNode(p.getFloatValue());
            }
            return nodeFactory.numberNode(p.getDoubleValue());
        }
    }
    
    protected final JsonNode _fromBigDecimal(final DeserializationContext ctxt, final JsonNodeFactory nodeFactory, BigDecimal bigDec) {
        final DatatypeFeatures dtf = ctxt.getDatatypeFeatures();
        boolean normalize;
        if (dtf.isExplicitlySet(JsonNodeFeature.STRIP_TRAILING_BIGDECIMAL_ZEROES)) {
            normalize = dtf.isEnabled(JsonNodeFeature.STRIP_TRAILING_BIGDECIMAL_ZEROES);
        }
        else {
            normalize = nodeFactory.willStripTrailingBigDecimalZeroes();
        }
        if (normalize) {
            try {
                bigDec = bigDec.stripTrailingZeros();
            }
            catch (final ArithmeticException ex) {}
        }
        return nodeFactory.numberNode(bigDec);
    }
    
    protected final JsonNode _fromEmbedded(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final JsonNodeFactory nodeF = ctxt.getNodeFactory();
        final Object ob = p.getEmbeddedObject();
        if (ob == null) {
            return nodeF.nullNode();
        }
        final Class<?> type = ob.getClass();
        if (type == byte[].class) {
            return nodeF.binaryNode((byte[])ob);
        }
        if (ob instanceof RawValue) {
            return nodeF.rawValueNode((RawValue)ob);
        }
        if (ob instanceof JsonNode) {
            return (JsonNode)ob;
        }
        return nodeF.pojoNode(ob);
    }
    
    static final class ContainerStack
    {
        private ContainerNode[] _stack;
        private int _top;
        private int _end;
        
        public ContainerStack() {
        }
        
        public int size() {
            return this._top;
        }
        
        public void push(final ContainerNode node) {
            if (this._top < this._end) {
                this._stack[this._top++] = node;
                return;
            }
            if (this._stack == null) {
                this._end = 10;
                this._stack = new ContainerNode[this._end];
            }
            else {
                this._end += Math.min(4000, Math.max(20, this._end >> 1));
                this._stack = Arrays.copyOf(this._stack, this._end);
            }
            this._stack[this._top++] = node;
        }
        
        public ContainerNode popOrNull() {
            if (this._top == 0) {
                return null;
            }
            final ContainerNode[] stack = this._stack;
            final int top = this._top - 1;
            this._top = top;
            return stack[top];
        }
    }
}
