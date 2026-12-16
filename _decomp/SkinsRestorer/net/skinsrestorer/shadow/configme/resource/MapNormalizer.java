// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.resource;

import java.util.Iterator;
import java.util.Objects;
import java.util.LinkedHashMap;
import java.util.Optional;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Map;

public class MapNormalizer
{
    private final boolean splitDotPaths;
    
    public MapNormalizer(final boolean splitDotPaths) {
        this.splitDotPaths = splitDotPaths;
    }
    
    protected final boolean splitDotPaths() {
        return this.splitDotPaths;
    }
    
    @Nullable
    public Map<String, Object> normalizeMap(@Nullable final Map<Object, Object> loadedMap) {
        if (loadedMap == null) {
            return null;
        }
        return this.createNormalizedMapIfNeeded(loadedMap).orElse((Map<String, Object>)loadedMap);
    }
    
    @NotNull
    protected Optional<Map<String, Object>> createNormalizedMapIfNeeded(@NotNull final Object value) {
        if (!(value instanceof Map)) {
            return Optional.empty();
        }
        final Map<Object, Object> map = (Map<Object, Object>)value;
        boolean mapNeedsModification = false;
        for (final Map.Entry<Object, Object> entry : map.entrySet()) {
            this.createNormalizedMapIfNeeded(entry.getValue()).ifPresent(newMap -> map.put(entry.getKey(), newMap));
            if (!mapNeedsModification && this.isKeyInvalid(entry.getKey())) {
                mapNeedsModification = true;
            }
        }
        if (mapNeedsModification) {
            final Map<String, Object> cleanedMap = new LinkedHashMap<String, Object>(map.size());
            for (final Map.Entry<Object, Object> entry2 : map.entrySet()) {
                this.addValueIntoMap(cleanedMap, Objects.toString(entry2.getKey()), entry2.getValue());
            }
            return Optional.of(cleanedMap);
        }
        return Optional.empty();
    }
    
    protected boolean isKeyInvalid(@NotNull final Object key) {
        return !(key instanceof String) || (this.splitDotPaths && ((String)key).contains("."));
    }
    
    protected void addValueIntoMap(@NotNull final Map<String, Object> map, @NotNull final String path, @NotNull final Object value) {
        final int dotPosition = this.splitDotPaths ? path.indexOf(".") : -1;
        if (dotPosition > -1) {
            final String pathElement = path.substring(0, dotPosition);
            final Map<String, Object> mapAtPath = this.getOrInsertMap(map, pathElement);
            this.addValueIntoMap(mapAtPath, path.substring(dotPosition + 1), value);
        }
        else if (value instanceof Map) {
            final Map<String, Object> mapAtPath2 = this.getOrInsertMap(map, path);
            final Map<?, ?> mapValue = (Map<?, ?>)value;
            final Map<String, Object> mapAtPath;
            mapValue.forEach((entryKey, entryValue) -> this.addValueIntoMap(mapAtPath, Objects.toString(entryKey), entryValue));
        }
        else {
            map.put(path, value);
        }
    }
    
    @NotNull
    protected Map<String, Object> getOrInsertMap(@NotNull final Map<String, Object> parentMap, @NotNull final String path) {
        final Object value = parentMap.get(path);
        if (value instanceof Map) {
            return (Map)value;
        }
        final Map<String, Object> newMap = new LinkedHashMap<String, Object>();
        parentMap.put(path, newMap);
        return newMap;
    }
}
