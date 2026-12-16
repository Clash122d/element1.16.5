// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import java.util.Collections;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Map;

final class InterpolatorStringLookup extends AbstractStringLookup
{
    static final AbstractStringLookup INSTANCE;
    private static final char PREFIX_SEPARATOR = ':';
    private final StringLookup defaultStringLookup;
    private final Map<String, StringLookup> stringLookupMap;
    
    InterpolatorStringLookup() {
        this((Map<String, Object>)null);
    }
    
    InterpolatorStringLookup(final Map<String, StringLookup> stringLookupMap, final StringLookup defaultStringLookup, final boolean addDefaultLookups) {
        this.defaultStringLookup = defaultStringLookup;
        this.stringLookupMap = stringLookupMap.entrySet().stream().collect(Collectors.toMap(e -> StringLookupFactory.toKey(e.getKey()), (Function<? super Object, ? extends StringLookup>)Map.Entry::getValue));
        if (addDefaultLookups) {
            StringLookupFactory.INSTANCE.addDefaultStringLookups(this.stringLookupMap);
        }
    }
    
     <V> InterpolatorStringLookup(final Map<String, V> defaultMap) {
        this(StringLookupFactory.INSTANCE.mapStringLookup(defaultMap));
    }
    
    InterpolatorStringLookup(final StringLookup defaultStringLookup) {
        this(Collections.emptyMap(), defaultStringLookup, true);
    }
    
    public Map<String, StringLookup> getStringLookupMap() {
        return this.stringLookupMap;
    }
    
    @Override
    public String lookup(String key) {
        if (key == null) {
            return null;
        }
        final int prefixPos = key.indexOf(58);
        if (prefixPos >= 0) {
            final String prefix = StringLookupFactory.toKey(key.substring(0, prefixPos));
            final String name = key.substring(prefixPos + 1);
            final StringLookup lookup = this.stringLookupMap.get(prefix);
            String value = null;
            if (lookup != null) {
                value = lookup.lookup(name);
            }
            if (value != null) {
                return value;
            }
            key = key.substring(prefixPos + 1);
        }
        if (this.defaultStringLookup != null) {
            return this.defaultStringLookup.lookup(key);
        }
        return null;
    }
    
    @Override
    public String toString() {
        return super.toString() + " [stringLookupMap=" + this.stringLookupMap + ", defaultStringLookup=" + this.defaultStringLookup + "]";
    }
    
    static {
        INSTANCE = new InterpolatorStringLookup();
    }
}
