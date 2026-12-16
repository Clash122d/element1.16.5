// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.types.templates;

import java.util.Set;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.optics.Traversal;
import java.util.Arrays;
import blib.com.mojang.datafixers.optics.profunctors.TraversalP;
import blib.com.mojang.datafixers.optics.Affine;
import blib.com.mojang.datafixers.optics.profunctors.AffineP;
import blib.com.mojang.datafixers.optics.Optics;
import java.util.function.Supplier;
import blib.com.mojang.datafixers.optics.Optic;
import blib.com.mojang.datafixers.optics.Lens;
import blib.com.mojang.datafixers.kinds.K1;
import com.google.common.reflect.TypeToken;
import blib.com.mojang.datafixers.optics.profunctors.Cartesian;
import java.util.Collection;
import com.google.common.collect.Sets;
import java.util.stream.Collector;
import blib.com.mojang.datafixers.Typed;
import blib.com.mojang.serialization.MapCodec;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.Codec;
import blib.com.mojang.datafixers.types.families.RecursiveTypeFamily;
import blib.com.mojang.datafixers.TypedOptic;
import java.util.Optional;
import blib.com.mojang.datafixers.functions.PointFree;
import blib.com.mojang.datafixers.View;
import blib.com.mojang.serialization.DynamicOps;
import java.util.function.Function;
import blib.com.mojang.datafixers.functions.Functions;
import java.util.BitSet;
import blib.com.mojang.datafixers.TypeRewriteRule;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import com.google.common.base.Joiner;
import java.util.Objects;
import blib.com.mojang.datafixers.RewriteResult;
import java.util.function.IntFunction;
import blib.com.mojang.datafixers.util.Either;
import javax.annotation.Nullable;
import blib.com.mojang.datafixers.FamilyOptic;
import java.util.Iterator;
import blib.com.mojang.datafixers.DSL;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.function.ToIntFunction;
import com.google.common.collect.Maps;
import blib.com.mojang.datafixers.types.families.TypeFamily;
import blib.com.mojang.datafixers.util.Pair;
import java.util.Map;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import blib.com.mojang.datafixers.types.Type;

public final class TaggedChoice<K> implements TypeTemplate
{
    private final String name;
    private final Type<K> keyType;
    private final Object2ObjectMap<K, TypeTemplate> templates;
    private final Map<Pair<TypeFamily, Integer>, Type<?>> types;
    private final int size;
    
    public TaggedChoice(final String name, final Type<K> keyType, final Object2ObjectMap<K, TypeTemplate> templates) {
        this.types = Maps.newConcurrentMap();
        this.name = name;
        this.keyType = keyType;
        this.templates = templates;
        this.size = templates.values().stream().mapToInt(TypeTemplate::size).max().orElse(0);
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public TypeFamily apply(final TypeFamily family) {
        return index -> this.types.computeIfAbsent(Pair.of(family, index), key -> {
            final Object2ObjectMap<K, Type<?>> types = (Object2ObjectMap<K, Type<?>>)new Object2ObjectOpenHashMap(this.templates.size());
            Object2ObjectMaps.fastIterable((Object2ObjectMap)this.templates).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<K, TypeTemplate> entry = (Map.Entry<K, TypeTemplate>)iterator.next();
                types.put((Object)entry.getKey(), (Object)entry.getValue().apply(key.getFirst()).apply(key.getSecond()));
            }
            return DSL.taggedChoiceType(this.name, this.keyType, (Map<K, ? extends Type<?>>)types);
        });
    }
    
    @Override
    public <A, B> FamilyOptic<A, B> applyO(final FamilyOptic<A, B> input, final Type<A> aType, final Type<B> bType) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <A, B> Either<TypeTemplate, Type.FieldNotFoundException> findFieldOrType(final int index, @Nullable final String name, final Type<A> type, final Type<B> resultType) {
        return Either.right(new Type.FieldNotFoundException("Not implemented"));
    }
    
    @Override
    public IntFunction<RewriteResult<?, ?>> hmap(final TypeFamily family, final IntFunction<RewriteResult<?, ?>> function) {
        return (IntFunction<RewriteResult<?, ?>>)(index -> {
            RewriteResult<Pair<K, ?>, Pair<K, ?>> result = RewriteResult.nop((Type<Pair<K, ?>>)(TaggedChoiceType)this.apply(family).apply(index));
            this.templates.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<K, TypeTemplate> entry = (Map.Entry<K, TypeTemplate>)iterator.next();
                final RewriteResult<?, ?> elementResult = entry.getValue().hmap(family, function).apply(index);
                result = TaggedChoiceType.elementResult(entry.getKey(), (TaggedChoiceType)result.view().newType(), elementResult).compose(result);
            }
            return result;
        });
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaggedChoice)) {
            return false;
        }
        final TaggedChoice<?> other = (TaggedChoice<?>)obj;
        return Objects.equals(this.name, other.name) && Objects.equals(this.keyType, other.keyType) && Objects.equals(this.templates, other.templates);
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = 31 * result + this.keyType.hashCode();
        result = 31 * result + this.templates.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "TaggedChoice[" + this.name + ", " + Joiner.on(", ").withKeyValueSeparator(" -> ").join((Map)this.templates);
    }
    
    public static final class TaggedChoiceType<K> extends Type<Pair<K, ?>>
    {
        private final String name;
        private final Type<K> keyType;
        protected final Object2ObjectMap<K, Type<?>> types;
        private final int hashCode;
        
        public TaggedChoiceType(final String name, final Type<K> keyType, final Object2ObjectMap<K, Type<?>> types) {
            this.name = name;
            this.keyType = keyType;
            this.types = types;
            this.hashCode = Objects.hash(name, keyType, types);
        }
        
        @Override
        public RewriteResult<Pair<K, ?>, ?> all(final TypeRewriteRule rule, final boolean recurse, final boolean checkIndex) {
            final Object2ObjectMap<K, RewriteResult<?, ?>> results = (Object2ObjectMap<K, RewriteResult<?, ?>>)new Object2ObjectOpenHashMap(this.types.size());
            for (final Map.Entry<K, Type<?>> entry : Object2ObjectMaps.fastIterable((Object2ObjectMap)this.types)) {
                final Optional<? extends RewriteResult<?, ?>> result = rule.rewrite(entry.getValue());
                if (result.isPresent() && !((RewriteResult)result.get()).view().isNop()) {
                    results.put((Object)entry.getKey(), (Object)result.get());
                }
            }
            if (results.isEmpty()) {
                return (RewriteResult<Pair<K, ?>, ?>)RewriteResult.nop(this);
            }
            if (results.size() == 1) {
                final Map.Entry<K, ? extends RewriteResult<?, ?>> entry2 = (Map.Entry<K, ? extends RewriteResult<?, ?>>)results.entrySet().iterator().next();
                return elementResult(entry2.getKey(), this, (RewriteResult<Object, Object>)entry2.getValue());
            }
            final Object2ObjectMap<K, Type<?>> newTypes = (Object2ObjectMap<K, Type<?>>)new Object2ObjectOpenHashMap((Object2ObjectMap)this.types);
            final BitSet recData = new BitSet();
            for (final Map.Entry<K, ? extends RewriteResult<?, ?>> entry3 : Object2ObjectMaps.fastIterable((Object2ObjectMap)results)) {
                newTypes.put((Object)entry3.getKey(), (Object)((RewriteResult)entry3.getValue()).view().newType());
                recData.or(((RewriteResult)entry3.getValue()).recData());
            }
            return RewriteResult.create((View<Pair<K, ?>, ?>)View.create((PointFree<Function<A, B>>)Functions.fun("TaggedChoiceTypeRewriteResult " + results.size(), (Function<DynamicOps<?>, Function<A, B>>)new RewriteFunc((Map<Object, ? extends RewriteResult<?, ?>>)results), (Type<A>)this, (Type<B>)DSL.taggedChoiceType(this.name, this.keyType, (Map<K, ? extends Type<?>>)newTypes))), recData);
        }
        
        public static <K, FT, FR> RewriteResult<Pair<K, ?>, Pair<K, ?>> elementResult(final K key, final TaggedChoiceType<K> type, final RewriteResult<FT, FR> result) {
            return Type.opticView(type, result, (TypedOptic<Pair<K, ?>, Pair<K, ?>, FT, FR>)TypedOptic.tagged(type, key, (Type<A>)result.view().type(), (Type<B>)result.view().newType()));
        }
        
        @Override
        public Optional<RewriteResult<Pair<K, ?>, ?>> one(final TypeRewriteRule rule) {
            for (final Map.Entry<K, Type<?>> entry : this.types.entrySet()) {
                final Optional<? extends RewriteResult<?, ?>> elementResult = rule.rewrite(entry.getValue());
                if (elementResult.isPresent()) {
                    return (Optional<RewriteResult<Pair<K, ?>, ?>>)Optional.of(elementResult(entry.getKey(), this, (RewriteResult<Object, Object>)elementResult.get()));
                }
            }
            return Optional.empty();
        }
        
        @Override
        public Type<?> updateMu(final RecursiveTypeFamily newFamily) {
            final Object2ObjectMap<K, Type<?>> newTypes = (Object2ObjectMap<K, Type<?>>)new Object2ObjectOpenHashMap(this.types.size());
            for (final Object2ObjectMap.Entry<K, Type<?>> entry : Object2ObjectMaps.fastIterable((Object2ObjectMap)this.types)) {
                newTypes.put(entry.getKey(), (Object)((Type)entry.getValue()).updateMu(newFamily));
            }
            return DSL.taggedChoiceType(this.name, this.keyType, (Map<K, ? extends Type<?>>)newTypes);
        }
        
        @Override
        public TypeTemplate buildTemplate() {
            final Object2ObjectMap<K, TypeTemplate> templates = (Object2ObjectMap<K, TypeTemplate>)new Object2ObjectOpenHashMap(this.types.size());
            for (final Object2ObjectMap.Entry<K, Type<?>> entry : Object2ObjectMaps.fastIterable((Object2ObjectMap)this.types)) {
                templates.put(entry.getKey(), (Object)((Type)entry.getValue()).template());
            }
            return DSL.taggedChoice(this.name, this.keyType, (Map<K, TypeTemplate>)templates);
        }
        
        @Override
        protected Codec<Pair<K, ?>> buildCodec() {
            return this.keyType.codec().partialDispatch(this.name, pair -> DataResult.success(pair.getFirst()), key -> this.getMapCodec(key).map(codec -> asEntryPair(key, (MapCodec<Object>)codec)));
        }
        
        private static <K, V> MapCodec<Pair<K, V>> asEntryPair(final K key, final MapCodec<V> valueCodec) {
            return valueCodec.xmap(value -> Pair.of(key, value), (Function<? super Pair<K, V>, ? extends V>)Pair::getSecond);
        }
        
        private DataResult<? extends MapCodec<?>> getMapCodec(final K key) {
            return Optional.ofNullable(this.types.get((Object)key)).map(type -> DataResult.success(MapCodec.assumeMapUnsafe(type.codec()))).orElseGet(() -> DataResult.error(() -> "Unsupported key: " + key));
        }
        
        @Override
        public Optional<Type<?>> findFieldTypeOpt(final String name) {
            return this.types.values().stream().map(t -> t.findFieldTypeOpt(name)).filter(Optional::isPresent).findFirst().flatMap((Function<? super Object, ? extends Optional<? extends Type<?>>>)Function.identity());
        }
        
        @Override
        public Optional<Pair<K, ?>> point(final DynamicOps<?> ops) {
            return this.types.entrySet().stream().map(e -> e.getValue().point(ops).map(value -> Pair.of(e.getKey(), value))).filter(Optional::isPresent).findFirst().flatMap((Function<? super Object, ? extends Optional<?>>)Function.identity()).map(p -> p);
        }
        
        public Optional<Typed<Pair<K, ?>>> point(final DynamicOps<?> ops, final K key, final Object value) {
            if (!this.types.containsKey((Object)key)) {
                return Optional.empty();
            }
            return Optional.of(new Typed<Pair<K, ?>>(this, ops, Pair.of(key, value)));
        }
        
        @Override
        public <FT, FR> Either<TypedOptic<Pair<K, ?>, ?, FT, FR>, FieldNotFoundException> findTypeInChildren(final Type<FT> type, final Type<FR> resultType, final TypeMatcher<FT, FR> matcher, final boolean recurse) {
            final Map<K, ? extends TypedOptic<?, ?, FT, FR>> optics = this.types.entrySet().stream().map(e -> Pair.of(e.getKey(), e.getValue().findType(type, resultType, matcher, recurse))).filter(e -> e.getSecond().left().isPresent()).map(e -> e.mapSecond(o -> o.left().get())).collect((Collector<? super Object, ?, Map<K, ? extends TypedOptic<?, ?, FT, FR>>>)Pair.toMap());
            if (optics.isEmpty()) {
                return Either.right(new FieldNotFoundException("Not found in any choices"));
            }
            if (optics.size() == 1) {
                final Map.Entry<K, ? extends TypedOptic<?, ?, FT, FR>> entry = optics.entrySet().iterator().next();
                return (Either<TypedOptic<Pair<K, ?>, ?, FT, FR>, FieldNotFoundException>)Either.left(this.cap(this, entry.getKey(), (TypedOptic<Object, Object, FT, FR>)entry.getValue()));
            }
            final Set<TypeToken<? extends K1>> bounds = Sets.newHashSet();
            optics.values().forEach(o -> bounds.addAll(o.bounds()));
            TypeToken<? extends K1> bound;
            Optic<?, Pair<K, ?>, Pair<K, ?>, FT, FR> optic;
            if (TypedOptic.instanceOf(bounds, Cartesian.Mu.TYPE_TOKEN) && optics.size() == this.types.size()) {
                bound = Cartesian.Mu.TYPE_TOKEN;
                optic = new Lens<Pair<K, ?>, Pair<K, ?>, FT, FR>() {
                    @Override
                    public FT view(final Pair<K, ?> s) {
                        final TypedOptic<?, ?, FT, FR> optic = optics.get(s.getFirst());
                        return this.capView(s, optic);
                    }
                    
                    private <S, T> FT capView(final Pair<K, ?> s, final TypedOptic<S, T, FT, FR> optic) {
                        return Optics.toLens((Optic<? super Cartesian.Mu, Object, Object, FT, Object>)optic.upCast(Cartesian.Mu.TYPE_TOKEN).orElseThrow((Supplier<? extends Throwable>)IllegalArgumentException::new)).view(s.getSecond());
                    }
                    
                    @Override
                    public Pair<K, ?> update(final FR b, final Pair<K, ?> s) {
                        final TypedOptic<?, ?, FT, FR> optic = optics.get(s.getFirst());
                        return this.capUpdate(b, s, optic);
                    }
                    
                    private <S, T> Pair<K, ?> capUpdate(final FR b, final Pair<K, ?> s, final TypedOptic<S, T, FT, FR> optic) {
                        return Pair.of(s.getFirst(), (Object)Optics.toLens((Optic<? super Cartesian.Mu, Object, S, Object, FR>)optic.upCast(Cartesian.Mu.TYPE_TOKEN).orElseThrow((Supplier<? extends Throwable>)IllegalArgumentException::new)).update(b, s.getSecond()));
                    }
                };
            }
            else if (TypedOptic.instanceOf(bounds, AffineP.Mu.TYPE_TOKEN)) {
                bound = AffineP.Mu.TYPE_TOKEN;
                optic = new Affine<Pair<K, ?>, Pair<K, ?>, FT, FR>() {
                    @Override
                    public Either<Pair<K, ?>, FT> preview(final Pair<K, ?> s) {
                        if (!optics.containsKey(s.getFirst())) {
                            return Either.left(s);
                        }
                        final TypedOptic<?, ?, FT, FR> optic = optics.get(s.getFirst());
                        return this.capPreview(s, optic);
                    }
                    
                    private <S, T> Either<Pair<K, ?>, FT> capPreview(final Pair<K, ?> s, final TypedOptic<S, T, FT, FR> optic) {
                        return Optics.toAffine((Optic<? super AffineP.Mu, Object, Object, FT, Object>)optic.upCast(AffineP.Mu.TYPE_TOKEN).orElseThrow((Supplier<? extends Throwable>)IllegalArgumentException::new)).preview(s.getSecond()).mapLeft(t -> Pair.of(s.getFirst(), t));
                    }
                    
                    @Override
                    public Pair<K, ?> set(final FR b, final Pair<K, ?> s) {
                        if (!optics.containsKey(s.getFirst())) {
                            return s;
                        }
                        final TypedOptic<?, ?, FT, FR> optic = optics.get(s.getFirst());
                        return this.capSet(b, s, optic);
                    }
                    
                    private <S, T> Pair<K, ?> capSet(final FR b, final Pair<K, ?> s, final TypedOptic<S, T, FT, FR> optic) {
                        return Pair.of(s.getFirst(), (Object)Optics.toAffine((Optic<? super AffineP.Mu, Object, S, Object, FR>)optic.upCast(AffineP.Mu.TYPE_TOKEN).orElseThrow((Supplier<? extends Throwable>)IllegalArgumentException::new)).set(b, s.getSecond()));
                    }
                };
            }
            else {
                if (!TypedOptic.instanceOf(bounds, TraversalP.Mu.TYPE_TOKEN)) {
                    throw new IllegalStateException("Could not merge TaggedChoiceType optics, unknown bound: " + Arrays.toString(bounds.toArray()));
                }
                bound = TraversalP.Mu.TYPE_TOKEN;
                optic = new Traversal<Pair<K, ?>, Pair<K, ?>, FT, FR>() {
                    @Override
                    public <F extends K1> FunctionType<Pair<K, ?>, App<F, Pair<K, ?>>> wander(final Applicative<F, ?> applicative, final FunctionType<FT, App<F, FR>> input) {
                        return (FunctionType<Pair<K, ?>, App<F, Pair<K, ?>>>)(pair -> {
                            final Object val$optics = optics;
                            if (!optics.containsKey(pair.getFirst())) {
                                return applicative.point(pair);
                            }
                            else {
                                final TypedOptic<?, ?, FT, FR> optic = optics.get(pair.getFirst());
                                return (App<K1, Pair>)this.capTraversal(applicative, (FunctionType<FT, App<K1, FR>>)input, pair, optic);
                            }
                        });
                    }
                    
                    private <S, T, F extends K1> App<F, Pair<K, ?>> capTraversal(final Applicative<F, ?> applicative, final FunctionType<FT, App<F, FR>> input, final Pair<K, ?> pair, final TypedOptic<S, T, FT, FR> optic) {
                        final Traversal<S, T, FT, FR> traversal = Optics.toTraversal(optic.upCast(TraversalP.Mu.TYPE_TOKEN).orElseThrow((Supplier<? extends Throwable>)IllegalArgumentException::new));
                        return applicative.ap(value -> Pair.of(pair.getFirst(), value), traversal.wander(applicative, input).apply(pair.getSecond()));
                    }
                };
            }
            final Object2ObjectMap<K, Type<?>> newTypes = (Object2ObjectMap<K, Type<?>>)new Object2ObjectOpenHashMap((Object2ObjectMap)this.types);
            for (final Object2ObjectMap.Entry<K, Type<?>> entry2 : Object2ObjectMaps.fastIterable((Object2ObjectMap)newTypes)) {
                final TypedOptic<?, ?, FT, FR> typeOptic = (TypedOptic<?, ?, FT, FR>)optics.get(entry2.getKey());
                if (typeOptic != null) {
                    entry2.setValue((Object)typeOptic.tType());
                }
            }
            return Either.left((TypedOptic<Pair<K, ?>, ?, FT, FR>)new TypedOptic<Pair<K, ?>, Object, FT, FR>(bound, this, DSL.taggedChoiceType(this.name, this.keyType, (Map<K, ? extends Type<?>>)newTypes), type, resultType, optic));
        }
        
        private <S, T, FT, FR> TypedOptic<Pair<K, ?>, Pair<K, ?>, FT, FR> cap(final TaggedChoiceType<K> choiceType, final K key, final TypedOptic<S, T, FT, FR> optic) {
            return TypedOptic.tagged(choiceType, key, optic.sType(), optic.tType()).compose(optic);
        }
        
        @Override
        public Optional<TaggedChoiceType<?>> findChoiceType(final String name, final int index) {
            if (Objects.equals(name, this.name)) {
                return (Optional<TaggedChoiceType<?>>)Optional.of(this);
            }
            return Optional.empty();
        }
        
        @Override
        public Optional<Type<?>> findCheckedType(final int index) {
            return this.types.values().stream().map(type -> type.findCheckedType(index)).filter(Optional::isPresent).findFirst().flatMap((Function<? super Object, ? extends Optional<? extends Type<?>>>)Function.identity());
        }
        
        @Override
        public boolean equals(final Object obj, final boolean ignoreRecursionPoints, final boolean checkIndex) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaggedChoiceType)) {
                return false;
            }
            final TaggedChoiceType<?> other = (TaggedChoiceType<?>)obj;
            if (!Objects.equals(this.name, other.name)) {
                return false;
            }
            if (!this.keyType.equals(other.keyType, ignoreRecursionPoints, checkIndex)) {
                return false;
            }
            if (this.types.size() != other.types.size()) {
                return false;
            }
            for (final Map.Entry<K, Type<?>> entry : this.types.entrySet()) {
                if (!entry.getValue().equals(other.types.get((Object)entry.getKey()), ignoreRecursionPoints, checkIndex)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
        
        @Override
        public String toString() {
            return "TaggedChoiceType[" + this.name + ", " + Joiner.on(", \n").withKeyValueSeparator(" -> ").join((Map)this.types) + "]\n";
        }
        
        public String getName() {
            return this.name;
        }
        
        public Type<K> getKeyType() {
            return this.keyType;
        }
        
        public boolean hasType(final K key) {
            return this.types.containsKey((Object)key);
        }
        
        public Map<K, Type<?>> types() {
            return (Map<K, Type<?>>)this.types;
        }
        
        private static final class RewriteFunc<K> implements Function<DynamicOps<?>, Function<Pair<K, ?>, Pair<K, ?>>>
        {
            private final Map<K, ? extends RewriteResult<?, ?>> results;
            
            public RewriteFunc(final Map<K, ? extends RewriteResult<?, ?>> results) {
                this.results = results;
            }
            
            @Override
            public FunctionType<Pair<K, ?>, Pair<K, ?>> apply(final DynamicOps<?> ops) {
                return (FunctionType<Pair<K, ?>, Pair<K, ?>>)(input -> {
                    final RewriteResult<?, ?> result = (RewriteResult<?, ?>)this.results.get(input.getFirst());
                    if (result == null) {
                        return input;
                    }
                    else {
                        return this.capRuleApply(ops, input, result);
                    }
                });
            }
            
            private <A, B> Pair<K, B> capRuleApply(final DynamicOps<?> ops, final Pair<K, ?> input, final RewriteResult<A, B> result) {
                return input.mapSecond(v -> result.view().function().evalCached().apply(ops).apply(v));
            }
            
            @Override
            public boolean equals(final Object o) {
                if (this == o) {
                    return true;
                }
                if (o == null || this.getClass() != o.getClass()) {
                    return false;
                }
                final RewriteFunc<?> that = (RewriteFunc<?>)o;
                return Objects.equals(this.results, that.results);
            }
            
            @Override
            public int hashCode() {
                return this.results.hashCode();
            }
        }
    }
}
