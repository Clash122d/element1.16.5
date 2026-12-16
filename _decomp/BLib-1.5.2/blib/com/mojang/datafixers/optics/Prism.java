// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Function;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.optics.profunctors.Cocartesian;
import blib.com.mojang.datafixers.kinds.App2;

public interface Prism<S, T, A, B> extends App2<Mu<A, B>, S, T>, Optic<Cocartesian.Mu, S, T, A, B>
{
    default <S, T, A, B> Prism<S, T, A, B> unbox(final App2<Mu<A, B>, S, T> box) {
        return (Prism)box;
    }
    
    Either<T, A> match(final S p0);
    
    T build(final B p0);
    
    default <P extends K2> FunctionType<App2<P, A, B>, App2<P, S, T>> eval(final App<? extends Cocartesian.Mu, P> proof) {
        final Cocartesian<P, ? extends Cocartesian.Mu> cocartesian = Cocartesian.unbox(proof);
        return (FunctionType<App2<P, A, B>, App2<P, S, T>>)(input -> cocartesian.dimap(cocartesian.right(input), this::match, a -> a.map(Function.identity(), this::build)));
    }
    
    public static final class Mu<A, B> implements K2
    {
    }
    
    public static final class Instance<A2, B2> implements Cocartesian<Prism.Mu<A2, B2>, Cocartesian.Mu>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<Prism.Mu<A2, B2>, A, B>, App2<Prism.Mu<A2, B2>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<Prism.Mu<A2, B2>, A, B>, App2<Prism.Mu<A2, B2>, C, D>>)(prismBox -> Optics.prism(c -> Prism.unbox((App2<Prism.Mu<Object, Object>, Object, Object>)prismBox).match(g.apply(c)).mapLeft((Function<? super Object, ?>)h), b -> h.apply(Prism.unbox((App2<Prism.Mu<Object, Object>, Object, Object>)prismBox).build(b))));
        }
        
        @Override
        public <A, B, C> App2<Prism.Mu<A2, B2>, Either<A, C>, Either<B, C>> left(final App2<Prism.Mu<A2, B2>, A, B> input) {
            final Prism<A, B, A2, B2> prism = Prism.unbox(input);
            return (App2<Prism.Mu<A2, B2>, Either<A, C>, Either<B, C>>)Optics.prism(either -> either.map(a -> prism.match(a).mapLeft((Function<? super Object, ?>)Either::left), c -> Either.left(Either.right(c))), b -> Either.left(prism.build(b)));
        }
        
        @Override
        public <A, B, C> App2<Prism.Mu<A2, B2>, Either<C, A>, Either<C, B>> right(final App2<Prism.Mu<A2, B2>, A, B> input) {
            final Prism<A, B, A2, B2> prism = Prism.unbox(input);
            return (App2<Prism.Mu<A2, B2>, Either<C, A>, Either<C, B>>)Optics.prism(either -> either.map(c -> Either.left(Either.left(c)), a -> prism.match(a).mapLeft((Function<? super Object, ? extends Either<Object, Object>>)Either::right)), b -> Either.right(prism.build(b)));
        }
    }
}
