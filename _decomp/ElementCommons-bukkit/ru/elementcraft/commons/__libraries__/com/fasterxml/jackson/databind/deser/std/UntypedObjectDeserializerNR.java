// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import java.util.Objects;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamReadCapability;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.LogicalType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JacksonStdImpl;

@JacksonStdImpl
final class UntypedObjectDeserializerNR extends StdDeserializer<Object>
{
    private static final long serialVersionUID = 1L;
    protected static final Object[] NO_OBJECTS;
    public static final UntypedObjectDeserializerNR std;
    protected final boolean _nonMerging;
    
    public UntypedObjectDeserializerNR() {
        this(false);
    }
    
    protected UntypedObjectDeserializerNR(final boolean nonMerging) {
        super(Object.class);
        this._nonMerging = nonMerging;
    }
    
    public static UntypedObjectDeserializerNR instance(final boolean nonMerging) {
        if (nonMerging) {
            return new UntypedObjectDeserializerNR(true);
        }
        return UntypedObjectDeserializerNR.std;
    }
    
    @Override
    public LogicalType logicalType() {
        return LogicalType.Untyped;
    }
    
    @Override
    public Boolean supportsUpdate(final DeserializationConfig config) {
        return this._nonMerging ? Boolean.FALSE : null;
    }
    
    @Override
    public Object deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        switch (p.currentTokenId()) {
            case 1: {
                return this._deserializeNR(p, ctxt, Scope.rootObjectScope(ctxt.isEnabled(StreamReadCapability.DUPLICATE_PROPERTIES)));
            }
            case 2: {
                return Scope.emptyMap();
            }
            case 5: {
                return this._deserializeObjectAtName(p, ctxt);
            }
            case 3: {
                return this._deserializeNR(p, ctxt, Scope.rootArrayScope());
            }
            case 6: {
                return p.getText();
            }
            case 7: {
                if (ctxt.hasSomeOfFeatures(UntypedObjectDeserializerNR.F_MASK_INT_COERCIONS)) {
                    return this._coerceIntegral(p, ctxt);
                }
                return p.getNumberValue();
            }
            case 8: {
                return this._deserializeFP(p, ctxt);
            }
            case 9: {
                return Boolean.TRUE;
            }
            case 10: {
                return Boolean.FALSE;
            }
            case 11: {
                return null;
            }
            case 12: {
                return p.getEmbeddedObject();
            }
            default: {
                return ctxt.handleUnexpectedToken(this.getValueType(ctxt), p);
            }
        }
    }
    
    @Override
    public Object deserializeWithType(final JsonParser p, final DeserializationContext ctxt, final TypeDeserializer typeDeserializer) throws IOException {
        switch (p.currentTokenId()) {
            case 1:
            case 3:
            case 5: {
                return typeDeserializer.deserializeTypedFromAny(p, ctxt);
            }
            default: {
                return this._deserializeAnyScalar(p, ctxt, p.currentTokenId());
            }
        }
    }
    
    @Override
    public Object deserialize(final JsonParser p, final DeserializationContext ctxt, final Object intoValue) throws IOException {
        if (this._nonMerging) {
            return this.deserialize(p, ctxt);
        }
        switch (p.currentTokenId()) {
            case 2:
            case 4: {
                return intoValue;
            }
            case 1: {
                final JsonToken t = p.nextToken();
                if (t == JsonToken.END_OBJECT) {
                    return intoValue;
                }
            }
            case 5: {
                if (intoValue instanceof Map) {
                    final Map<Object, Object> m = (Map<Object, Object>)intoValue;
                    String key = p.currentName();
                    do {
                        p.nextToken();
                        final Object old = m.get(key);
                        Object newV;
                        if (old != null) {
                            newV = this.deserialize(p, ctxt, old);
                        }
                        else {
                            newV = this.deserialize(p, ctxt);
                        }
                        if (newV != old) {
                            m.put(key, newV);
                        }
                    } while ((key = p.nextFieldName()) != null);
                    return intoValue;
                }
                break;
            }
            case 3: {
                final JsonToken t = p.nextToken();
                if (t == JsonToken.END_ARRAY) {
                    return intoValue;
                }
                if (intoValue instanceof Collection) {
                    final Collection<Object> c = (Collection<Object>)intoValue;
                    do {
                        c.add(this.deserialize(p, ctxt));
                    } while (p.nextToken() != JsonToken.END_ARRAY);
                    return intoValue;
                }
                break;
            }
        }
        return this.deserialize(p, ctxt);
    }
    
    private Object _deserializeObjectAtName(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final Scope rootObject = Scope.rootObjectScope(ctxt.isEnabled(StreamReadCapability.DUPLICATE_PROPERTIES));
        for (String key = p.currentName(); key != null; key = p.nextFieldName()) {
            JsonToken t = p.nextToken();
            if (t == null) {
                t = JsonToken.NOT_AVAILABLE;
            }
            Object value = null;
            switch (t.id()) {
                case 1: {
                    value = this._deserializeNR(p, ctxt, rootObject.childObject());
                    break;
                }
                case 2: {
                    return rootObject.finishRootObject();
                }
                case 3: {
                    value = this._deserializeNR(p, ctxt, rootObject.childArray());
                    break;
                }
                default: {
                    value = this._deserializeAnyScalar(p, ctxt, t.id());
                    break;
                }
            }
            rootObject.putValue(key, value);
        }
        return rootObject.finishRootObject();
    }
    
    private Object _deserializeNR(final JsonParser p, final DeserializationContext ctxt, final Scope rootScope) throws IOException {
        final boolean intCoercions = ctxt.hasSomeOfFeatures(UntypedObjectDeserializerNR.F_MASK_INT_COERCIONS);
        final boolean useJavaArray = ctxt.isEnabled(DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY);
        Scope currScope = rootScope;
    Label_0021:
        while (true) {
            while (true) {
                if (currScope.isObject()) {
                    for (String propName = p.nextFieldName(); propName != null; propName = p.nextFieldName()) {
                        JsonToken t = p.nextToken();
                        if (t == null) {
                            t = JsonToken.NOT_AVAILABLE;
                        }
                        Object value = null;
                        switch (t.id()) {
                            case 1: {
                                currScope = currScope.childObject(propName);
                                continue;
                            }
                            case 3: {
                                currScope = currScope.childArray(propName);
                                continue Label_0021;
                            }
                            case 6: {
                                value = p.getText();
                                break;
                            }
                            case 7: {
                                value = (intCoercions ? this._coerceIntegral(p, ctxt) : p.getNumberValue());
                                break;
                            }
                            case 8: {
                                value = this._deserializeFP(p, ctxt);
                                break;
                            }
                            case 9: {
                                value = Boolean.TRUE;
                                break;
                            }
                            case 10: {
                                value = Boolean.FALSE;
                                break;
                            }
                            case 11: {
                                value = null;
                                break;
                            }
                            case 12: {
                                value = p.getEmbeddedObject();
                                break;
                            }
                            default: {
                                return ctxt.handleUnexpectedToken(this.getValueType(ctxt), p);
                            }
                        }
                        currScope.putValue(propName, value);
                    }
                    if (currScope == rootScope) {
                        return currScope.finishRootObject();
                    }
                    currScope = currScope.finishBranchObject();
                }
                else {
                    while (true) {
                        JsonToken t2 = p.nextToken();
                        if (t2 == null) {
                            t2 = JsonToken.NOT_AVAILABLE;
                        }
                        Object value = null;
                        switch (t2.id()) {
                            case 1: {
                                currScope = currScope.childObject();
                                continue Label_0021;
                            }
                            case 3: {
                                currScope = currScope.childArray();
                                continue Label_0021;
                            }
                            case 4: {
                                if (currScope == rootScope) {
                                    return currScope.finishRootArray(useJavaArray);
                                }
                                currScope = currScope.finishBranchArray(useJavaArray);
                                continue Label_0021;
                            }
                            case 6: {
                                value = p.getText();
                                break;
                            }
                            case 7: {
                                value = (intCoercions ? this._coerceIntegral(p, ctxt) : p.getNumberValue());
                                break;
                            }
                            case 8: {
                                value = this._deserializeFP(p, ctxt);
                                break;
                            }
                            case 9: {
                                value = Boolean.TRUE;
                                break;
                            }
                            case 10: {
                                value = Boolean.FALSE;
                                break;
                            }
                            case 11: {
                                value = null;
                                break;
                            }
                            case 12: {
                                value = p.getEmbeddedObject();
                                break;
                            }
                            default: {
                                return ctxt.handleUnexpectedToken(this.getValueType(ctxt), p);
                            }
                        }
                        currScope.addValue(value);
                    }
                }
            }
            break;
        }
    }
    
    private Object _deserializeAnyScalar(final JsonParser p, final DeserializationContext ctxt, final int tokenType) throws IOException {
        switch (tokenType) {
            case 6: {
                return p.getText();
            }
            case 7: {
                if (ctxt.isEnabled(DeserializationFeature.USE_BIG_INTEGER_FOR_INTS)) {
                    return p.getBigIntegerValue();
                }
                return p.getNumberValue();
            }
            case 8: {
                return this._deserializeFP(p, ctxt);
            }
            case 9: {
                return Boolean.TRUE;
            }
            case 10: {
                return Boolean.FALSE;
            }
            case 12: {
                return p.getEmbeddedObject();
            }
            case 11: {
                return null;
            }
            default: {
                return ctxt.handleUnexpectedToken(this.getValueType(ctxt), p);
            }
        }
    }
    
    protected Object _deserializeFP(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final JsonParser.NumberTypeFP nt = p.getNumberTypeFP();
        if (nt == JsonParser.NumberTypeFP.BIG_DECIMAL) {
            return p.getDecimalValue();
        }
        if (!p.isNaN() && ctxt.isEnabled(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)) {
            return p.getDecimalValue();
        }
        if (nt == JsonParser.NumberTypeFP.FLOAT32) {
            return p.getFloatValue();
        }
        return p.getDoubleValue();
    }
    
    protected Object _mapObjectWithDups(final JsonParser p, final DeserializationContext ctxt, final Map<String, Object> result, final String initialKey, Object oldValue, Object newValue, String nextKey) throws IOException {
        final boolean squashDups = ctxt.isEnabled(StreamReadCapability.DUPLICATE_PROPERTIES);
        if (squashDups) {
            this._squashDups(result, initialKey, oldValue, newValue);
        }
        while (nextKey != null) {
            p.nextToken();
            newValue = this.deserialize(p, ctxt);
            oldValue = result.put(nextKey, newValue);
            if (oldValue != null && squashDups) {
                this._squashDups(result, nextKey, oldValue, newValue);
            }
            nextKey = p.nextFieldName();
        }
        return result;
    }
    
    private void _squashDups(final Map<String, Object> result, final String key, final Object oldValue, final Object newValue) {
        if (oldValue instanceof List) {
            ((List)oldValue).add(newValue);
            result.put(key, oldValue);
        }
        else {
            final ArrayList<Object> l = new ArrayList<Object>();
            l.add(oldValue);
            l.add(newValue);
            result.put(key, l);
        }
    }
    
    static {
        NO_OBJECTS = new Object[0];
        std = new UntypedObjectDeserializerNR();
    }
    
    private static final class Scope
    {
        private final Scope _parent;
        private Scope _child;
        private boolean _isObject;
        private boolean _squashDups;
        private String _deferredKey;
        private Map<String, Object> _map;
        private List<Object> _list;
        
        private Scope(final Scope p) {
            this._parent = p;
            this._isObject = false;
            this._squashDups = false;
        }
        
        private Scope(final Scope p, final boolean isObject, final boolean squashDups) {
            this._parent = p;
            this._isObject = isObject;
            this._squashDups = squashDups;
        }
        
        public static Scope rootObjectScope(final boolean squashDups) {
            return new Scope(null, true, squashDups);
        }
        
        public static Scope rootArrayScope() {
            return new Scope(null);
        }
        
        private Scope resetAsArray() {
            this._isObject = false;
            return this;
        }
        
        private Scope resetAsObject(final boolean squashDups) {
            this._isObject = true;
            this._squashDups = squashDups;
            return this;
        }
        
        public Scope childObject() {
            if (this._child == null) {
                return new Scope(this, true, this._squashDups);
            }
            return this._child.resetAsObject(this._squashDups);
        }
        
        public Scope childObject(final String deferredKey) {
            this._deferredKey = deferredKey;
            if (this._child == null) {
                return new Scope(this, true, this._squashDups);
            }
            return this._child.resetAsObject(this._squashDups);
        }
        
        public Scope childArray() {
            if (this._child == null) {
                return new Scope(this);
            }
            return this._child.resetAsArray();
        }
        
        public Scope childArray(final String deferredKey) {
            this._deferredKey = deferredKey;
            if (this._child == null) {
                return new Scope(this);
            }
            return this._child.resetAsArray();
        }
        
        public boolean isObject() {
            return this._isObject;
        }
        
        public void putValue(final String key, final Object value) {
            if (this._squashDups) {
                this._putValueHandleDups(key, value);
                return;
            }
            if (this._map == null) {
                this._map = new LinkedHashMap<String, Object>();
            }
            this._map.put(key, value);
        }
        
        public Scope putDeferredValue(final Object value) {
            final String key = Objects.requireNonNull(this._deferredKey);
            this._deferredKey = null;
            if (this._squashDups) {
                this._putValueHandleDups(key, value);
                return this;
            }
            if (this._map == null) {
                this._map = new LinkedHashMap<String, Object>();
            }
            this._map.put(key, value);
            return this;
        }
        
        public void addValue(final Object value) {
            if (this._list == null) {
                this._list = new ArrayList<Object>();
            }
            this._list.add(value);
        }
        
        public Object finishRootObject() {
            if (this._map == null) {
                return emptyMap();
            }
            return this._map;
        }
        
        public Scope finishBranchObject() {
            Object value;
            if (this._map == null) {
                value = new LinkedHashMap();
            }
            else {
                value = this._map;
                this._map = null;
            }
            if (this._parent.isObject()) {
                return this._parent.putDeferredValue(value);
            }
            this._parent.addValue(value);
            return this._parent;
        }
        
        public Object finishRootArray(final boolean asJavaArray) {
            if (this._list == null) {
                if (asJavaArray) {
                    return UntypedObjectDeserializerNR.NO_OBJECTS;
                }
                return emptyList();
            }
            else {
                if (asJavaArray) {
                    return this._list.toArray(UntypedObjectDeserializerNR.NO_OBJECTS);
                }
                return this._list;
            }
        }
        
        public Scope finishBranchArray(final boolean asJavaArray) {
            Object value;
            if (this._list == null) {
                if (asJavaArray) {
                    value = UntypedObjectDeserializerNR.NO_OBJECTS;
                }
                else {
                    value = emptyList();
                }
            }
            else {
                if (asJavaArray) {
                    value = this._list.toArray(UntypedObjectDeserializerNR.NO_OBJECTS);
                }
                else {
                    value = this._list;
                }
                this._list = null;
            }
            if (this._parent.isObject()) {
                return this._parent.putDeferredValue(value);
            }
            this._parent.addValue(value);
            return this._parent;
        }
        
        private void _putValueHandleDups(final String key, final Object newValue) {
            if (this._map == null) {
                (this._map = new LinkedHashMap<String, Object>()).put(key, newValue);
                return;
            }
            final Object old = this._map.put(key, newValue);
            if (old != null) {
                if (old instanceof List) {
                    ((List)old).add(newValue);
                    this._map.put(key, old);
                }
                else {
                    final ArrayList<Object> l = new ArrayList<Object>();
                    l.add(old);
                    l.add(newValue);
                    this._map.put(key, l);
                }
            }
        }
        
        public static Map<String, Object> emptyMap() {
            return new LinkedHashMap<String, Object>(2);
        }
        
        public static List<Object> emptyList() {
            return new ArrayList<Object>(2);
        }
    }
}
