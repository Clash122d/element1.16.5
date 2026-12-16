// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import java.util.Arrays;
import java.util.function.Function;

public class LookupRegistry<V>
{
    private static final char[] KEY_IGNORE_CHARS;
    private final CaseInsensitiveMap<V> valuesMap;
    
    public static <V> LookupRegistry<V> fromValues(final V[] values, final Function<V, String> keyExtractor) {
        return fromValues(Arrays.asList(values), keyExtractor);
    }
    
    public static <V> LookupRegistry<V> fromValues(final Iterable<V> values, final Function<V, String> keyExtractor) {
        final LookupRegistry<V> registry = new LookupRegistry<V>();
        registry.putAll(values, keyExtractor);
        return registry;
    }
    
    protected LookupRegistry() {
        this.valuesMap = new CaseInsensitiveHashMap<V>();
    }
    
    @Nullable
    public V lookup(final String key) {
        if (key == null) {
            return null;
        }
        return this.valuesMap.get(this.removeIgnoredChars(key));
    }
    
    protected void putAll(final Iterable<V> values, final Function<V, String> keyExtractor) {
        for (final V value : values) {
            this.put(keyExtractor.apply(value), value);
        }
    }
    
    public void put(final String key, final V value) {
        this.valuesMap.put(this.removeIgnoredChars(key), value);
    }
    
    private String removeIgnoredChars(final String valueName) {
        return Strings.stripChars(valueName, LookupRegistry.KEY_IGNORE_CHARS);
    }
    
    @Override
    public String toString() {
        return "LookupRegistry [values=" + this.valuesMap + "]";
    }
    
    static {
        KEY_IGNORE_CHARS = new char[] { '-', '_', ' ' };
    }
}
