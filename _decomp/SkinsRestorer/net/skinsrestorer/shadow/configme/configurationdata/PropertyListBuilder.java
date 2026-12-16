// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.configurationdata;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.skinsrestorer.shadow.configme.exception.ConfigMeException;
import net.skinsrestorer.shadow.configme.properties.Property;
import java.util.LinkedHashMap;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.Map;

public class PropertyListBuilder
{
    @NotNull
    private Map<String, Object> rootEntries;
    
    public PropertyListBuilder() {
        this.rootEntries = new LinkedHashMap<String, Object>();
    }
    
    public void add(@NotNull final Property<?> property) {
        final String[] paths = property.getPath().split("\\.");
        Map<String, Object> map = this.rootEntries;
        for (int i = 0; i < paths.length - 1; ++i) {
            map = getChildMap(map, paths[i]);
        }
        final String end = paths[paths.length - 1];
        if (map.containsKey(end)) {
            throw new ConfigMeException("Path at '" + property.getPath() + "' already exists");
        }
        map.put(end, property);
    }
    
    @NotNull
    public List<Property<?>> create() {
        final List<Property<?>> result = new ArrayList<Property<?>>();
        collectEntries(this.rootEntries, result);
        return result;
    }
    
    @NotNull
    protected final Map<String, Object> getRootEntries() {
        return this.rootEntries;
    }
    
    @NotNull
    private static Map<String, Object> getChildMap(@NotNull final Map<String, Object> parent, @NotNull final String path) {
        final Object o = parent.get(path);
        if (o instanceof Map) {
            return asTypedMap(o);
        }
        if (o == null) {
            final Map<String, Object> map = new LinkedHashMap<String, Object>();
            parent.put(path, map);
            return map;
        }
        if (o instanceof Property) {
            throw new ConfigMeException("Unexpected entry found at path '" + path + "'");
        }
        throw new ConfigMeException("Value of unknown type found at '" + path + "': " + o);
    }
    
    private static void collectEntries(@NotNull final Map<String, Object> map, @NotNull final List<Property<?>> results) {
        for (final Object o : map.values()) {
            if (o instanceof Map) {
                collectEntries(asTypedMap(o), results);
            }
            else {
                if (!(o instanceof Property)) {
                    continue;
                }
                results.add((Property)o);
            }
        }
    }
    
    @NotNull
    private static Map<String, Object> asTypedMap(@NotNull final Object o) {
        return (Map)o;
    }
}
