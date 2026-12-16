// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.json;

import java.util.Collection;
import org.apache.tapestry5.json.JSONArray;
import org.apache.tapestry5.json.JSONCollection;
import java.util.Scanner;
import java.io.InputStream;
import lonelibs.com.jayway.jsonpath.InvalidJsonException;
import org.apache.tapestry5.json.JSONObject;

public class TapestryJsonProvider extends AbstractJsonProvider
{
    public static final TapestryJsonProvider INSTANCE;
    
    @Override
    public Object parse(final String json) throws InvalidJsonException {
        return new JSONObject(json);
    }
    
    @Override
    public Object parse(final InputStream jsonStream, final String charset) throws InvalidJsonException {
        Scanner sc = null;
        try {
            sc = new Scanner(jsonStream, charset);
            return this.parse(sc.useDelimiter("\\A").next());
        }
        finally {
            if (sc != null) {
                sc.close();
            }
        }
    }
    
    @Override
    public String toJson(final Object obj) {
        return ((JSONCollection)obj).toCompactString();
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
    public void setProperty(final Object obj, final Object key, final Object value) {
        final Object v = (value == null) ? JSONObject.NULL : value;
        if (this.isMap(obj)) {
            ((JSONObject)obj).put(key.toString(), v);
        }
    }
    
    @Override
    public boolean isMap(final Object obj) {
        return obj instanceof JSONObject;
    }
    
    @Override
    public Object getArrayIndex(final Object obj, final int idx) {
        return ((JSONArray)obj).get(idx);
    }
    
    @Override
    public Collection<String> getPropertyKeys(final Object obj) {
        return ((JSONObject)obj).keys();
    }
    
    @Override
    public Object getMapValue(final Object obj, final String key) {
        final JSONObject json = (JSONObject)obj;
        if (!json.has(key)) {
            return TapestryJsonProvider.UNDEFINED;
        }
        return json.get((Object)key);
    }
    
    @Override
    public int length(final Object obj) {
        if (obj instanceof JSONArray) {
            return ((JSONArray)obj).length();
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject)obj).length();
        }
        throw new IllegalArgumentException("Cannot determine length of " + obj + ", unsupported type.");
    }
    
    @Override
    public boolean isArray(final Object obj) {
        return obj instanceof JSONArray;
    }
    
    @Override
    public void setArrayIndex(final Object array, final int index, final Object newValue) {
        final Object v = (newValue == null) ? JSONObject.NULL : newValue;
        final JSONArray list = (JSONArray)array;
        list.put(index, v);
    }
    
    static {
        INSTANCE = new TapestryJsonProvider();
    }
}
