// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.function.Function;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.ListTag;
import java.util.Collection;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap;

public final class KeyMappings
{
    private final Object2IntMap<String> keyToId;
    private final String[] keys;
    
    public KeyMappings(final String... keys) {
        this.keys = keys;
        (this.keyToId = new Object2IntOpenHashMap<String>(keys.length)).defaultReturnValue(-1);
        for (int i = 0; i < keys.length; ++i) {
            this.keyToId.put(keys[i], i);
        }
    }
    
    public KeyMappings(final Collection<String> keys) {
        this((String[])keys.toArray(new String[0]));
    }
    
    public KeyMappings(final ListTag<StringTag> keys) {
        this((String[])keys.getValue().stream().map((Function<? super Object, ?>)StringTag::getValue).toArray(String[]::new));
    }
    
    public String idToKey(final int id) {
        if (id < 0 || id >= this.keys.length) {
            return null;
        }
        return this.keys[id];
    }
    
    public int keyToId(final String identifier) {
        return this.keyToId.getInt(Key.stripMinecraftNamespace(identifier));
    }
    
    public String[] keys() {
        return this.keys;
    }
    
    public int size() {
        return this.keys.length;
    }
}
