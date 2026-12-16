// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.Cocartesian;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.kinds.App2;

interface ReForgetE<R, A, B> extends App2<Mu<R>, A, B>
{
    default <R, A, B> ReForgetE<R, A, B> unbox(final App2<Mu<R>, A, B> box) {
        return (ReForgetE)box;
    }
    
    B run(final Either<A, R> p0);
    
    public static final class Mu<R> implements K2
    {
    }
    
    public static final class Instance<R> implements Cocartesian<ReForgetE.Mu<R>, Mu<R>>, App<Mu<R>, ReForgetE.Mu<R>>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<ReForgetE.Mu<R>, A, B>, App2<ReForgetE.Mu<R>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<ReForgetE.Mu<R>, A, B>, App2<ReForgetE.Mu<R>, C, D>>)(input -> Optics.reForgetE("dimap", e -> {
                final Either<A, R> either = e.mapLeft(g);
                final B b = (B)ReForgetE.unbox((App2<ReForgetE.Mu<R>, Object, Object>)input).run((Either<Object, R>)either);
                final Object d = h.apply(b);
                return d;
            }));
        }
        
        @Override
        public <A, B, C> App2<ReForgetE.Mu<R>, Either<A, C>, Either<B, C>> left(final App2<ReForgetE.Mu<R>, A, B> input) {
            final ReForgetE<R, A, B> reForgetE = ReForgetE.unbox(input);
            return (App2<ReForgetE.Mu<R>, Either<A, C>, Either<B, C>>)Optics.reForgetE("left", e -> e.map(e2 -> e2.map(a -> Either.left(reForgetE.run(Either.left(a))), Either::right), r -> Either.left(reForgetE.run(Either.right(r)))));
        }
        
        @Override
        public <A, B, C> App2<ReForgetE.Mu<R>, Either<C, A>, Either<C, B>> right(final App2<ReForgetE.Mu<R>, A, B> input) {
            final ReForgetE<R, A, B> reForgetE = ReForgetE.unbox(input);
            return (App2<ReForgetE.Mu<R>, Either<C, A>, Either<C, B>>)Optics.reForgetE("right", e -> e.map(e2 -> e2.map(Either::left, a -> Either.right(reForgetE.run(Either.left(a)))), r -> Either.right(reForgetE.run(Either.right(r)))));
        }
        
        static final class Mu<R> implements Cocartesian.Mu
        {
        }
    }
}
