// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.mapper;

import java.util.Iterator;
import java.util.HashMap;
import org.json.JSONObject;
import java.util.ArrayList;
import org.json.JSONArray;
import lonelibs.com.jayway.jsonpath.TypeRef;
import java.util.Map;
import java.util.List;
import lonelibs.com.jayway.jsonpath.Configuration;

public class JsonOrgMappingProvider implements MappingProvider
{
    @Override
    public <T> T map(final Object source, final Class<T> targetType, final Configuration configuration) {
        if (source == null) {
            return null;
        }
        if (targetType.equals(Object.class) || targetType.equals(List.class) || targetType.equals(Map.class)) {
            return (T)this.mapToObject(source);
        }
        return (T)source;
    }
    
    @Override
    public <T> T map(final Object source, final TypeRef<T> targetType, final Configuration configuration) {
        throw new UnsupportedOperationException("JsonOrg provider does not support TypeRef! Use a Jackson or Gson based provider");
    }
    
    private Object mapToObject(final Object source) {
        if (source instanceof JSONArray) {
            final List<Object> mapped = new ArrayList<Object>();
            final JSONArray array = (JSONArray)source;
            for (int i = 0; i < array.length(); ++i) {
                mapped.add(this.mapToObject(array.get(i)));
            }
            return mapped;
        }
        if (source instanceof JSONObject) {
            final Map<String, Object> mapped2 = new HashMap<String, Object>();
            final JSONObject obj = (JSONObject)source;
            for (final Object o : obj.keySet()) {
                final String key = o.toString();
                mapped2.put(key, this.mapToObject(obj.get(key)));
            }
            return mapped2;
        }
        if (source == JSONObject.NULL) {
            return null;
        }
        return source;
    }
}
