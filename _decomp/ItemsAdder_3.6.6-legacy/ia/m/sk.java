// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import lonelibs.com.alibaba.fastjson2.JSONArray;
import lonelibs.com.alibaba.fastjson2.JSONObject;
import lonelibs.com.jayway.jsonpath.JsonPathException;
import java.io.Reader;
import lonelibs.com.alibaba.fastjson2.JSONReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import lonelibs.com.alibaba.fastjson2.JSON;
import lonelibs.com.jayway.jsonpath.spi.json.AbstractJsonProvider;

public class sk extends AbstractJsonProvider
{
    public Object unwrap(final Object o) {
        return o;
    }
    
    public Object parse(final String s) {
        return JSON.parse(s);
    }
    
    public Object parse(final InputStream in, final String charsetName) {
        try {
            final JSONReader of = JSONReader.of((Reader)new InputStreamReader(in, charsetName));
            final JSONObject jsonObject = of.readJSONObject();
            of.close();
            return jsonObject;
        }
        catch (final Throwable t) {
            throw new JsonPathException(t);
        }
    }
    
    public String toJson(final Object o) {
        return JSON.toJSONString(o);
    }
    
    public Object createArray() {
        return new JSONArray();
    }
    
    public Object createMap() {
        return new JSONObject();
    }
    
    public boolean isArray(final Object o) {
        return o instanceof JSONObject || o instanceof List;
    }
    
    public Object getArrayIndex(final Object o, final int n) {
        return this.i(o).get(n);
    }
    
    public void setArrayIndex(final Object o, final int n, final Object o2) {
        if (!this.isArray(o)) {
            throw new UnsupportedOperationException();
        }
        final JSONArray i = this.i(o);
        if (n == i.size()) {
            i.add(o2);
        }
        else {
            i.set(n, o2);
        }
    }
    
    public Object getMapValue(final Object o, final String s) {
        final JSONObject j = this.j(o);
        final Object value = j.get(s);
        if (!j.containsKey(s)) {
            return sk.UNDEFINED;
        }
        return this.unwrap(value);
    }
    
    public void setProperty(final Object o, final Object o2, final Object o3) {
        if (this.isMap(o)) {
            this.j(o).put((Object)o2.toString(), o3);
        }
        else {
            final JSONArray i = this.i(o);
            int size;
            if (o2 != null) {
                size = (int)((o2 instanceof Integer) ? o2 : Integer.parseInt(o2.toString()));
            }
            else {
                size = i.size();
            }
            if (size == i.size()) {
                i.add(o3);
            }
            else {
                i.set(size, o3);
            }
        }
    }
    
    public void removeProperty(final Object o, final Object o2) {
        if (this.isMap(o)) {
            this.j(o).remove((Object)o2.toString());
        }
        else {
            this.i(o).remove((o2 instanceof Integer) ? ((int)o2) : Integer.parseInt(o2.toString()));
        }
    }
    
    public boolean isMap(final Object o) {
        return o instanceof JSONObject;
    }
    
    public Collection<String> getPropertyKeys(final Object o) {
        final ArrayList list = new ArrayList();
        final Iterator iterator = this.j(o).entrySet().iterator();
        while (iterator.hasNext()) {
            list.add(((Map.Entry<String, V>)iterator.next()).getKey());
        }
        return list;
    }
    
    public int length(final Object o) {
        if (this.isArray(o)) {
            return this.i(o).size();
        }
        if (this.isMap(o)) {
            return this.j(o).entrySet().size();
        }
        if (sm.k(o)) {
            return o.toString().length();
        }
        throw new JsonPathException("length operation can not applied to " + ((o != null) ? o.getClass().getName() : "null"));
    }
    
    public Iterable<?> toIterable(final Object o) {
        final JSONArray i = this.i(o);
        final ArrayList list = new ArrayList(i.size());
        final Iterator iterator = i.iterator();
        while (iterator.hasNext()) {
            list.add(this.unwrap(iterator.next()));
        }
        return list;
    }
    
    private JSONArray i(final Object o) {
        return (JSONArray)o;
    }
    
    private JSONObject j(final Object o) {
        return (JSONObject)o;
    }
}
