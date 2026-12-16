// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.serialization.codecs;

import java.util.Optional;
import java.util.function.Function;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.serialization.Codec;

record XorCodec<F, S>(Codec<F> first, Codec<S> second) implements Codec<Either<F, S>> {
    @Override
    public <T> DataResult<Pair<Either<F, S>, T>> decode(final DynamicOps<T> ops, final T input) {
        final DataResult<Pair<Either<F, S>, T>> firstRead = this.first.decode(ops, input).map(vo -> vo.mapFirst(Either::left));
        final DataResult<Pair<Either<F, S>, T>> secondRead = this.second.decode(ops, input).map(vo -> vo.mapFirst(Either::right));
        final Optional<Pair<Either<F, S>, T>> firstResult = firstRead.result();
        final Optional<Pair<Either<F, S>, T>> secondResult = secondRead.result();
        if (firstResult.isPresent() && secondResult.isPresent()) {
            return (DataResult<Pair<Either<F, S>, T>>)DataResult.error(() -> "Both alternatives read successfully, can not pick the correct one; first: " + firstResult.get() + " second: " + secondResult.get(), firstResult.get());
        }
        if (firstResult.isPresent()) {
            return firstRead;
        }
        if (secondResult.isPresent()) {
            return secondRead;
        }
        return (DataResult<Pair<Either<F, S>, T>>)firstRead.apply2((f, s) -> s, (DataResult<Pair>)secondRead);
    }
    
    @Override
    public <T> DataResult<T> encode(final Either<F, S> input, final DynamicOps<T> ops, final T prefix) {
        return input.map(value1 -> this.first.encode(value1, ops, prefix), value2 -> this.second.encode(value2, ops, prefix));
    }
}
