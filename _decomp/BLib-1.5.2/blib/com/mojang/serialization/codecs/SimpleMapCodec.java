// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.serialization.codecs;

import java.util.Objects;
import blib.com.mojang.serialization.RecordBuilder;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.MapLike;
import java.util.stream.Stream;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.serialization.Keyable;
import blib.com.mojang.serialization.Codec;
import java.util.Map;
import blib.com.mojang.serialization.MapCodec;

public final class SimpleMapCodec<K, V> extends MapCodec<Map<K, V>> implements BaseMapCodec<K, V>
{
    private final Codec<K> keyCodec;
    private final Codec<V> elementCodec;
    private final Keyable keys;
    
    public SimpleMapCodec(final Codec<K> keyCodec, final Codec<V> elementCodec, final Keyable keys) {
        this.keyCodec = keyCodec;
        this.elementCodec = elementCodec;
        this.keys = keys;
    }
    
    @Override
    public Codec<K> keyCodec() {
        return this.keyCodec;
    }
    
    @Override
    public Codec<V> elementCodec() {
        return this.elementCodec;
    }
    
    @Override
    public <T> Stream<T> keys(final DynamicOps<T> ops) {
        return this.keys.keys(ops);
    }
    
    @Override
    public <T> DataResult<Map<K, V>> decode(final DynamicOps<T> ops, final MapLike<T> input) {
        return super.decode(ops, input);
    }
    
    @Override
    public <T> RecordBuilder<T> encode(final Map<K, V> input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
        return super.encode(input, ops, prefix);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SimpleMapCodec<?, ?> that = (SimpleMapCodec<?, ?>)o;
        return Objects.equals(this.keyCodec, that.keyCodec) && Objects.equals(this.elementCodec, that.elementCodec);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.keyCodec, this.elementCodec);
    }
    
    @Override
    public String toString() {
        return "SimpleMapCodec[" + this.keyCodec + " -> " + this.elementCodec;
    }
}
