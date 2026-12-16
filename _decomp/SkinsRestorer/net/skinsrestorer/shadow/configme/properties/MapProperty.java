// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import java.util.Objects;
import java.util.Collections;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;
import java.util.Map;

public class MapProperty<V> extends BaseProperty<Map<String, V>>
{
    private final PropertyType<V> type;
    
    public MapProperty(@NotNull final String path, @NotNull final Map<String, V> defaultValue, @NotNull final PropertyType<V> type) {
        super(path, Collections.unmodifiableMap((Map<?, ?>)defaultValue));
        Objects.requireNonNull(type, "type");
        this.type = type;
    }
    
    @Nullable
    @Override
    protected Map<String, V> getFromReader(@NotNull final PropertyReader reader, @NotNull final ConvertErrorRecorder errorRecorder) {
        final Object rawObject = reader.getObject(this.getPath());
        if (!(rawObject instanceof Map)) {
            return null;
        }
        final Map<?, ?> rawMap = (Map<?, ?>)rawObject;
        final Map<String, V> map = new LinkedHashMap<String, V>();
        for (final Map.Entry<?, ?> entry : rawMap.entrySet()) {
            final String path = entry.getKey().toString();
            final V value = this.type.convert(entry.getValue(), errorRecorder);
            if (value != null) {
                map.put(path, value);
            }
        }
        return this.postProcessMap(map);
    }
    
    @NotNull
    @Override
    public Object toExportValue(@NotNull final Map<String, V> value) {
        final Map<String, Object> exportMap = new LinkedHashMap<String, Object>();
        for (final Map.Entry<String, V> entry : value.entrySet()) {
            exportMap.put(entry.getKey(), this.type.toExportValue(entry.getValue()));
        }
        return exportMap;
    }
    
    @NotNull
    protected Map<String, V> postProcessMap(@NotNull final Map<String, V> constructedMap) {
        return Collections.unmodifiableMap((Map<? extends String, ? extends V>)constructedMap);
    }
}
