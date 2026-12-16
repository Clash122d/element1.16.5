// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.serialization.codecs;

import java.util.function.Consumer;
import java.util.Objects;
import java.util.Iterator;
import com.mojang.serialization.RecordBuilder;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import com.mojang.serialization.Lifecycle;
import com.mojang.datafixers.util.Unit;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import com.mojang.serialization.Codec;

public final class CompoundListCodec<K, V> implements Codec<List<Pair<K, V>>>
{
    private final Codec<K> keyCodec;
    private final Codec<V> elementCodec;
    
    public CompoundListCodec(final Codec<K> keyCodec, final Codec<V> elementCodec) {
        this.keyCodec = keyCodec;
        this.elementCodec = elementCodec;
    }
    
    @Override
    public <T> DataResult<Pair<List<Pair<K, V>>, T>> decode(final DynamicOps<T> ops, final T input) {
        return ops.getMapEntries(input).flatMap(map -> {
            final ImmutableList.Builder<Pair<K, V>> read = ImmutableList.builder();
            final ImmutableMap.Builder<Object, Object> failed = ImmutableMap.builder();
            final AtomicReference<DataResult<Unit>> result = new AtomicReference<DataResult<Unit>>(DataResult.success(Unit.INSTANCE, Lifecycle.experimental()));
            map.accept((key, value) -> {
                final DataResult<K> k = this.keyCodec.parse(ops, key);
                final DataResult<V> v = this.elementCodec.parse(ops, value);
                final DataResult<Pair<K, V>> readEntry = (DataResult<Pair<K, V>>)k.apply2stable(Pair::new, v);
                readEntry.error().ifPresent(e -> failed.put(key, value));
                result.setPlain(result.getPlain().apply2stable((u, e) -> {
                    read.add(e);
                    return u;
                }, readEntry));
                return;
            });
            final ImmutableList<Pair<K, V>> elements = read.build();
            final Object errors = ops.createMap(failed.build());
            final Pair<List<Pair<K, V>>, Object> pair = (Pair<List<Pair<K, V>>, Object>)Pair.of(elements, errors);
            return result.getPlain().map(unit -> pair).setPartial(pair);
        });
    }
    
    @Override
    public <T> DataResult<T> encode(final List<Pair<K, V>> input, final DynamicOps<T> ops, final T prefix) {
        final RecordBuilder<T> builder = ops.mapBuilder();
        for (final Pair<K, V> pair : input) {
            builder.add(this.keyCodec.encodeStart(ops, pair.getFirst()), this.elementCodec.encodeStart(ops, pair.getSecond()));
        }
        return builder.build(prefix);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompoundListCodec<?, ?> that = (CompoundListCodec<?, ?>)o;
        return Objects.equals(this.keyCodec, that.keyCodec) && Objects.equals(this.elementCodec, that.elementCodec);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.keyCodec, this.elementCodec);
    }
    
    @Override
    public String toString() {
        return "CompoundListCodec[" + this.keyCodec + " -> " + this.elementCodec;
    }
}
