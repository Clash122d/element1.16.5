// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.util.Iterator;
import com.sk89q.worldedit.extension.platform.Actor;
import com.google.common.collect.Maps;
import javax.annotation.Nullable;
import java.util.Objects;
import java.util.Map;

public class MapFlag<K, V> extends Flag<Map<K, V>>
{
    private final Flag<K> keyFlag;
    private final Flag<V> valueFlag;
    
    public MapFlag(final String name, final Flag<K> keyFlag, final Flag<V> valueFlag) {
        super(name);
        Objects.requireNonNull(keyFlag, "keyFlag cannot be null.");
        Objects.requireNonNull(valueFlag, "valueFlag cannot be null.");
        this.keyFlag = keyFlag;
        this.valueFlag = valueFlag;
    }
    
    public MapFlag(final String name, @Nullable final RegionGroup defaultGroup, final Flag<K> keyFlag, final Flag<V> valueFlag) {
        super(name, defaultGroup);
        Objects.requireNonNull(keyFlag, "keyFlag cannot be null.");
        Objects.requireNonNull(valueFlag, "valueFlag cannot be null.");
        this.keyFlag = keyFlag;
        this.valueFlag = valueFlag;
    }
    
    public Flag<K> getKeyFlag() {
        return this.keyFlag;
    }
    
    public Flag<V> getValueFlag() {
        return this.valueFlag;
    }
    
    @Override
    public Map<K, V> parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        if (input.isEmpty()) {
            return Maps.newHashMap();
        }
        final Map<K, V> items = Maps.newHashMap();
        for (final String str : input.split(",")) {
            final char split = (str.indexOf(61) == -1) ? ':' : '=';
            final String[] keyVal = str.split(String.valueOf(split));
            if (keyVal.length != 2) {
                throw new InvalidFlagFormat("Input must be in a 'key:value,key1=value1' format. Either ':' or '=' can be used.");
            }
            final FlagContext key = context.copyWith(null, keyVal[0], null);
            final FlagContext value = context.copyWith(null, keyVal[1], null);
            items.put(this.keyFlag.parseInput(key), this.valueFlag.parseInput(value));
        }
        return items;
    }
    
    @Override
    public Map<K, V> unmarshal(@Nullable final Object o) {
        if (o instanceof Map) {
            final Map<?, ?> map = (Map<?, ?>)o;
            final Map<K, V> items = Maps.newHashMap();
            for (final Map.Entry<?, ?> entry : map.entrySet()) {
                final K keyItem = this.keyFlag.unmarshal(entry.getKey());
                final V valueItem = this.valueFlag.unmarshal(entry.getValue());
                if (keyItem != null && valueItem != null) {
                    items.put(keyItem, valueItem);
                }
            }
            return items;
        }
        return null;
    }
    
    @Override
    public Object marshal(final Map<K, V> o) {
        final Map<Object, Object> map = Maps.newHashMap();
        for (final Map.Entry<K, V> entry : o.entrySet()) {
            map.put(this.keyFlag.marshal(entry.getKey()), this.valueFlag.marshal(entry.getValue()));
        }
        return map;
    }
}
