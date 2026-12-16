// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.Cocartesian;
import blib.com.mojang.datafixers.optics.profunctors.ReCartesian;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App2;

interface ReForget<R, A, B> extends App2<Mu<R>, A, B>
{
    default <R, A, B> ReForget<R, A, B> unbox(final App2<Mu<R>, A, B> box) {
        return (ReForget)box;
    }
    
    B run(final R p0);
    
    public static final class Mu<R> implements K2
    {
    }
    
    public static final class Instance<R> implements ReCartesian<ReForget.Mu<R>, Mu<R>>, Cocartesian<ReForget.Mu<R>, Mu<R>>, App<Mu<R>, ReForget.Mu<R>>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<ReForget.Mu<R>, A, B>, App2<ReForget.Mu<R>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<ReForget.Mu<R>, A, B>, App2<ReForget.Mu<R>, C, D>>)(input -> Optics.reForget(r -> h.apply(ReForget.unbox((App2<ReForget.Mu<Object>, Object, Object>)input).run(r))));
        }
        
        @Override
        public <A, B, C> App2<ReForget.Mu<R>, A, B> unfirst(final App2<ReForget.Mu<R>, Pair<A, C>, Pair<B, C>> input) {
            return (App2<ReForget.Mu<R>, A, B>)Optics.reForget(r -> ReForget.unbox((App2<ReForget.Mu<Object>, Object, Pair<Object, S>>)input).run(r).getFirst());
        }
        
        @Override
        public <A, B, C> App2<ReForget.Mu<R>, A, B> unsecond(final App2<ReForget.Mu<R>, Pair<C, A>, Pair<C, B>> input) {
            return (App2<ReForget.Mu<R>, A, B>)Optics.reForget(r -> ReForget.unbox((App2<ReForget.Mu<Object>, Object, Pair<F, Object>>)input).run(r).getSecond());
        }
        
        @Override
        public <A, B, C> App2<ReForget.Mu<R>, Either<A, C>, Either<B, C>> left(final App2<ReForget.Mu<R>, A, B> input) {
            return (App2<ReForget.Mu<R>, Either<A, C>, Either<B, C>>)Optics.reForget(r -> Either.left((Object)ReForget.unbox((App2<ReForget.Mu<Object>, Object, L>)input).run(r)));
        }
        
        @Override
        public <A, B, C> App2<ReForget.Mu<R>, Either<C, A>, Either<C, B>> right(final App2<ReForget.Mu<R>, A, B> input) {
            return (App2<ReForget.Mu<R>, Either<C, A>, Either<C, B>>)Optics.reForget(r -> Either.right((Object)ReForget.unbox((App2<ReForget.Mu<Object>, Object, R>)input).run(r)));
        }
        
        static final class Mu<R> implements ReCartesian.Mu, Cocartesian.Mu
        {
        }
    }
}
