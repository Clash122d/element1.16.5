// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.datafixers.kinds;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.List;

public interface Monoid<T>
{
    T point();
    
    T add(final T p0, final T p1);
    
    default <T> Monoid<List<T>> listMonoid() {
        return new Monoid<List<T>>() {
            @Override
            public List<T> point() {
                return (List<T>)ImmutableList.of();
            }
            
            @Override
            public List<T> add(final List<T> first, final List<T> second) {
                final ImmutableList.Builder<T> builder = ImmutableList.builder();
                builder.addAll((Iterable<? extends T>)first);
                builder.addAll((Iterable<? extends T>)second);
                return builder.build();
            }
        };
    }
}
