// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.serialization.codecs;

import java.util.stream.Stream;
import java.util.Objects;
import blib.com.mojang.serialization.RecordBuilder;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.MapLike;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.serialization.MapCodec;

public final class PairMapCodec<F, S> extends MapCodec<Pair<F, S>>
{
    private final MapCodec<F> first;
    private final MapCodec<S> second;
    
    public PairMapCodec(final MapCodec<F> first, final MapCodec<S> second) {
        this.first = first;
        this.second = second;
    }
    
    @Override
    public <T> DataResult<Pair<F, S>> decode(final DynamicOps<T> ops, final MapLike<T> input) {
        return this.first.decode(ops, input).flatMap(p1 -> this.second.decode(ops, (MapLike<Object>)input).map(p2 -> Pair.of(p1, p2)));
    }
    
    @Override
    public <T> RecordBuilder<T> encode(final Pair<F, S> input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
        return this.first.encode(input.getFirst(), ops, this.second.encode(input.getSecond(), ops, prefix));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PairMapCodec<?, ?> pairCodec = (PairMapCodec<?, ?>)o;
        return Objects.equals(this.first, pairCodec.first) && Objects.equals(this.second, pairCodec.second);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.first, this.second);
    }
    
    @Override
    public String toString() {
        return "PairMapCodec[" + this.first + ", " + this.second;
    }
    
    @Override
    public <T> Stream<T> keys(final DynamicOps<T> ops) {
        return Stream.concat((Stream<? extends T>)this.first.keys((DynamicOps<? extends T>)ops), (Stream<? extends T>)this.second.keys((DynamicOps<? extends T>)ops));
    }
}
