// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.AffineP;
import blib.com.mojang.datafixers.kinds.K2;
import java.util.function.BiFunction;
import java.util.function.Function;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.kinds.App2;

public interface ReForgetC<R, A, B> extends App2<Mu<R>, A, B>
{
    default <R, A, B> ReForgetC<R, A, B> unbox(final App2<Mu<R>, A, B> box) {
        return (ReForgetC)box;
    }
    
    Either<Function<R, B>, BiFunction<A, R, B>> impl();
    
    default B run(final A a, final R r) {
        return this.impl().map(f -> f.apply(r), f -> f.apply(a, r));
    }
    
    public static final class Mu<R> implements K2
    {
    }
    
    public static final class Instance<R> implements AffineP<ReForgetC.Mu<R>, Mu<R>>, App<Mu<R>, ReForgetC.Mu<R>>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<ReForgetC.Mu<R>, A, B>, App2<ReForgetC.Mu<R>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<ReForgetC.Mu<R>, A, B>, App2<ReForgetC.Mu<R>, C, D>>)(input -> Optics.reForgetC("dimap", ReForgetC.unbox((App2<ReForgetC.Mu<Object>, Object, Object>)input).impl().map(f -> Either.left(r -> h.apply(f.apply(r))), f -> Either.right((c, r) -> h.apply(f.apply(g.apply(c), r))))));
        }
        
        @Override
        public <A, B, C> App2<ReForgetC.Mu<R>, Pair<A, C>, Pair<B, C>> first(final App2<ReForgetC.Mu<R>, A, B> input) {
            return (App2<ReForgetC.Mu<R>, Pair<A, C>, Pair<B, C>>)Optics.reForgetC("first", ReForgetC.unbox(input).impl().map(f -> Either.right((p, r) -> Pair.of(f.apply(r), p.getSecond())), f -> Either.right((p, r) -> Pair.of(f.apply(p.getFirst(), r), p.getSecond()))));
        }
        
        @Override
        public <A, B, C> App2<ReForgetC.Mu<R>, Pair<C, A>, Pair<C, B>> second(final App2<ReForgetC.Mu<R>, A, B> input) {
            return (App2<ReForgetC.Mu<R>, Pair<C, A>, Pair<C, B>>)Optics.reForgetC("second", ReForgetC.unbox(input).impl().map(f -> Either.right((p, r) -> Pair.of(p.getFirst(), f.apply(r))), f -> Either.right((p, r) -> Pair.of(p.getFirst(), f.apply(p.getSecond(), r)))));
        }
        
        @Override
        public <A, B, C> App2<ReForgetC.Mu<R>, Either<A, C>, Either<B, C>> left(final App2<ReForgetC.Mu<R>, A, B> input) {
            return (App2<ReForgetC.Mu<R>, Either<A, C>, Either<B, C>>)Optics.reForgetC("left", ReForgetC.unbox(input).impl().map(f -> Either.left(r -> Either.left(f.apply(r))), f -> Either.right((p, r) -> p.mapLeft(a -> f.apply(a, r)))));
        }
        
        @Override
        public <A, B, C> App2<ReForgetC.Mu<R>, Either<C, A>, Either<C, B>> right(final App2<ReForgetC.Mu<R>, A, B> input) {
            return (App2<ReForgetC.Mu<R>, Either<C, A>, Either<C, B>>)Optics.reForgetC("right", ReForgetC.unbox(input).impl().map(f -> Either.left(r -> Either.right(f.apply(r))), f -> Either.right((p, r) -> p.mapRight(a -> f.apply(a, r)))));
        }
        
        public static final class Mu<R> implements AffineP.Mu
        {
        }
    }
}
