// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.json;

import java.util.AbstractSet;
import java.util.ListIterator;
import java.util.ConcurrentModificationException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.math.BigDecimal;
import java.math.BigInteger;
import jakarta.json.JsonNumber;
import jakarta.json.JsonString;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayList;
import jakarta.json.JsonValue;
import jakarta.json.JsonObject;
import jakarta.json.JsonArray;
import java.util.LinkedList;
import java.util.Collection;
import java.util.List;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObjectBuilder;
import jakarta.json.JsonStructure;
import jakarta.json.JsonReader;
import jakarta.json.stream.JsonParsingException;
import java.io.UnsupportedEncodingException;
import lonelibs.com.jayway.jsonpath.JsonPathException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayInputStream;
import lonelibs.com.jayway.jsonpath.InvalidJsonException;
import java.io.Reader;
import java.io.StringReader;
import jakarta.json.JsonBuilderFactory;
import jakarta.json.spi.JsonProvider;

public class JakartaJsonProvider extends AbstractJsonProvider
{
    private static final jakarta.json.spi.JsonProvider defaultJsonProvider;
    private static final JsonBuilderFactory jsonBuilderFactory;
    private final boolean mutableJson;
    
    public JakartaJsonProvider() {
        this.mutableJson = false;
    }
    
    public JakartaJsonProvider(final boolean mutableJson) {
        this.mutableJson = mutableJson;
    }
    
    @Override
    public Object parse(final String json) throws InvalidJsonException {
        return this.parse(new StringReader(json));
    }
    
    @Override
    public Object parse(final byte[] json) throws InvalidJsonException {
        return this.parse(new InputStreamReader(new ByteArrayInputStream(json), StandardCharsets.UTF_8));
    }
    
    @Override
    public Object parse(final InputStream jsonStream, final String charset) throws InvalidJsonException {
        try {
            return this.parse(new InputStreamReader(jsonStream, charset));
        }
        catch (final UnsupportedEncodingException e) {
            throw new JsonPathException(e);
        }
    }
    
    private Object parse(final Reader jsonInput) {
        try (final JsonReader jsonReader = JakartaJsonProvider.defaultJsonProvider.createReader(jsonInput)) {
            final JsonStructure jsonStruct = jsonReader.read();
            return this.mutableJson ? this.proxyAll(jsonStruct) : jsonStruct;
        }
        catch (final JsonParsingException e) {
            throw new InvalidJsonException((Throwable)e);
        }
    }
    
    @Override
    public String toJson(Object obj) {
        if (obj instanceof JsonObjectBuilder) {
            obj = ((JsonObjectBuilder)obj).build();
        }
        else if (obj instanceof JsonArrayBuilder) {
            obj = ((JsonArrayBuilder)obj).build();
        }
        else if (obj instanceof List) {
            obj = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder((Collection)obj).build();
        }
        return obj.toString();
    }
    
    @Override
    public Object createArray() {
        if (this.mutableJson) {
            return new JsonArrayProxy(JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder().build());
        }
        return new LinkedList();
    }
    
    @Override
    public Object createMap() {
        if (this.mutableJson) {
            return new JsonObjectProxy(JakartaJsonProvider.jsonBuilderFactory.createObjectBuilder().build());
        }
        return JakartaJsonProvider.jsonBuilderFactory.createObjectBuilder();
    }
    
    @Override
    public boolean isArray(final Object obj) {
        return obj instanceof JsonArray || obj instanceof JsonArrayBuilder || obj instanceof List;
    }
    
    @Override
    public Object getArrayIndex(Object obj, final int idx) {
        if (obj instanceof JsonArrayBuilder) {
            obj = ((JsonArrayBuilder)obj).build();
        }
        if (obj instanceof JsonArray) {
            return ((JsonArray)obj).get(idx);
        }
        if (obj instanceof List) {
            return super.getArrayIndex(obj, idx);
        }
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setArrayIndex(Object array, final int index, final Object newValue) {
        if (array instanceof JsonArrayBuilder) {
            if (index == ((JsonArrayBuilder)array).build().size()) {
                array = ((JsonArrayBuilder)array).add(this.wrap(newValue));
            }
            else {
                array = ((JsonArrayBuilder)array).set(index, this.wrap(newValue));
            }
        }
        else if (array instanceof JsonArray) {
            if (!this.mutableJson || !(array instanceof JsonArrayProxy)) {
                throw new UnsupportedOperationException("JsonArray is immutable in JSON-P");
            }
            ((JsonArrayProxy)array).set(index, this.wrap(newValue));
        }
        else {
            super.setArrayIndex(array, index, this.wrap(newValue));
        }
    }
    
    @Override
    public Object getMapValue(Object obj, final String key) {
        if (obj instanceof JsonObjectBuilder) {
            obj = ((JsonObjectBuilder)obj).build();
        }
        if (!(obj instanceof JsonObject)) {
            throw new UnsupportedOperationException();
        }
        final JsonValue o = (JsonValue)((JsonObject)obj).get((Object)key);
        if (o == null) {
            return JakartaJsonProvider.UNDEFINED;
        }
        return this.unwrap(o);
    }
    
    @Override
    public void setProperty(final Object obj, final Object key, final Object value) {
        if (obj instanceof JsonObjectBuilder) {
            ((JsonObjectBuilder)obj).add(key.toString(), this.wrap(value));
        }
        else if (this.mutableJson && obj instanceof JsonObjectProxy) {
            ((JsonObjectProxy)obj).put(key.toString(), this.wrap(value));
        }
        else {
            if (obj instanceof JsonObject) {
                throw new UnsupportedOperationException("JsonObject is immutable in JSON-P");
            }
            if (obj instanceof JsonArrayBuilder) {
                if (key == null) {
                    ((JsonArrayBuilder)obj).add(this.wrap(value));
                }
                else {
                    ((JsonArrayBuilder)obj).set((int)this.toArrayIndex(key), this.wrap(value));
                }
            }
            else if (this.mutableJson && obj instanceof JsonArrayProxy) {
                if (key == null) {
                    ((JsonArrayProxy)obj).add(this.wrap(value));
                }
                else {
                    ((JsonArrayProxy)obj).set(this.toArrayIndex(key), this.wrap(value));
                }
            }
            else {
                if (obj instanceof JsonArray) {
                    throw new UnsupportedOperationException("JsonArray is immutable in JSON-P");
                }
                if (!(obj instanceof List)) {
                    throw new UnsupportedOperationException();
                }
                final List<JsonValue> array = (List<JsonValue>)obj;
                if (key == null) {
                    array.add(this.wrap(value));
                }
                else {
                    array.add(this.toArrayIndex(key), this.wrap(value));
                }
            }
        }
    }
    
    @Override
    public void removeProperty(final Object obj, final Object key) {
        if (obj instanceof JsonObjectBuilder) {
            ((JsonObjectBuilder)obj).remove(key.toString());
        }
        else if (obj instanceof JsonObject) {
            if (!this.mutableJson || !(obj instanceof JsonObjectProxy)) {
                throw new UnsupportedOperationException("JsonObject is immutable in JSON-P");
            }
            ((JsonObjectProxy)obj).remove(key);
        }
        else {
            if (!this.isArray(obj)) {
                throw new UnsupportedOperationException();
            }
            final int index = this.toArrayIndex(key);
            if (obj instanceof JsonArrayBuilder) {
                ((JsonArrayBuilder)obj).remove(index);
            }
            else if (obj instanceof List) {
                ((List)obj).remove(index);
            }
        }
    }
    
    @Override
    public boolean isMap(final Object obj) {
        return obj instanceof JsonObject || obj instanceof JsonObjectBuilder;
    }
    
    @Override
    public Collection<String> getPropertyKeys(final Object obj) {
        Set<String> keys;
        if (obj instanceof JsonObjectBuilder) {
            keys = ((JsonObjectBuilder)obj).build().keySet();
        }
        else {
            if (!(obj instanceof JsonObject)) {
                throw new UnsupportedOperationException("Json object is expected");
            }
            keys = ((JsonObject)obj).keySet();
        }
        return new ArrayList<String>(keys);
    }
    
    @Override
    public int length(Object obj) {
        if (this.isArray(obj)) {
            if (obj instanceof JsonArrayBuilder) {
                return ((JsonArrayBuilder)obj).build().size();
            }
            return ((List)obj).size();
        }
        else {
            if (this.isMap(obj)) {
                if (obj instanceof JsonObjectBuilder) {
                    obj = ((JsonObjectBuilder)obj).build();
                }
                return ((JsonObject)obj).size();
            }
            if (obj instanceof CharSequence) {
                return ((CharSequence)obj).length();
            }
            final String className = (obj != null) ? obj.getClass().getName() : null;
            throw new JsonPathException("length operation can not applied to " + className);
        }
    }
    
    @Override
    public Iterable<?> toIterable(Object obj) {
        List<Object> values;
        if (this.isArray(obj)) {
            if (obj instanceof JsonArrayBuilder) {
                obj = ((JsonArrayBuilder)obj).build();
            }
            values = new ArrayList<Object>(((List)obj).size());
            for (final Object val : (List)obj) {
                values.add(this.unwrap(val));
            }
        }
        else {
            if (!this.isMap(obj)) {
                throw new UnsupportedOperationException("an array or object instance is expected");
            }
            if (obj instanceof JsonObjectBuilder) {
                obj = ((JsonObjectBuilder)obj).build();
            }
            values = new ArrayList<Object>(((JsonObject)obj).size());
            for (final JsonValue val2 : ((JsonObject)obj).values()) {
                values.add(this.unwrap(val2));
            }
        }
        return values;
    }
    
    @Override
    public Object unwrap(final Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof JsonValue)) {
            return obj;
        }
        switch (((JsonValue)obj).getValueType()) {
            case ARRAY: {
                if (this.mutableJson && obj instanceof JsonArrayProxy) {
                    return obj;
                }
                return ((JsonArray)obj).getValuesAs(v -> this.unwrap(v));
            }
            case STRING: {
                return ((JsonString)obj).getString();
            }
            case NUMBER: {
                if (((JsonNumber)obj).isIntegral()) {
                    try {
                        return ((JsonNumber)obj).intValueExact();
                    }
                    catch (final ArithmeticException e) {
                        return ((JsonNumber)obj).longValueExact();
                    }
                }
                return ((JsonNumber)obj).doubleValue();
            }
            case TRUE: {
                return Boolean.TRUE;
            }
            case FALSE: {
                return Boolean.FALSE;
            }
            case NULL: {
                return null;
            }
            default: {
                return obj;
            }
        }
    }
    
    private Integer toArrayIndex(final Object index) {
        try {
            if (index instanceof Integer) {
                return (Integer)index;
            }
            if (index instanceof Long) {
                return ((Long)index).intValue();
            }
            if (index != null) {
                return Integer.valueOf(index.toString());
            }
            throw new IllegalArgumentException("Invalid array index");
        }
        catch (final NumberFormatException e) {
            throw new JsonPathException(e);
        }
    }
    
    private JsonValue wrap(final Object obj) {
        if (obj == null) {
            return JsonValue.NULL;
        }
        if (obj instanceof JsonArray) {
            if (!this.mutableJson || obj instanceof JsonArrayProxy) {
                return (JsonValue)obj;
            }
            return (JsonValue)this.proxyAll((JsonStructure)obj);
        }
        else if (obj instanceof JsonObject) {
            if (!this.mutableJson || obj instanceof JsonObjectProxy) {
                return (JsonValue)obj;
            }
            return (JsonValue)this.proxyAll((JsonStructure)obj);
        }
        else {
            if (obj instanceof JsonValue) {
                return (JsonValue)obj;
            }
            if (Boolean.TRUE.equals(obj)) {
                return JsonValue.TRUE;
            }
            if (Boolean.FALSE.equals(obj)) {
                return JsonValue.FALSE;
            }
            if (obj instanceof CharSequence) {
                return (JsonValue)JakartaJsonProvider.defaultJsonProvider.createValue(obj.toString());
            }
            if (obj instanceof Number) {
                if (obj instanceof Integer) {
                    final int v = ((Number)obj).intValue();
                    return (JsonValue)JakartaJsonProvider.defaultJsonProvider.createValue(v);
                }
                if (obj instanceof Long) {
                    final long v2 = ((Number)obj).longValue();
                    return (JsonValue)JakartaJsonProvider.defaultJsonProvider.createValue(v2);
                }
                if (obj instanceof Float || obj instanceof Double) {
                    final double v3 = ((Number)obj).doubleValue();
                    return (JsonValue)JakartaJsonProvider.defaultJsonProvider.createValue(v3);
                }
                if (obj instanceof BigInteger) {
                    return (JsonValue)JakartaJsonProvider.defaultJsonProvider.createValue((BigInteger)obj);
                }
                if (obj instanceof BigDecimal) {
                    return (JsonValue)JakartaJsonProvider.defaultJsonProvider.createValue((BigDecimal)obj);
                }
                final BigDecimal v4 = BigDecimal.valueOf(((Number)obj).doubleValue());
                return (JsonValue)JakartaJsonProvider.defaultJsonProvider.createValue(v4);
            }
            else {
                if (obj instanceof Collection) {
                    final JsonArray result = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder((Collection)obj).build();
                    return (JsonValue)(this.mutableJson ? this.proxyAll((JsonStructure)result) : result);
                }
                if (obj instanceof Map) {
                    final Map<String, Object> map = (Map<String, Object>)obj;
                    final JsonObject result2 = JakartaJsonProvider.jsonBuilderFactory.createObjectBuilder((Map)map).build();
                    return (JsonValue)(this.mutableJson ? this.proxyAll((JsonStructure)result2) : result2);
                }
                if (obj instanceof JsonArrayBuilder) {
                    final JsonArray result = ((JsonArrayBuilder)obj).build();
                    return (JsonValue)(this.mutableJson ? this.proxyAll((JsonStructure)result) : result);
                }
                if (obj instanceof JsonObjectBuilder) {
                    final JsonObject result3 = ((JsonObjectBuilder)obj).build();
                    return (JsonValue)(this.mutableJson ? this.proxyAll((JsonStructure)result3) : result3);
                }
                final String className = obj.getClass().getSimpleName();
                throw new UnsupportedOperationException("Cannot create JSON element from " + className);
            }
        }
    }
    
    private JsonStructure proxyAll(final JsonStructure jsonStruct) {
        if (jsonStruct == null) {
            return null;
        }
        if (jsonStruct instanceof JsonArrayProxy) {
            return jsonStruct;
        }
        if (jsonStruct instanceof JsonArray) {
            final List<Object> array = new ArrayList<Object>();
            for (JsonValue v : (JsonArray)jsonStruct) {
                if (v instanceof JsonStructure) {
                    v = (JsonValue)this.proxyAll((JsonStructure)v);
                }
                array.add(v);
            }
            return (JsonStructure)new JsonArrayProxy(JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder((Collection)array).build());
        }
        if (jsonStruct instanceof JsonObjectProxy) {
            return jsonStruct;
        }
        if (jsonStruct instanceof JsonObject) {
            final Map<String, Object> map = new LinkedHashMap<String, Object>();
            for (final Map.Entry<String, JsonValue> e : ((JsonObject)jsonStruct).entrySet()) {
                JsonValue v2 = e.getValue();
                if (v2 instanceof JsonStructure) {
                    v2 = (JsonValue)this.proxyAll((JsonStructure)v2);
                }
                map.put(e.getKey(), v2);
            }
            return (JsonStructure)new JsonObjectProxy(JakartaJsonProvider.jsonBuilderFactory.createObjectBuilder((Map)map).build());
        }
        throw new IllegalArgumentException();
    }
    
    static {
        defaultJsonProvider = jakarta.json.spi.JsonProvider.provider();
        jsonBuilderFactory = JakartaJsonProvider.defaultJsonProvider.createBuilderFactory((Map)null);
    }
    
    private static class JsonArrayProxy implements JsonArray
    {
        private JsonArray arr;
        
        JsonArrayProxy(final JsonArray arr) {
            this.arr = arr;
        }
        
        public JsonObject getJsonObject(final int index) {
            return this.arr.getJsonObject(index);
        }
        
        public JsonArray getJsonArray(final int index) {
            return this.arr.getJsonArray(index);
        }
        
        public JsonNumber getJsonNumber(final int index) {
            return this.arr.getJsonNumber(index);
        }
        
        public JsonString getJsonString(final int index) {
            return this.arr.getJsonString(index);
        }
        
        public <T extends JsonValue> List<T> getValuesAs(final Class<T> clazz) {
            return this.arr.getValuesAs((Class)clazz);
        }
        
        public String getString(final int index) {
            return this.arr.getString(index);
        }
        
        public String getString(final int index, final String defaultValue) {
            return this.arr.getString(index, defaultValue);
        }
        
        public int getInt(final int index) {
            return this.arr.getInt(index);
        }
        
        public int getInt(final int index, final int defaultValue) {
            return this.arr.getInt(index, defaultValue);
        }
        
        public boolean getBoolean(final int index) {
            return this.arr.getBoolean(index);
        }
        
        public boolean getBoolean(final int index, final boolean defaultValue) {
            return this.arr.getBoolean(index, defaultValue);
        }
        
        public boolean isNull(final int index) {
            return this.arr.isNull(index);
        }
        
        public JsonValue.ValueType getValueType() {
            return this.arr.getValueType();
        }
        
        public int size() {
            return this.arr.size();
        }
        
        public boolean isEmpty() {
            return this.arr.isEmpty();
        }
        
        public boolean contains(final Object o) {
            return this.arr.contains(o);
        }
        
        public Iterator<JsonValue> iterator() {
            return new Iterator<JsonValue>() {
                final JsonArray refArr = JsonArrayProxy.this.arr;
                final Iterator<JsonValue> it = JsonArrayProxy.this.arr.iterator();
                
                @Override
                public boolean hasNext() {
                    if (this.refArr == JsonArrayProxy.this.arr) {
                        return this.it.hasNext();
                    }
                    throw new ConcurrentModificationException();
                }
                
                @Override
                public JsonValue next() {
                    if (this.refArr == JsonArrayProxy.this.arr) {
                        return this.it.next();
                    }
                    throw new ConcurrentModificationException();
                }
            };
        }
        
        public Object[] toArray() {
            return this.arr.toArray();
        }
        
        public <T> T[] toArray(final T[] a) {
            return (T[])this.arr.toArray((Object[])a);
        }
        
        public boolean add(final JsonValue e) {
            this.arr = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr).add(e).build();
            return true;
        }
        
        public boolean remove(final Object o) {
            final int i = this.arr.indexOf(o);
            if (i != -1) {
                this.arr = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr).remove(i).build();
                return true;
            }
            return false;
        }
        
        public boolean containsAll(final Collection<?> c) {
            return this.arr.containsAll((Collection)c);
        }
        
        public boolean addAll(final Collection<? extends JsonValue> c) {
            if (!c.isEmpty()) {
                final JsonArrayBuilder builder = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr);
                for (final JsonValue v : c) {
                    builder.add(v);
                }
                this.arr = builder.build();
                return true;
            }
            return false;
        }
        
        public boolean addAll(final int index, final Collection<? extends JsonValue> c) {
            if (c.isEmpty()) {
                return false;
            }
            if (index < 0 || index >= this.arr.size()) {
                throw new IndexOutOfBoundsException();
            }
            final JsonArrayBuilder builder = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr);
            for (int i = 0; i < this.arr.size(); ++i) {
                if (index == i) {
                    for (final JsonValue v : c) {
                        builder.add(v);
                    }
                }
                builder.add((JsonValue)this.arr.get(i));
            }
            this.arr = builder.build();
            return true;
        }
        
        public boolean removeAll(final Collection<?> c) {
            if (c.isEmpty()) {
                return false;
            }
            JsonArrayBuilder builder = null;
            for (int i = 0, j = 0; i < this.arr.size(); ++i, ++j) {
                if (c.contains(this.arr.get(i))) {
                    if (builder == null) {
                        builder = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr);
                    }
                    builder.remove(j--);
                }
            }
            if (builder != null) {
                this.arr = builder.build();
                return true;
            }
            return false;
        }
        
        public boolean retainAll(final Collection<?> c) {
            if (c.isEmpty()) {
                this.arr = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder().build();
                return true;
            }
            JsonArrayBuilder builder = null;
            for (int i = 0, j = 0; i < this.arr.size(); ++i, ++j) {
                if (!c.contains(this.arr.get(i))) {
                    if (builder == null) {
                        builder = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr);
                    }
                    builder.remove(j--);
                }
            }
            if (builder != null) {
                this.arr = builder.build();
                return true;
            }
            return false;
        }
        
        public void clear() {
            this.arr = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder().build();
        }
        
        public JsonValue get(final int index) {
            return (JsonValue)this.arr.get(index);
        }
        
        public JsonValue set(final int index, final JsonValue element) {
            if (index == this.arr.size()) {
                this.arr = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr).add(index, element).build();
                return null;
            }
            final JsonValue oldValue = (JsonValue)this.arr.get(index);
            this.arr = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr).set(index, element).build();
            return oldValue;
        }
        
        public void add(final int index, final JsonValue element) {
            this.arr = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr).add(index, element).build();
        }
        
        public JsonValue remove(final int index) {
            final JsonValue oldValue = (JsonValue)this.arr.get(index);
            this.arr = JakartaJsonProvider.jsonBuilderFactory.createArrayBuilder(this.arr).remove(index).build();
            return oldValue;
        }
        
        public int indexOf(final Object o) {
            return this.arr.indexOf(o);
        }
        
        public int lastIndexOf(final Object o) {
            return this.arr.lastIndexOf(o);
        }
        
        public ListIterator<JsonValue> listIterator() {
            return this.listIterator(0);
        }
        
        public ListIterator<JsonValue> listIterator(final int index) {
            return new ListIterator<JsonValue>() {
                final JsonArray refArr = JsonArrayProxy.this.arr;
                final ListIterator<JsonValue> it = JsonArrayProxy.this.arr.listIterator(index);
                
                @Override
                public boolean hasNext() {
                    if (this.refArr == JsonArrayProxy.this.arr) {
                        return this.it.hasNext();
                    }
                    throw new ConcurrentModificationException();
                }
                
                @Override
                public JsonValue next() {
                    if (this.refArr == JsonArrayProxy.this.arr) {
                        return this.it.next();
                    }
                    throw new ConcurrentModificationException();
                }
                
                @Override
                public boolean hasPrevious() {
                    if (this.refArr == JsonArrayProxy.this.arr) {
                        return this.it.hasPrevious();
                    }
                    throw new ConcurrentModificationException();
                }
                
                @Override
                public JsonValue previous() {
                    if (this.refArr == JsonArrayProxy.this.arr) {
                        return this.it.previous();
                    }
                    throw new ConcurrentModificationException();
                }
                
                @Override
                public int nextIndex() {
                    if (this.refArr == JsonArrayProxy.this.arr) {
                        return this.it.nextIndex();
                    }
                    throw new ConcurrentModificationException();
                }
                
                @Override
                public int previousIndex() {
                    if (this.refArr == JsonArrayProxy.this.arr) {
                        return this.it.previousIndex();
                    }
                    throw new ConcurrentModificationException();
                }
                
                @Override
                public void remove() {
                    this.it.remove();
                }
                
                @Override
                public void set(final JsonValue e) {
                    this.it.set(e);
                }
                
                @Override
                public void add(final JsonValue e) {
                    this.it.add(e);
                }
            };
        }
        
        public List<JsonValue> subList(final int fromIndex, final int toIndex) {
            return this.arr.subList(fromIndex, toIndex);
        }
        
        @Override
        public int hashCode() {
            return (this.arr != null) ? this.arr.hashCode() : 0;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null) {
                return this.arr == null;
            }
            if (obj instanceof JsonArrayProxy) {
                return this.arr.equals(((JsonArrayProxy)obj).arr);
            }
            return this.arr.equals(obj);
        }
        
        @Override
        public String toString() {
            return (this.arr != null) ? this.arr.toString() : null;
        }
    }
    
    private static class JsonObjectProxy implements JsonObject
    {
        private JsonObject obj;
        
        JsonObjectProxy(final JsonObject obj) {
            this.obj = obj;
        }
        
        public JsonArray getJsonArray(final String name) {
            return this.obj.getJsonArray(name);
        }
        
        public JsonObject getJsonObject(final String name) {
            return this.obj.getJsonObject(name);
        }
        
        public JsonNumber getJsonNumber(final String name) {
            return this.obj.getJsonNumber(name);
        }
        
        public JsonString getJsonString(final String name) {
            return this.obj.getJsonString(name);
        }
        
        public String getString(final String name) {
            return this.obj.getString(name);
        }
        
        public String getString(final String name, final String defaultValue) {
            return this.obj.getString(name, defaultValue);
        }
        
        public int getInt(final String name) {
            return this.obj.getInt(name);
        }
        
        public int getInt(final String name, final int defaultValue) {
            return this.obj.getInt(name, defaultValue);
        }
        
        public boolean getBoolean(final String name) {
            return this.obj.getBoolean(name);
        }
        
        public boolean getBoolean(final String name, final boolean defaultValue) {
            return this.obj.getBoolean(name, defaultValue);
        }
        
        public boolean isNull(final String name) {
            return this.obj.isNull(name);
        }
        
        public JsonValue.ValueType getValueType() {
            return this.obj.getValueType();
        }
        
        public int size() {
            return this.obj.size();
        }
        
        public boolean isEmpty() {
            return this.obj.isEmpty();
        }
        
        public boolean containsKey(final Object key) {
            return this.obj.containsKey(key);
        }
        
        public boolean containsValue(final Object value) {
            return this.obj.containsValue(value);
        }
        
        public JsonValue get(final Object key) {
            return (JsonValue)this.obj.get(key);
        }
        
        public JsonValue put(final String key, final JsonValue value) {
            final JsonValue oldValue = (JsonValue)this.obj.get((Object)key);
            this.obj = JakartaJsonProvider.jsonBuilderFactory.createObjectBuilder(this.obj).add(key, value).build();
            return oldValue;
        }
        
        public JsonValue remove(final Object key) {
            final JsonValue oldValue = (JsonValue)this.obj.get(key);
            if (oldValue != null) {
                this.obj = JakartaJsonProvider.jsonBuilderFactory.createObjectBuilder(this.obj).remove(key.toString()).build();
                return oldValue;
            }
            return null;
        }
        
        public void putAll(final Map<? extends String, ? extends JsonValue> m) {
            if (m.isEmpty()) {
                return;
            }
            final JsonObjectBuilder builder = JakartaJsonProvider.jsonBuilderFactory.createObjectBuilder(this.obj);
            for (final Map.Entry<? extends String, ? extends JsonValue> e : m.entrySet()) {
                builder.add((String)e.getKey(), (JsonValue)e.getValue());
            }
            this.obj = builder.build();
        }
        
        public void clear() {
            this.obj = JakartaJsonProvider.jsonBuilderFactory.createObjectBuilder().build();
        }
        
        public Set<String> keySet() {
            return this.obj.keySet();
        }
        
        public Collection<JsonValue> values() {
            return this.obj.values();
        }
        
        public Set<Map.Entry<String, JsonValue>> entrySet() {
            return new AbstractSet<Map.Entry<String, JsonValue>>() {
                final JsonObject refObj = JsonObjectProxy.this.obj;
                
                @Override
                public Iterator<Map.Entry<String, JsonValue>> iterator() {
                    if (this.refObj != JsonObjectProxy.this.obj) {
                        throw new ConcurrentModificationException();
                    }
                    return new Iterator<Map.Entry<String, JsonValue>>() {
                        final Iterator<Map.Entry<String, JsonValue>> it = JsonObjectProxy.this.obj.entrySet().iterator();
                        
                        @Override
                        public boolean hasNext() {
                            if (AbstractSet.this.refObj == JsonObjectProxy.this.obj) {
                                return this.it.hasNext();
                            }
                            throw new ConcurrentModificationException();
                        }
                        
                        @Override
                        public Map.Entry<String, JsonValue> next() {
                            if (AbstractSet.this.refObj == JsonObjectProxy.this.obj) {
                                return this.it.next();
                            }
                            throw new ConcurrentModificationException();
                        }
                    };
                }
                
                @Override
                public int size() {
                    if (this.refObj == JsonObjectProxy.this.obj) {
                        return JsonObjectProxy.this.obj.size();
                    }
                    throw new ConcurrentModificationException();
                }
            };
        }
        
        @Override
        public int hashCode() {
            return (this.obj != null) ? this.obj.hashCode() : 0;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null) {
                return this.obj == null;
            }
            if (obj instanceof JsonObjectProxy) {
                return this.obj.equals(((JsonObjectProxy)obj).obj);
            }
            return this.obj.equals(obj);
        }
        
        @Override
        public String toString() {
            return (this.obj != null) ? this.obj.toString() : null;
        }
    }
}
