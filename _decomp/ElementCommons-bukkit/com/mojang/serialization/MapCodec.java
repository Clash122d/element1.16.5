// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.serialization;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Suppliers;
import java.util.function.UnaryOperator;
import com.mojang.datafixers.DataFixUtils;
import java.util.function.Consumer;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.datafixers.util.Pair;
import java.util.function.Function;
import java.util.Objects;
import java.util.stream.Stream;

public abstract class MapCodec<A> extends CompressorHolder implements MapDecoder<A>, MapEncoder<A>
{
    public static <A> MapCodec<A> assumeMapUnsafe(final Codec<A> codec) {
        return new MapCodec<A>() {
            private static final String COMPRESSED_VALUE_KEY = "value";
            
            @Override
            public <T> Stream<T> keys(final DynamicOps<T> ops) {
                return Stream.of(ops.createString("value"));
            }
            
            @Override
            public <T> DataResult<A> decode(final DynamicOps<T> ops, final MapLike<T> input) {
                if (!ops.compressMaps()) {
                    return codec.parse(ops, ops.createMap(input.entries()));
                }
                final T value = input.get("value");
                if (value == null) {
                    return DataResult.error(() -> "Missing value");
                }
                return codec.parse(ops, value);
            }
            
            @Override
            public <T> RecordBuilder<T> encode(final A input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
                final DataResult<T> encoded = codec.encodeStart(ops, input);
                if (ops.compressMaps()) {
                    return prefix.add("value", encoded);
                }
                final DataResult<T> dataResult = encoded;
                Objects.requireNonNull(ops);
                final DataResult<MapLike<T>> encodedMapResult = (DataResult<MapLike<T>>)dataResult.flatMap((Function<? super T, ? extends DataResult<Object>>)ops::getMap);
                return encodedMapResult.map(encodedMap -> {
                    encodedMap.entries().forEach(pair -> prefix.add(pair.getFirst(), pair.getSecond()));
                    return prefix;
                }).result().orElseGet(() -> prefix.withErrorsFrom(encodedMapResult));
            }
        };
    }
    
    public final <O> RecordCodecBuilder<O, A> forGetter(final Function<O, A> getter) {
        return RecordCodecBuilder.of(getter, this);
    }
    
    public static <A> MapCodec<A> of(final MapEncoder<A> encoder, final MapDecoder<A> decoder) {
        return of(encoder, decoder, () -> "MapCodec[" + encoder + " " + decoder);
    }
    
    public static <A> MapCodec<A> of(final MapEncoder<A> encoder, final MapDecoder<A> decoder, final Supplier<String> name) {
        return new MapCodec<A>() {
            @Override
            public <T> Stream<T> keys(final DynamicOps<T> ops) {
                return Stream.concat((Stream<? extends T>)encoder.keys(ops), (Stream<? extends T>)decoder.keys(ops));
            }
            
            @Override
            public <T> DataResult<A> decode(final DynamicOps<T> ops, final MapLike<T> input) {
                return decoder.decode(ops, input);
            }
            
            @Override
            public <T> RecordBuilder<T> encode(final A input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
                return encoder.encode(input, ops, prefix);
            }
            
            @Override
            public String toString() {
                return name.get();
            }
        };
    }
    
    public static <A> MapCodec<A> recursive(final String name, final Function<Codec<A>, MapCodec<A>> wrapped) {
        return new RecursiveMapCodec<A>(name, wrapped);
    }
    
    public MapCodec<A> fieldOf(final String name) {
        return this.codec().fieldOf(name);
    }
    
    @Override
    public MapCodec<A> withLifecycle(final Lifecycle lifecycle) {
        return new MapCodec<A>() {
            @Override
            public <T> Stream<T> keys(final DynamicOps<T> ops) {
                return MapCodec.this.keys(ops);
            }
            
            @Override
            public <T> DataResult<A> decode(final DynamicOps<T> ops, final MapLike<T> input) {
                return MapCodec.this.decode(ops, input).setLifecycle(lifecycle);
            }
            
            @Override
            public <T> RecordBuilder<T> encode(final A input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
                return MapCodec.this.encode(input, ops, prefix).setLifecycle(lifecycle);
            }
            
            @Override
            public String toString() {
                return MapCodec.this.toString();
            }
        };
    }
    
    public Codec<A> codec() {
        return new MapCodecCodec<A>(this);
    }
    
    public MapCodec<A> stable() {
        return this.withLifecycle(Lifecycle.stable());
    }
    
    public MapCodec<A> deprecated(final int since) {
        return this.withLifecycle(Lifecycle.deprecated(since));
    }
    
    public <S> MapCodec<S> xmap(final Function<? super A, ? extends S> to, final Function<? super S, ? extends A> from) {
        return of(this.comap((Function<? super S, ?>)from), this.map((Function<? super Object, ? extends S>)to), () -> this.toString() + "[xmapped]");
    }
    
    public <S> MapCodec<S> flatXmap(final Function<? super A, ? extends DataResult<? extends S>> to, final Function<? super S, ? extends DataResult<? extends A>> from) {
        return Codec.of(this.flatComap((Function<? super S, ? extends DataResult<?>>)from), this.flatMap((Function<? super Object, ? extends DataResult<? extends S>>)to), () -> this.toString() + "[flatXmapped]");
    }
    
    public MapCodec<A> validate(final Function<A, DataResult<A>> checker) {
        return this.flatXmap((Function<? super A, ? extends DataResult<? extends A>>)checker, (Function<? super A, ? extends DataResult<? extends A>>)checker);
    }
    
    public <E> MapCodec<A> dependent(final MapCodec<E> initialInstance, final Function<A, Pair<E, MapCodec<E>>> splitter, final BiFunction<A, E, A> combiner) {
        return (MapCodec<A>)new Dependent((MapCodec<Object>)this, (MapCodec<Object>)initialInstance, (Function<Object, Pair<Object, MapCodec<Object>>>)splitter, (BiFunction<Object, Object, Object>)combiner);
    }
    
    @Override
    public abstract <T> Stream<T> keys(final DynamicOps<T> p0);
    
    public MapCodec<A> mapResult(final ResultFunction<A> function) {
        return new MapCodec<A>() {
            @Override
            public <T> Stream<T> keys(final DynamicOps<T> ops) {
                return MapCodec.this.keys(ops);
            }
            
            @Override
            public <T> RecordBuilder<T> encode(final A input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
                return function.coApply(ops, input, MapCodec.this.encode(input, ops, prefix));
            }
            
            @Override
            public <T> DataResult<A> decode(final DynamicOps<T> ops, final MapLike<T> input) {
                return function.apply(ops, input, MapCodec.this.decode(ops, input));
            }
            
            @Override
            public String toString() {
                return MapCodec.this + "[mapResult " + function;
            }
        };
    }
    
    public MapCodec<A> orElse(final Consumer<String> onError, final A value) {
        return this.orElse(DataFixUtils.consumerToFunction(onError), value);
    }
    
    public MapCodec<A> orElse(final UnaryOperator<String> onError, final A value) {
        return this.mapResult(new ResultFunction<A>() {
            @Override
            public <T> DataResult<A> apply(final DynamicOps<T> ops, final MapLike<T> input, final DataResult<A> a) {
                return DataResult.success(a.mapError(onError).result().orElse(value));
            }
            
            @Override
            public <T> RecordBuilder<T> coApply(final DynamicOps<T> ops, final A input, final RecordBuilder<T> t) {
                return t.mapError(onError);
            }
            
            @Override
            public String toString() {
                return "OrElse[" + onError + " " + value;
            }
        });
    }
    
    public MapCodec<A> orElseGet(final Consumer<String> onError, final Supplier<? extends A> value) {
        return this.orElseGet(DataFixUtils.consumerToFunction(onError), value);
    }
    
    public MapCodec<A> orElseGet(final UnaryOperator<String> onError, final Supplier<? extends A> value) {
        return this.mapResult(new ResultFunction<A>() {
            @Override
            public <T> DataResult<A> apply(final DynamicOps<T> ops, final MapLike<T> input, final DataResult<A> a) {
                return DataResult.success(a.mapError(onError).result().orElseGet(value));
            }
            
            @Override
            public <T> RecordBuilder<T> coApply(final DynamicOps<T> ops, final A input, final RecordBuilder<T> t) {
                return t.mapError(onError);
            }
            
            @Override
            public String toString() {
                return "OrElseGet[" + onError + " " + value.get();
            }
        });
    }
    
    public MapCodec<A> orElse(final A value) {
        return this.mapResult(new ResultFunction<A>() {
            @Override
            public <T> DataResult<A> apply(final DynamicOps<T> ops, final MapLike<T> input, final DataResult<A> a) {
                return DataResult.success(a.result().orElse(value));
            }
            
            @Override
            public <T> RecordBuilder<T> coApply(final DynamicOps<T> ops, final A input, final RecordBuilder<T> t) {
                return t;
            }
            
            @Override
            public String toString() {
                return "OrElse[" + value;
            }
        });
    }
    
    public MapCodec<A> orElseGet(final Supplier<? extends A> value) {
        return this.mapResult(new ResultFunction<A>() {
            @Override
            public <T> DataResult<A> apply(final DynamicOps<T> ops, final MapLike<T> input, final DataResult<A> a) {
                return DataResult.success(a.result().orElseGet(value));
            }
            
            @Override
            public <T> RecordBuilder<T> coApply(final DynamicOps<T> ops, final A input, final RecordBuilder<T> t) {
                return t;
            }
            
            @Override
            public String toString() {
                return "OrElseGet[" + value.get();
            }
        });
    }
    
    public MapCodec<A> setPartial(final Supplier<A> value) {
        return this.mapResult(new ResultFunction<A>() {
            @Override
            public <T> DataResult<A> apply(final DynamicOps<T> ops, final MapLike<T> input, final DataResult<A> a) {
                return a.setPartial(value);
            }
            
            @Override
            public <T> RecordBuilder<T> coApply(final DynamicOps<T> ops, final A input, final RecordBuilder<T> t) {
                return t;
            }
            
            @Override
            public String toString() {
                return "SetPartial[" + value;
            }
        });
    }
    
    public static <A> MapCodec<A> unit(final A defaultValue) {
        return unit(() -> defaultValue);
    }
    
    public static <A> MapCodec<A> unit(final Supplier<A> defaultValue) {
        return of(Encoder.empty(), (MapDecoder<A>)Decoder.unit((Supplier<A>)defaultValue));
    }
    
    private static class RecursiveMapCodec<A> extends MapCodec<A>
    {
        private final String name;
        private final Supplier<MapCodec<A>> wrapped;
        
        private RecursiveMapCodec(final String name, final Function<Codec<A>, MapCodec<A>> wrapped) {
            this.name = name;
            this.wrapped = (Supplier<MapCodec<A>>)Suppliers.memoize(() -> wrapped.apply(this.codec()));
        }
        
        @Override
        public <T> RecordBuilder<T> encode(final A input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
            return this.wrapped.get().encode(input, ops, prefix);
        }
        
        @Override
        public <T> DataResult<A> decode(final DynamicOps<T> ops, final MapLike<T> input) {
            return this.wrapped.get().decode(ops, input);
        }
        
        @Override
        public <T> Stream<T> keys(final DynamicOps<T> ops) {
            return this.wrapped.get().keys(ops);
        }
        
        @Override
        public String toString() {
            return "RecursiveMapCodec[" + this.name;
        }
    }
    
    record MapCodecCodec<A>(MapCodec<A> codec) implements Codec<A> {
        @Override
        public <T> DataResult<Pair<A, T>> decode(final DynamicOps<T> ops, final T input) {
            return this.codec.compressedDecode(ops, input).map(r -> Pair.of(r, input));
        }
        
        @Override
        public <T> DataResult<T> encode(final A input, final DynamicOps<T> ops, final T prefix) {
            return this.codec.encode(input, ops, (RecordBuilder<T>)this.codec.compressedBuilder((DynamicOps<T>)ops)).build(prefix);
        }
        
        @Override
        public String toString() {
            return this.codec.toString();
        }
    }
    
    private static class Dependent<O, E> extends MapCodec<O>
    {
        private final MapCodec<E> initialInstance;
        private final Function<O, Pair<E, MapCodec<E>>> splitter;
        private final MapCodec<O> codec;
        private final BiFunction<O, E, O> combiner;
        
        public Dependent(final MapCodec<O> codec, final MapCodec<E> initialInstance, final Function<O, Pair<E, MapCodec<E>>> splitter, final BiFunction<O, E, O> combiner) {
            this.initialInstance = initialInstance;
            this.splitter = splitter;
            this.codec = codec;
            this.combiner = combiner;
        }
        
        @Override
        public <T> Stream<T> keys(final DynamicOps<T> ops) {
            return Stream.concat((Stream<? extends T>)this.codec.keys((DynamicOps<? extends T>)ops), (Stream<? extends T>)this.initialInstance.keys((DynamicOps<? extends T>)ops));
        }
        
        @Override
        public <T> DataResult<O> decode(final DynamicOps<T> ops, final MapLike<T> input) {
            return this.codec.decode(ops, input).flatMap(base -> ((MapCodec)this.splitter.apply((O)base).getSecond()).decode(ops, input).map(e -> this.combiner.apply((O)base, (E)e)).setLifecycle(Lifecycle.experimental()));
        }
        
        @Override
        public <T> RecordBuilder<T> encode(final O input, final DynamicOps<T> ops, final RecordBuilder<T> prefix) {
            this.codec.encode(input, ops, prefix);
            final Pair<E, MapCodec<E>> e = this.splitter.apply(input);
            e.getSecond().encode(e.getFirst(), ops, prefix);
            return prefix.setLifecycle(Lifecycle.experimental());
        }
    }
    
    public interface ResultFunction<A>
    {
         <T> DataResult<A> apply(final DynamicOps<T> p0, final MapLike<T> p1, final DataResult<A> p2);
        
         <T> RecordBuilder<T> coApply(final DynamicOps<T> p0, final A p1, final RecordBuilder<T> p2);
    }
}
