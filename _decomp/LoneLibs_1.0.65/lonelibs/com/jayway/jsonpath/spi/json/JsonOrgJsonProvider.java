// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.json;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.UnsupportedEncodingException;
import lonelibs.com.jayway.jsonpath.JsonPathException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.InputStream;
import org.json.JSONException;
import lonelibs.com.jayway.jsonpath.InvalidJsonException;
import org.json.JSONTokener;

public class JsonOrgJsonProvider extends AbstractJsonProvider
{
    @Override
    public Object parse(final String json) throws InvalidJsonException {
        try {
            return new JSONTokener(json).nextValue();
        }
        catch (final JSONException e) {
            throw new InvalidJsonException((Throwable)e);
        }
    }
    
    @Override
    public Object parse(final InputStream jsonStream, final String charset) throws InvalidJsonException {
        try {
            return new JSONTokener((Reader)new InputStreamReader(jsonStream, charset)).nextValue();
        }
        catch (final UnsupportedEncodingException e) {
            throw new JsonPathException(e);
        }
        catch (final JSONException e2) {
            throw new InvalidJsonException((Throwable)e2);
        }
    }
    
    @Override
    public Object unwrap(final Object obj) {
        if (obj == JSONObject.NULL) {
            return null;
        }
        return obj;
    }
    
    @Override
    public String toJson(final Object obj) {
        return obj.toString();
    }
    
    @Override
    public Object createArray() {
        return new JSONArray();
    }
    
    @Override
    public Object createMap() {
        return new JSONObject();
    }
    
    @Override
    public boolean isArray(final Object obj) {
        return obj instanceof JSONArray || obj instanceof List;
    }
    
    @Override
    public Object getArrayIndex(final Object obj, final int idx) {
        try {
            return this.toJsonArray(obj).get(idx);
        }
        catch (final JSONException e) {
            throw new JsonPathException((Throwable)e);
        }
    }
    
    @Override
    public void setArrayIndex(final Object array, final int index, final Object newValue) {
        try {
            if (!this.isArray(array)) {
                throw new UnsupportedOperationException();
            }
            this.toJsonArray(array).put(index, this.createJsonElement(newValue));
        }
        catch (final JSONException e) {
            throw new JsonPathException((Throwable)e);
        }
    }
    
    @Override
    public Object getMapValue(final Object obj, final String key) {
        try {
            final JSONObject jsonObject = this.toJsonObject(obj);
            final Object o = jsonObject.opt(key);
            if (o == null) {
                return JsonOrgJsonProvider.UNDEFINED;
            }
            return this.unwrap(o);
        }
        catch (final JSONException e) {
            throw new JsonPathException((Throwable)e);
        }
    }
    
    @Override
    public void setProperty(final Object obj, final Object key, final Object value) {
        try {
            if (this.isMap(obj)) {
                this.toJsonObject(obj).put(key.toString(), this.createJsonElement(value));
            }
            else {
                final JSONArray array = this.toJsonArray(obj);
                int index;
                if (key != null) {
                    index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
                }
                else {
                    index = array.length();
                }
                if (index == array.length()) {
                    array.put(this.createJsonElement(value));
                }
                else {
                    array.put(index, this.createJsonElement(value));
                }
            }
        }
        catch (final JSONException e) {
            throw new JsonPathException((Throwable)e);
        }
    }
    
    @Override
    public void removeProperty(final Object obj, final Object key) {
        if (this.isMap(obj)) {
            this.toJsonObject(obj).remove(key.toString());
        }
        else {
            final JSONArray array = this.toJsonArray(obj);
            final int index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
            array.remove(index);
        }
    }
    
    @Override
    public boolean isMap(final Object obj) {
        return obj instanceof JSONObject;
    }
    
    @Override
    public Collection<String> getPropertyKeys(final Object obj) {
        final JSONObject jsonObject = this.toJsonObject(obj);
        try {
            if (Objects.isNull(jsonObject.names())) {
                return new ArrayList<String>();
            }
            return jsonObject.keySet();
        }
        catch (final JSONException e) {
            throw new JsonPathException((Throwable)e);
        }
    }
    
    @Override
    public int length(final Object obj) {
        if (this.isArray(obj)) {
            return this.toJsonArray(obj).length();
        }
        if (this.isMap(obj)) {
            return this.toJsonObject(obj).length();
        }
        if (obj instanceof String) {
            return ((String)obj).length();
        }
        throw new JsonPathException("length operation can not applied to " + ((obj != null) ? obj.getClass().getName() : "null"));
    }
    
    @Override
    public Iterable<?> toIterable(final Object obj) {
        try {
            if (this.isArray(obj)) {
                final JSONArray arr = this.toJsonArray(obj);
                final List<Object> values = new ArrayList<Object>(arr.length());
                for (int i = 0; i < arr.length(); ++i) {
                    values.add(this.unwrap(arr.get(i)));
                }
                return values;
            }
            final JSONObject jsonObject = this.toJsonObject(obj);
            final List<Object> values = new ArrayList<Object>();
            for (int i = 0; i < jsonObject.names().length(); ++i) {
                final String key = (String)jsonObject.names().get(i);
                final Object val = jsonObject.get(key);
                values.add(this.unwrap(val));
            }
            return values;
        }
        catch (final JSONException e) {
            throw new JsonPathException((Throwable)e);
        }
    }
    
    private Object createJsonElement(final Object o) {
        return o;
    }
    
    private JSONArray toJsonArray(final Object o) {
        return (JSONArray)o;
    }
    
    private JSONObject toJsonObject(final Object o) {
        return (JSONObject)o;
    }
}
