// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.registry.state;

import java.util.Objects;
import com.fastasyncworldedit.core.limit.PropertyRemap;
import com.fastasyncworldedit.core.registry.state.PropertyKey;
import javax.annotation.Nullable;
import java.util.List;

public interface Property<T>
{
    String getName();
    
    List<T> getValues();
    
    @Nullable
    T getValueFor(final String string) throws IllegalArgumentException;
    
    default int getIndex(final T value) {
        return this.getValues().indexOf(value);
    }
    
    default int getIndexFor(final CharSequence value) throws IllegalArgumentException {
        return this.getIndex(this.getValueFor(value.toString()));
    }
    
    default PropertyKey getKey() {
        return PropertyKey.getOrCreate(this.getName());
    }
    
    default PropertyRemap<T> getRemap(final Object from, final Object to) {
        Objects.requireNonNull(from);
        Objects.requireNonNull(to);
        return new PropertyRemap<T>(this, (T)from, (T)to);
    }
}
