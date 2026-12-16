// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.serialization;

import java.util.Map;
import com.mojang.datafixers.util.Pair;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;

public interface MapLike<T>
{
    @Nullable
    T get(final T p0);
    
    @Nullable
    T get(final String p0);
    
    Stream<Pair<T, T>> entries();
    
    default <T> MapLike<T> forMap(final Map<T, T> map, final DynamicOps<T> ops) {
        return new MapLike<T>() {
            @Nullable
            @Override
            public T get(final T key) {
                return map.get(key);
            }
            
            @Nullable
            @Override
            public T get(final String key) {
                return this.get(ops.createString(key));
            }
            
            @Override
            public Stream<Pair<T, T>> entries() {
                return map.entrySet().stream().map(e -> Pair.of(e.getKey(), e.getValue()));
            }
            
            @Override
            public String toString() {
                return "MapLike[" + map;
            }
        };
    }
}
