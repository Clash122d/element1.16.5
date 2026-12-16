// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.AffineP;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.kinds.App2;

interface ReForgetEP<R, A, B> extends App2<Mu<R>, A, B>
{
    default <R, A, B> ReForgetEP<R, A, B> unbox(final App2<Mu<R>, A, B> box) {
        return (ReForgetEP)box;
    }
    
    B run(final Either<A, Pair<A, R>> p0);
    
    public static final class Mu<R> implements K2
    {
    }
    
    public static final class Instance<R> implements AffineP<ReForgetEP.Mu<R>, Mu<R>>, App<Mu<R>, ReForgetEP.Mu<R>>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<ReForgetEP.Mu<R>, A, B>, App2<ReForgetEP.Mu<R>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<ReForgetEP.Mu<R>, A, B>, App2<ReForgetEP.Mu<R>, C, D>>)(input -> Optics.reForgetEP("dimap", e -> {
                final Either<A, Pair<A, R>> either = e.mapBoth(g, p -> Pair.of(g.apply(p.getFirst()), p.getSecond()));
                final B b = (B)ReForgetEP.unbox((App2<ReForgetEP.Mu<R>, Object, Object>)input).run((Either<Object, Pair<Object, R>>)either);
                final Object d = h.apply(b);
                return d;
            }));
        }
        
        @Override
        public <A, B, C> App2<ReForgetEP.Mu<R>, Either<A, C>, Either<B, C>> left(final App2<ReForgetEP.Mu<R>, A, B> input) {
            final ReForgetEP<R, A, B> reForgetEP = ReForgetEP.unbox(input);
            return (App2<ReForgetEP.Mu<R>, Either<A, C>, Either<B, C>>)Optics.reForgetEP("left", e -> e.map(e2 -> e2.mapLeft(a -> reForgetEP.run(Either.left(a))), p -> p.getFirst().mapLeft(a -> reForgetEP.run(Either.right(Pair.of(a, p.getSecond()))))));
        }
        
        @Override
        public <A, B, C> App2<ReForgetEP.Mu<R>, Either<C, A>, Either<C, B>> right(final App2<ReForgetEP.Mu<R>, A, B> input) {
            final ReForgetEP<R, A, B> reForgetEP = ReForgetEP.unbox(input);
            return (App2<ReForgetEP.Mu<R>, Either<C, A>, Either<C, B>>)Optics.reForgetEP("right", e -> e.map(e2 -> e2.mapRight(a -> reForgetEP.run(Either.left(a))), p -> p.getFirst().mapRight(a -> reForgetEP.run(Either.right(Pair.of(a, p.getSecond()))))));
        }
        
        @Override
        public <A, B, C> App2<ReForgetEP.Mu<R>, Pair<A, C>, Pair<B, C>> first(final App2<ReForgetEP.Mu<R>, A, B> input) {
            final ReForgetEP<R, A, B> reForgetEP = ReForgetEP.unbox(input);
            return (App2<ReForgetEP.Mu<R>, Pair<A, C>, Pair<B, C>>)Optics.reForgetEP("first", e -> e.map(p -> Pair.of(reForgetEP.run(Either.left(p.getFirst())), p.getSecond()), p -> Pair.of(reForgetEP.run(Either.right(Pair.of(p.getFirst().getFirst(), p.getSecond()))), p.getFirst().getSecond())));
        }
        
        @Override
        public <A, B, C> App2<ReForgetEP.Mu<R>, Pair<C, A>, Pair<C, B>> second(final App2<ReForgetEP.Mu<R>, A, B> input) {
            final ReForgetEP<R, A, B> reForgetEP = ReForgetEP.unbox(input);
            return (App2<ReForgetEP.Mu<R>, Pair<C, A>, Pair<C, B>>)Optics.reForgetEP("second", e -> e.map(p -> Pair.of(p.getFirst(), reForgetEP.run(Either.left(p.getSecond()))), p -> Pair.of(p.getFirst().getFirst(), reForgetEP.run(Either.right(Pair.of(p.getFirst().getSecond(), p.getSecond()))))));
        }
        
        static final class Mu<R> implements AffineP.Mu
        {
        }
    }
}
