// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.meta;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class MetaData implements Meta
{
    private final Map<MetaKey<?>, Object> meta;
    
    public MetaData() {
        this.meta = new HashMap<MetaKey<?>, Object>();
    }
    
    @Override
    public <T> Meta set(final MetaKey<T> key, final T value) {
        this.meta.put(key, value);
        return this;
    }
    
    @Override
    public <T> T get(final MetaKey<T> key) {
        final Object value = this.meta.get(key);
        if (value == null) {
            return key.getDefaultValue();
        }
        return key.getType().cast(value);
    }
    
    @Override
    public Map<MetaKey<?>, Object> getMeta() {
        return Collections.unmodifiableMap((Map<? extends MetaKey<?>, ?>)this.meta);
    }
    
    @Override
    public Meta apply(final Meta meta) {
        this.meta.putAll(meta.getMeta());
        return this;
    }
}
