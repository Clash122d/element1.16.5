// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.serialization.codecs;

import blib.com.mojang.datafixers.util.Pair;
import java.util.Objects;
import java.util.stream.Stream;
import blib.com.mojang.serialization.RecordBuilder;
import blib.com.mojang.serialization.MapLike;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.serialization.MapEncoder;
import blib.com.mojang.serialization.MapDecoder;
import blib.com.mojang.serialization.DataResult;
import java.util.function.Function;
import blib.com.mojang.serialization.Codec;
import blib.com.mojang.serialization.MapCodec;

public class KeyDispatchCodec<K, V> extends MapCodec<V>
{
    private static final String COMPRESSED_VALUE_KEY = "value";
    private final String typeKey;
    private final Codec<K> keyCodec;
    private final Function<? super V, ? extends DataResult<? extends K>> type;
    private final Function<? super K, ? extends DataResult<? extends MapDecoder<? extends V>>> decoder;
    private final Function<? super V, ? extends DataResult<? extends MapEncoder<V>>> encoder;
    
    protected KeyDispatchCodec(final String typeKey, final Codec<K> keyCodec, final Function<? super V, ? extends DataResult<? extends K>> type, final Function<? super K, ? extends DataResult<? extends MapDecoder<? extends V>>> decoder, final Function<? super V, ? extends DataResult<? extends MapEncoder<V>>> encoder) {
        this.typeKey = typeKey;
        this.keyCodec = keyCodec;
        this.type = type;
        this.decoder = decoder;
        this.encoder = encoder;
    }
    
    public KeyDispatchCodec(final String typeKey, final Codec<K> keyCodec, final Function<? super V, ? extends DataResult<? extends K>> type, final Function<? super K, ? extends DataResult<? extends MapCodec<? extends V>>> codec) {
        this(typeKey, (Codec)keyCodec, (Function)type, (Function)codec, v -> getCodec((Function<? super Object, ? extends DataResult<?>>)type, (Function<? super Object, ? extends DataResult<? extends MapEncoder<?>>>)codec, v));
    }
    
    @Override
    public <T> DataResult<V> decode(final DynamicOps<T> ops, final MapLike<T> input) {
        final T elementName = input.get(this.typeKey);
        if (elementName == null) {
            return DataResult.error(() -> "Input does not contain a key [" + this.typeKey + "]: " + input);
        }
        return this.keyCodec.decode(ops, elementName).flatMap(type -> ((DataResult)this.decoder.apply(type.getFirst())).flatMap(elementDecoder -> {
            if (ops.compressMaps()) {
                final Object value = input.get(ops.createString("value"));
                if (value == null) {
                    return DataResult.error(() -> "Input does not have a \"value\" entry: " + input);
                }
                else {
                    return elementDecoder.decoder().parse(ops, value).map((Function<? super Object, ?>)Function.identity());
                }
            }
            else {
                return elementDecoder.decode(ops, input).map((Function<? super Object, ?>)Function.identity());
            }
        }));
    }
    
    @Override
    public <T> RecordBuilder<T> encode(final V input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
        final DataResult<? extends MapEncoder<V>> encoderResult = (DataResult<? extends MapEncoder<V>>)this.encoder.apply(input);
        final RecordBuilder<T> builder = prefix.withErrorsFrom(encoderResult);
        if (encoderResult.isError()) {
            return builder;
        }
        final MapEncoder<V> elementEncoder = (MapEncoder<V>)encoderResult.result().get();
        if (ops.compressMaps()) {
            return prefix.add(this.typeKey, ((DataResult)this.type.apply(input)).flatMap(t -> this.keyCodec.encodeStart((DynamicOps<Object>)ops, t))).add("value", elementEncoder.encoder().encodeStart(ops, input));
        }
        return elementEncoder.encode(input, ops, prefix).add(this.typeKey, ((DataResult)this.type.apply(input)).flatMap(t -> this.keyCodec.encodeStart((DynamicOps<Object>)ops, t)));
    }
    
    @Override
    public <T> Stream<T> keys(final DynamicOps<T> ops) {
        final Stream<String> of = Stream.of(new String[] { this.typeKey, "value" });
        Objects.requireNonNull(ops);
        return (Stream<T>)of.map((Function<? super String, ?>)ops::createString);
    }
    
    private static <K, V> DataResult<? extends MapEncoder<V>> getCodec(final Function<? super V, ? extends DataResult<? extends K>> type, final Function<? super K, ? extends DataResult<? extends MapEncoder<? extends V>>> encoder, final V input) {
        return ((DataResult)type.apply(input)).flatMap(key -> encoder.apply(key).map(Function.identity())).map(c -> c);
    }
    
    @Override
    public String toString() {
        return "KeyDispatchCodec[" + this.keyCodec.toString() + " " + this.type + " " + this.decoder;
    }
}
