// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.exc.StreamConstraintsException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ExceptionUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamReadConstraints;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonPointer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.ObjectCodec;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;

public abstract class BaseJsonNode extends JsonNode implements Serializable
{
    private static final long serialVersionUID = 1L;
    
    Object writeReplace() {
        return NodeSerialization.from(this);
    }
    
    protected BaseJsonNode() {
    }
    
    @Override
    public final JsonNode findPath(final String fieldName) {
        final JsonNode value = this.findValue(fieldName);
        if (value == null) {
            return MissingNode.getInstance();
        }
        return value;
    }
    
    @Override
    public abstract int hashCode();
    
    @Override
    public JsonNode required(final String fieldName) {
        return this._reportRequiredViolation("Node of type `%s` has no fields", this.getClass().getSimpleName());
    }
    
    @Override
    public JsonNode required(final int index) {
        return this._reportRequiredViolation("Node of type `%s` has no indexed values", this.getClass().getSimpleName());
    }
    
    @Override
    public JsonParser traverse() {
        return new TreeTraversingParser(this);
    }
    
    @Override
    public JsonParser traverse(final ObjectCodec codec) {
        return new TreeTraversingParser(this, codec);
    }
    
    @Override
    public abstract JsonToken asToken();
    
    @Override
    public JsonParser.NumberType numberType() {
        return null;
    }
    
    @Override
    public ObjectNode withObject(final JsonPointer ptr, final OverwriteMode overwriteMode, final boolean preferIndex) {
        if (ptr.matches()) {
            if (this instanceof ObjectNode) {
                return (ObjectNode)this;
            }
            this._reportWrongNodeType("Can only call `withObject()` with empty JSON Pointer on `ObjectNode`, not `%s`", this.getClass().getName());
        }
        final ObjectNode n = this._withObject(ptr, ptr, overwriteMode, preferIndex);
        if (n == null) {
            this._reportWrongNodeType("Cannot replace context node (of type `%s`) using `withObject()` with  JSON Pointer '%s'", this.getClass().getName(), ptr);
        }
        return n;
    }
    
    protected ObjectNode _withObject(final JsonPointer origPtr, final JsonPointer currentPtr, final OverwriteMode overwriteMode, final boolean preferIndex) {
        return null;
    }
    
    protected void _withXxxVerifyReplace(final JsonPointer origPtr, final JsonPointer currentPtr, final OverwriteMode overwriteMode, final boolean preferIndex, final JsonNode toReplace) {
        if (!this._withXxxMayReplace(toReplace, overwriteMode)) {
            this._reportWrongNodeType("Cannot replace `JsonNode` of type `%s` for property \"%s\" in JSON Pointer \"%s\" (mode `OverwriteMode.%s`)", toReplace.getClass().getName(), currentPtr.getMatchingProperty(), origPtr, overwriteMode);
        }
    }
    
    protected boolean _withXxxMayReplace(final JsonNode node, final OverwriteMode overwriteMode) {
        switch (overwriteMode) {
            case NONE: {
                return false;
            }
            case NULLS: {
                return node.isNull();
            }
            case SCALARS: {
                return !node.isContainerNode();
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public ArrayNode withArray(final JsonPointer ptr, final OverwriteMode overwriteMode, final boolean preferIndex) {
        if (ptr.matches()) {
            if (this instanceof ArrayNode) {
                return (ArrayNode)this;
            }
            this._reportWrongNodeType("Can only call `withArray()` with empty JSON Pointer on `ArrayNode`, not `%s`", this.getClass().getName());
        }
        final ArrayNode n = this._withArray(ptr, ptr, overwriteMode, preferIndex);
        if (n == null) {
            this._reportWrongNodeType("Cannot replace context node (of type `%s`) using `withArray()` with  JSON Pointer '%s'", this.getClass().getName(), ptr);
        }
        return n;
    }
    
    protected ArrayNode _withArray(final JsonPointer origPtr, final JsonPointer currentPtr, final OverwriteMode overwriteMode, final boolean preferIndex) {
        return null;
    }
    
    @Override
    public abstract void serialize(final JsonGenerator p0, final SerializerProvider p1) throws IOException;
    
    @Override
    public abstract void serializeWithType(final JsonGenerator p0, final SerializerProvider p1, final TypeSerializer p2) throws IOException;
    
    @Override
    public String toString() {
        return InternalNodeMapper.nodeToString(this);
    }
    
    @Override
    public String toPrettyString() {
        return InternalNodeMapper.nodeToPrettyString(this);
    }
    
    protected <T> T _reportWrongNodeType(final String msgTemplate, final Object... args) {
        throw new UnsupportedOperationException(String.format(msgTemplate, args));
    }
    
    protected <T> T _reportWrongNodeOperation(final String msgTemplate, final Object... args) {
        throw new UnsupportedOperationException(String.format(msgTemplate, args));
    }
    
    protected JsonPointer _jsonPointerIfValid(final String exprOrProperty) {
        if (exprOrProperty.isEmpty() || exprOrProperty.charAt(0) == '/') {
            return JsonPointer.compile(exprOrProperty);
        }
        return null;
    }
    
    protected BigInteger _bigIntFromBigDec(final BigDecimal value) {
        try {
            StreamReadConstraints.defaults().validateBigIntegerScale(value.scale());
        }
        catch (final StreamConstraintsException e) {
            ExceptionUtil.throwSneaky(e);
        }
        return value.toBigInteger();
    }
}
