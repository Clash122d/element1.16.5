// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers;

import java.util.function.Function;
import java.util.ArrayList;
import java.util.Map;
import com.google.common.collect.Maps;
import java.util.Objects;
import blib.com.mojang.datafixers.optics.InjTagged;
import blib.com.mojang.datafixers.types.templates.TaggedChoice;
import blib.com.mojang.datafixers.optics.profunctors.TraversalP;
import blib.com.mojang.datafixers.optics.profunctors.Cocartesian;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.optics.profunctors.Cartesian;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.optics.Optics;
import blib.com.mojang.datafixers.optics.profunctors.Profunctor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.Optional;
import com.google.common.collect.ImmutableList;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import com.google.common.collect.ImmutableSet;
import blib.com.mojang.datafixers.optics.Optic;
import blib.com.mojang.datafixers.types.Type;
import java.util.List;
import blib.com.mojang.datafixers.kinds.K1;
import com.google.common.reflect.TypeToken;
import java.util.Set;

record TypedOptic<S, T, A, B>(Set<TypeToken<? extends K1>> bounds, List<? extends Element<?, ?, ?, ?>> elements) {
    public TypedOptic(final TypeToken<? extends K1> proofBound, final Type<S> sType, final Type<T> tType, final Type<A> aType, final Type<B> bType, final Optic<?, S, T, A, B> optic) {
        this((Set)ImmutableSet.of((Object)proofBound), sType, tType, aType, bType, optic);
    }
    
    public TypedOptic(final Set<TypeToken<? extends K1>> proofBounds, final Type<S> sType, final Type<T> tType, final Type<A> aType, final Type<B> bType, final Optic<?, S, T, A, B> optic) {
        this(proofBounds, List.of(new Element(sType, tType, aType, bType, optic)));
    }
    
    public <P extends K2, Proof2 extends K1> App2<P, S, T> apply(final TypeToken<Proof2> token, final App<Proof2, P> proof, final App2<P, A, B> argument) {
        return this.upCast(token).orElseThrow(() -> new IllegalArgumentException("Couldn't upcast")).eval(proof).apply(argument);
    }
    
    public Optic<?, S, T, ?, ?> outermost() {
        return this.outermostElement().optic();
    }
    
    public Optic<?, ?, ?, A, B> innermost() {
        return this.innermostElement().optic();
    }
    
    private Element<S, T, ?, ?> outermostElement() {
        return (Element)this.elements.get(0);
    }
    
    private Element<?, ?, A, B> innermostElement() {
        return (Element)this.elements.get(this.elements.size() - 1);
    }
    
    public Type<S> sType() {
        return this.outermostElement().sType();
    }
    
    public Type<T> tType() {
        return this.outermostElement().tType();
    }
    
    public Type<A> aType() {
        return this.innermostElement().aType();
    }
    
    public Type<B> bType() {
        return this.innermostElement().bType();
    }
    
    public <A1, B1> TypedOptic<S, T, A1, B1> compose(final TypedOptic<A, B, A1, B1> other) {
        final ImmutableSet.Builder<TypeToken<? extends K1>> proof = (ImmutableSet.Builder<TypeToken<? extends K1>>)ImmutableSet.builder();
        proof.addAll((Iterable)this.bounds);
        proof.addAll((Iterable)other.bounds);
        final ImmutableList.Builder<Element<?, ?, ?, ?>> elements = (ImmutableList.Builder<Element<?, ?, ?, ?>>)ImmutableList.builderWithExpectedSize(this.elements().size() + other.elements().size());
        elements.addAll((Iterable)this.elements());
        elements.addAll((Iterable)other.elements());
        return new TypedOptic<S, T, A1, B1>((Set<TypeToken<? extends K1>>)proof.build(), (List<? extends Element<?, ?, ?, ?>>)elements.build());
    }
    
    public <Proof2 extends K1> Optional<Optic<? super Proof2, S, T, A, B>> upCast(final TypeToken<Proof2> proof) {
        if (!instanceOf(this.bounds, proof)) {
            return Optional.empty();
        }
        if (this.elements.size() == 1) {
            return (Optional<Optic<? super Proof2, S, T, A, B>>)Optional.of(((Element)this.elements.get(0)).optic());
        }
        final List<Optic<? super Proof2, ?, ?, ?, ?>> optics = this.elements.stream().map(e -> e.optic()).collect((Collector<? super Object, ?, List<Optic<? super Proof2, ?, ?, ?, ?>>>)Collectors.toList());
        return (Optional<Optic<? super Proof2, S, T, A, B>>)Optional.of(new Optic.CompositionOptic(optics));
    }
    
    public static <Proof2 extends K1> boolean instanceOf(final Collection<TypeToken<? extends K1>> bounds, final TypeToken<Proof2> proof) {
        return bounds.stream().allMatch(bound -> bound.isSupertypeOf(proof));
    }
    
    public static <S, T> TypedOptic<S, T, S, T> adapter(final Type<S> sType, final Type<T> tType) {
        return new TypedOptic<S, T, S, T>(Profunctor.Mu.TYPE_TOKEN, sType, tType, sType, tType, (Optic<?, S, T, S, T>)Optics.id());
    }
    
    public static <F, G, F2> TypedOptic<Pair<F, G>, Pair<F2, G>, F, F2> proj1(final Type<F> fType, final Type<G> gType, final Type<F2> newType) {
        return new TypedOptic<Pair<F, G>, Pair<F2, G>, F, F2>(Cartesian.Mu.TYPE_TOKEN, DSL.and(fType, gType), DSL.and(newType, gType), fType, newType, (Optic<?, Pair<F, G>, Pair<F2, G>, F, F2>)Optics.proj1());
    }
    
    public static <F, G, G2> TypedOptic<Pair<F, G>, Pair<F, G2>, G, G2> proj2(final Type<F> fType, final Type<G> gType, final Type<G2> newType) {
        return new TypedOptic<Pair<F, G>, Pair<F, G2>, G, G2>(Cartesian.Mu.TYPE_TOKEN, DSL.and(fType, gType), DSL.and(fType, newType), gType, newType, (Optic<?, Pair<F, G>, Pair<F, G2>, G, G2>)Optics.proj2());
    }
    
    public static <F, G, F2> TypedOptic<Either<F, G>, Either<F2, G>, F, F2> inj1(final Type<F> fType, final Type<G> gType, final Type<F2> newType) {
        return new TypedOptic<Either<F, G>, Either<F2, G>, F, F2>(Cocartesian.Mu.TYPE_TOKEN, DSL.or(fType, gType), DSL.or(newType, gType), fType, newType, (Optic<?, Either<F, G>, Either<F2, G>, F, F2>)Optics.inj1());
    }
    
    public static <F, G, G2> TypedOptic<Either<F, G>, Either<F, G2>, G, G2> inj2(final Type<F> fType, final Type<G> gType, final Type<G2> newType) {
        return new TypedOptic<Either<F, G>, Either<F, G2>, G, G2>(Cocartesian.Mu.TYPE_TOKEN, DSL.or(fType, gType), DSL.or(fType, newType), gType, newType, (Optic<?, Either<F, G>, Either<F, G2>, G, G2>)Optics.inj2());
    }
    
    public static <K, V, K2> TypedOptic<List<Pair<K, V>>, List<Pair<K2, V>>, K, K2> compoundListKeys(final Type<K> aType, final Type<K2> bType, final Type<V> valueType) {
        return new TypedOptic<List<Pair<K, V>>, List<Pair<K2, V>>, A, B>(TraversalP.Mu.TYPE_TOKEN, (Type<List<Pair<K, V>>>)DSL.compoundList(aType, valueType), (Type<List<Pair<K2, V>>>)DSL.compoundList(bType, valueType), (Type<A>)DSL.and(aType, valueType), (Type<B>)DSL.and(bType, valueType), (Optic<?, List<Pair<K, V>>, List<Pair<K2, V>>, A, B>)Optics.listTraversal()).compose((TypedOptic<A, B, K, K2>)new TypedOptic(TraversalP.Mu.TYPE_TOKEN, (Type<Object>)DSL.and(aType, valueType), (Type<Object>)DSL.and(bType, valueType), (Type<Object>)aType, (Type<Object>)bType, (Optic<?, Object, Object, Object, Object>)Optics.proj1()));
    }
    
    public static <K, V, V2> TypedOptic<List<Pair<K, V>>, List<Pair<K, V2>>, V, V2> compoundListElements(final Type<K> keyType, final Type<V> aType, final Type<V2> bType) {
        return new TypedOptic<List<Pair<K, V>>, List<Pair<K, V2>>, A, B>(TraversalP.Mu.TYPE_TOKEN, (Type<List<Pair<K, V>>>)DSL.compoundList(keyType, aType), (Type<List<Pair<K, V2>>>)DSL.compoundList(keyType, bType), (Type<A>)DSL.and(keyType, aType), (Type<B>)DSL.and(keyType, bType), (Optic<?, List<Pair<K, V>>, List<Pair<K, V2>>, A, B>)Optics.listTraversal()).compose((TypedOptic<A, B, V, V2>)new TypedOptic(TraversalP.Mu.TYPE_TOKEN, (Type<Object>)DSL.and(keyType, aType), (Type<Object>)DSL.and(keyType, bType), (Type<Object>)aType, (Type<Object>)bType, (Optic<?, Object, Object, Object, Object>)Optics.proj2()));
    }
    
    public static <A, B> TypedOptic<List<A>, List<B>, A, B> list(final Type<A> aType, final Type<B> bType) {
        return new TypedOptic<List<A>, List<B>, A, B>(TraversalP.Mu.TYPE_TOKEN, (Type<List<A>>)DSL.list(aType), (Type<List<B>>)DSL.list(bType), aType, bType, (Optic<?, List<A>, List<B>, A, B>)Optics.listTraversal());
    }
    
    public static <K, A, B> TypedOptic<Pair<K, ?>, Pair<K, ?>, A, B> tagged(final TaggedChoice.TaggedChoiceType<K> sType, final K key, final Type<A> aType, final Type<B> bType) {
        return new TypedOptic<Pair<K, ?>, Pair<K, ?>, A, B>(Cocartesian.Mu.TYPE_TOKEN, (Type<Pair<K, ?>>)sType, replaceTagged(sType, key, aType, bType), aType, bType, new InjTagged<K, A, B>(key));
    }
    
    private static <K, A, B> Type<Pair<K, ?>> replaceTagged(final TaggedChoice.TaggedChoiceType<K> sType, final K key, final Type<A> aType, final Type<B> bType) {
        if (Objects.equals(aType, bType)) {
            return (Type<Pair<K, ?>>)sType;
        }
        if (!Objects.equals(sType.types().get(key), aType)) {
            throw new IllegalArgumentException("Focused type doesn't match.");
        }
        final Map<K, Type<?>> newTypes = Maps.newHashMap((Map)sType.types());
        newTypes.put(key, bType);
        return DSL.taggedChoiceType(sType.getName(), sType.getKeyType(), newTypes);
    }
    
    public TypedOptic<S, T, A, B> castOuter(final Type<S> sType, final Type<T> tType) {
        return this.castOuterUnchecked(sType, tType);
    }
    
    public <S2, T2> TypedOptic<S2, T2, A, B> castOuterUnchecked(final Type<S2> sType, final Type<T2> tType) {
        final List<Element<?, ?, ?, ?>> newElements = new ArrayList<Element<?, ?, ?, ?>>(this.elements);
        newElements.set(0, newElements.get(0).castOuterUnchecked(sType, tType));
        return new TypedOptic<S2, T2, A, B>(this.bounds, newElements);
    }
    
    @Override
    public String toString() {
        return "(" + (String)this.elements.stream().map((Function<? super Object, ?>)Object::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(" \u25e6 "));
    }
    
    record Element<S, T, A, B>(Type<S> sType, Type<T> tType, Type<A> aType, Type<B> bType, Optic<?, S, T, A, B> optic) {
        public <S2, T2> Element<S2, T2, A, B> castOuterUnchecked(final Type<S2> sType, final Type<T2> tType) {
            return new Element<S2, T2, A, B>(sType, tType, this.aType, this.bType, (Optic<?, S2, T2, A, B>)this.optic);
        }
        
        @Override
        public String toString() {
            return this.optic.toString();
        }
    }
}
