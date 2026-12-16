// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.serialization.codecs;

import java.util.Objects;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.serialization.Codec;

public final class PairCodec<F, S> implements Codec<Pair<F, S>>
{
    private final Codec<F> first;
    private final Codec<S> second;
    
    public PairCodec(final Codec<F> first, final Codec<S> second) {
        this.first = first;
        this.second = second;
    }
    
    @Override
    public <T> DataResult<Pair<Pair<F, S>, T>> decode(final DynamicOps<T> ops, final T input) {
        return this.first.decode(ops, input).flatMap(p1 -> this.second.decode(ops, p1.getSecond()).map(p2 -> Pair.of(Pair.of(p1.getFirst(), p2.getFirst()), p2.getSecond())));
    }
    
    @Override
    public <T> DataResult<T> encode(final Pair<F, S> value, final DynamicOps<T> ops, final T rest) {
        return this.second.encode(value.getSecond(), ops, rest).flatMap(f -> this.first.encode(value.getFirst(), ops, f));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PairCodec<?, ?> pairCodec = (PairCodec<?, ?>)o;
        return Objects.equals(this.first, pairCodec.first) && Objects.equals(this.second, pairCodec.second);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.first, this.second);
    }
    
    @Override
    public String toString() {
        return "PairCodec[" + this.first + ", " + this.second;
    }
}
