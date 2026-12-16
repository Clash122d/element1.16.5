// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Function;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.optics.profunctors.Cocartesian;
import blib.com.mojang.datafixers.optics.profunctors.Cartesian;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.optics.profunctors.AffineP;
import blib.com.mojang.datafixers.kinds.App2;

public interface Affine<S, T, A, B> extends App2<Mu<A, B>, S, T>, Optic<AffineP.Mu, S, T, A, B>
{
    default <S, T, A, B> Affine<S, T, A, B> unbox(final App2<Mu<A, B>, S, T> box) {
        return (Affine)box;
    }
    
    Either<T, A> preview(final S p0);
    
    T set(final B p0, final S p1);
    
    default <P extends K2> FunctionType<App2<P, A, B>, App2<P, S, T>> eval(final App<? extends AffineP.Mu, P> proof) {
        final Cartesian<P, ? extends AffineP.Mu> cartesian = Cartesian.unbox(proof);
        final Cocartesian<P, ? extends AffineP.Mu> cocartesian = Cocartesian.unbox(proof);
        return (FunctionType<App2<P, A, B>, App2<P, S, T>>)(input -> cartesian.dimap(cocartesian.left(cartesian.rmap(cartesian.first(input), p -> this.set(p.getFirst(), p.getSecond()))), s -> this.preview(s).map((Function<? super T, ? extends Either<?, ?>>)Either::right, a -> Either.left(Pair.of(a, s))), Either::unwrap));
    }
    
    public static final class Mu<A, B> implements K2
    {
    }
    
    public static final class Instance<A2, B2> implements AffineP<Affine.Mu<A2, B2>, AffineP.Mu>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<Affine.Mu<A2, B2>, A, B>, App2<Affine.Mu<A2, B2>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<Affine.Mu<A2, B2>, A, B>, App2<Affine.Mu<A2, B2>, C, D>>)(affineBox -> Optics.affine(c -> Affine.unbox((App2<Affine.Mu<Object, Object>, Object, Object>)affineBox).preview(g.apply(c)).mapLeft((Function<? super Object, ?>)h), (b2, c) -> h.apply(Affine.unbox((App2<Affine.Mu<Object, Object>, Object, Object>)affineBox).set(b2, g.apply(c)))));
        }
        
        @Override
        public <A, B, C> App2<Affine.Mu<A2, B2>, Pair<A, C>, Pair<B, C>> first(final App2<Affine.Mu<A2, B2>, A, B> input) {
            final Affine<A, B, A2, B2> affine = Affine.unbox(input);
            return (App2<Affine.Mu<A2, B2>, Pair<A, C>, Pair<B, C>>)Optics.affine(pair -> affine.preview(pair.getFirst()).mapBoth(b -> Pair.of(b, pair.getSecond()), (Function<? super Object, ?>)Function.identity()), (b2, pair) -> Pair.of(affine.set(b2, pair.getFirst()), pair.getSecond()));
        }
        
        @Override
        public <A, B, C> App2<Affine.Mu<A2, B2>, Pair<C, A>, Pair<C, B>> second(final App2<Affine.Mu<A2, B2>, A, B> input) {
            final Affine<A, B, A2, B2> affine = Affine.unbox(input);
            return (App2<Affine.Mu<A2, B2>, Pair<C, A>, Pair<C, B>>)Optics.affine(pair -> affine.preview(pair.getSecond()).mapBoth(b -> Pair.of(pair.getFirst(), b), (Function<? super Object, ?>)Function.identity()), (b2, pair) -> Pair.of(pair.getFirst(), affine.set(b2, pair.getSecond())));
        }
        
        @Override
        public <A, B, C> App2<Affine.Mu<A2, B2>, Either<A, C>, Either<B, C>> left(final App2<Affine.Mu<A2, B2>, A, B> input) {
            final Affine<A, B, A2, B2> affine = Affine.unbox(input);
            return (App2<Affine.Mu<A2, B2>, Either<A, C>, Either<B, C>>)Optics.affine(either -> either.map(a -> affine.preview(a).mapLeft((Function<? super Object, ?>)Either::left), c -> Either.left(Either.right(c))), (b, either) -> either.map(l -> Either.left(affine.set(b, l)), Either::right));
        }
        
        @Override
        public <A, B, C> App2<Affine.Mu<A2, B2>, Either<C, A>, Either<C, B>> right(final App2<Affine.Mu<A2, B2>, A, B> input) {
            final Affine<A, B, A2, B2> affine = Affine.unbox(input);
            return (App2<Affine.Mu<A2, B2>, Either<C, A>, Either<C, B>>)Optics.affine(either -> either.map(c -> Either.left(Either.left(c)), a -> affine.preview(a).mapLeft((Function<? super Object, ? extends Either<Object, Object>>)Either::right)), (b, either) -> either.map(Either::left, r -> Either.right(affine.set(b, r))));
        }
    }
}
