// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.AffineP;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App2;

interface ReForgetP<R, A, B> extends App2<Mu<R>, A, B>
{
    default <R, A, B> ReForgetP<R, A, B> unbox(final App2<Mu<R>, A, B> box) {
        return (ReForgetP)box;
    }
    
    B run(final A p0, final R p1);
    
    public static final class Mu<R> implements K2
    {
    }
    
    public static final class Instance<R> implements AffineP<ReForgetP.Mu<R>, Mu<R>>, App<Mu<R>, ReForgetP.Mu<R>>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<ReForgetP.Mu<R>, A, B>, App2<ReForgetP.Mu<R>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<ReForgetP.Mu<R>, A, B>, App2<ReForgetP.Mu<R>, C, D>>)(input -> Optics.reForgetP("dimap", (c, r) -> {
                final A a = g.apply(c);
                final B b = (B)ReForgetP.unbox((App2<ReForgetP.Mu<Object>, Object, Object>)input).run(a, r);
                final Object d = h.apply(b);
                return d;
            }));
        }
        
        @Override
        public <A, B, C> App2<ReForgetP.Mu<R>, Either<A, C>, Either<B, C>> left(final App2<ReForgetP.Mu<R>, A, B> input) {
            return (App2<ReForgetP.Mu<R>, Either<A, C>, Either<B, C>>)Optics.reForgetP("left", (e, r) -> e.mapLeft(a -> ReForgetP.unbox((App2<ReForgetP.Mu<Object>, Object, Object>)input).run(a, r)));
        }
        
        @Override
        public <A, B, C> App2<ReForgetP.Mu<R>, Either<C, A>, Either<C, B>> right(final App2<ReForgetP.Mu<R>, A, B> input) {
            return (App2<ReForgetP.Mu<R>, Either<C, A>, Either<C, B>>)Optics.reForgetP("right", (e, r) -> e.mapRight(a -> ReForgetP.unbox((App2<ReForgetP.Mu<Object>, Object, Object>)input).run(a, r)));
        }
        
        @Override
        public <A, B, C> App2<ReForgetP.Mu<R>, Pair<A, C>, Pair<B, C>> first(final App2<ReForgetP.Mu<R>, A, B> input) {
            return (App2<ReForgetP.Mu<R>, Pair<A, C>, Pair<B, C>>)Optics.reForgetP("first", (p, r) -> Pair.of((Object)ReForgetP.unbox((App2<ReForgetP.Mu<Object>, Object, F>)input).run(p.getFirst(), r), p.getSecond()));
        }
        
        @Override
        public <A, B, C> App2<ReForgetP.Mu<R>, Pair<C, A>, Pair<C, B>> second(final App2<ReForgetP.Mu<R>, A, B> input) {
            return (App2<ReForgetP.Mu<R>, Pair<C, A>, Pair<C, B>>)Optics.reForgetP("second", (p, r) -> Pair.of(p.getFirst(), (Object)ReForgetP.unbox((App2<ReForgetP.Mu<Object>, Object, S>)input).run(p.getSecond(), r)));
        }
        
        static final class Mu<R> implements AffineP.Mu
        {
        }
    }
}
