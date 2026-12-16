// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.placeholders;

import java.util.logging.Logger;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

public class PlaceholderTypesRegistryImpl implements PlaceholderTypesRegistry
{
    List<PlaceholderType<?>> registeredTypes;
    Map<Class<?>, PlaceholderType<?>> placeholderTypeByClassCache;
    
    public PlaceholderTypesRegistryImpl() {
        this.registeredTypes = new ArrayList<PlaceholderType<?>>();
        this.placeholderTypeByClassCache = new ConcurrentHashMap<Class<?>, PlaceholderType<?>>();
    }
    
    @Override
    public void registerType(final PlaceholderType<?> type) {
        this.registeredTypes.add(type);
    }
    
    @Nullable
    @Override
    public PlaceholderType<?> findMatchingType(final Object value) {
        final PlaceholderType<?> cached = this.placeholderTypeByClassCache.get(value.getClass());
        if (cached != null) {
            return cached;
        }
        for (final PlaceholderType<?> registeredType : this.registeredTypes) {
            if (registeredType.isSupports(value)) {
                this.placeholderTypeByClassCache.put(value.getClass(), registeredType);
                return registeredType;
            }
        }
        return null;
    }
    
    @Override
    public Object[] convert(final Map<String, Object> rawPlaceholders) {
        final List<Object> parsed = new ArrayList<Object>(rawPlaceholders.size());
        for (final Map.Entry<String, Object> entry : rawPlaceholders.entrySet()) {
            final PlaceholderType<?> placeholderType = this.findMatchingType(entry.getValue());
            if (placeholderType != null) {
                parsed.add(placeholderType.convert(entry.getKey(), entry.getValue()));
            }
            else {
                Logger.getLogger("MiniLocale").warning(String.format("Cannot convert placeholder %s with type %s (%s)", entry.getKey(), entry.getValue().getClass().getSimpleName(), entry.getValue()));
            }
        }
        return parsed.toArray();
    }
}
