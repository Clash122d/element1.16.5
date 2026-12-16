// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ResolvableDeserializer;

public abstract class StdNodeBasedDeserializer<T> extends StdDeserializer<T> implements ResolvableDeserializer
{
    private static final long serialVersionUID = 1L;
    protected JsonDeserializer<Object> _treeDeserializer;
    
    protected StdNodeBasedDeserializer(final JavaType targetType) {
        super(targetType);
    }
    
    protected StdNodeBasedDeserializer(final Class<T> targetType) {
        super(targetType);
    }
    
    protected StdNodeBasedDeserializer(final StdNodeBasedDeserializer<?> src) {
        super(src);
        this._treeDeserializer = src._treeDeserializer;
    }
    
    @Override
    public void resolve(final DeserializationContext ctxt) throws JsonMappingException {
        this._treeDeserializer = ctxt.findRootValueDeserializer(ctxt.constructType(JsonNode.class));
    }
    
    public abstract T convert(final JsonNode p0, final DeserializationContext p1) throws IOException;
    
    public T convert(final JsonNode root, final DeserializationContext ctxt, final T newValue) throws IOException {
        ctxt.handleBadMerge(this);
        return this.convert(root, ctxt);
    }
    
    @Override
    public T deserialize(final JsonParser jp, final DeserializationContext ctxt) throws IOException {
        final JsonNode n = this._treeDeserializer.deserialize(jp, ctxt);
        return this.convert(n, ctxt);
    }
    
    @Override
    public T deserialize(final JsonParser jp, final DeserializationContext ctxt, final T newValue) throws IOException {
        final JsonNode n = this._treeDeserializer.deserialize(jp, ctxt);
        return this.convert(n, ctxt, newValue);
    }
    
    @Override
    public Object deserializeWithType(final JsonParser jp, final DeserializationContext ctxt, final TypeDeserializer td) throws IOException {
        final JsonNode n = (JsonNode)this._treeDeserializer.deserializeWithType(jp, ctxt, td);
        return this.convert(n, ctxt);
    }
}
