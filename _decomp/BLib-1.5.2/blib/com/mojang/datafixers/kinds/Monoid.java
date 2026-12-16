// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.kinds;

import com.google.common.collect.ImmutableList;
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
                final ImmutableList.Builder<T> builder = (ImmutableList.Builder<T>)ImmutableList.builder();
                builder.addAll((Iterable)first);
                builder.addAll((Iterable)second);
                return (List<T>)builder.build();
            }
        };
    }
}
