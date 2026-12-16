// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.scheme;

import javax.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import java.util.Objects;
import javax.annotation.Nonnull;
import me.lucko.helper.menu.Item;
import java.util.Map;

public class AbstractSchemeMapping implements SchemeMapping
{
    private final Map<Integer, Item> mapping;
    
    @Nonnull
    public static SchemeMapping of(@Nonnull final Map<Integer, Item> mapping) {
        return new AbstractSchemeMapping(mapping);
    }
    
    private AbstractSchemeMapping(@Nonnull final Map<Integer, Item> mapping) {
        Objects.requireNonNull(mapping, "mapping");
        this.mapping = (Map<Integer, Item>)ImmutableMap.copyOf((Map)mapping);
    }
    
    @Nullable
    @Override
    public Item getNullable(final int key) {
        return this.mapping.get(key);
    }
    
    @Override
    public boolean hasMappingFor(final int key) {
        return this.mapping.containsKey(key);
    }
    
    @Nonnull
    @Override
    public SchemeMapping copy() {
        return this;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof AbstractSchemeMapping && ((AbstractSchemeMapping)obj).mapping.equals(this.mapping);
    }
    
    @Override
    public int hashCode() {
        return this.mapping.hashCode();
    }
}
