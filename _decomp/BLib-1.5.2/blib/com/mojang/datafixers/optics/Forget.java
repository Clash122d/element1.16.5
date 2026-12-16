// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.ReCocartesian;
import blib.com.mojang.datafixers.optics.profunctors.Cartesian;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App2;

public interface Forget<R, A, B> extends App2<Mu<R>, A, B>
{
    default <R, A, B> Forget<R, A, B> unbox(final App2<Mu<R>, A, B> box) {
        return (Forget)box;
    }
    
    R run(final A p0);
    
    public static final class Mu<R> implements K2
    {
    }
    
    public static final class Instance<R> implements Cartesian<Forget.Mu<R>, Mu<R>>, ReCocartesian<Forget.Mu<R>, Mu<R>>, App<Mu<R>, Forget.Mu<R>>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<Forget.Mu<R>, A, B>, App2<Forget.Mu<R>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<Forget.Mu<R>, A, B>, App2<Forget.Mu<R>, C, D>>)(input -> Optics.forget(c -> Forget.unbox((App2<Forget.Mu<Object>, Object, Object>)input).run(g.apply(c))));
        }
        
        @Override
        public <A, B, C> App2<Forget.Mu<R>, Pair<A, C>, Pair<B, C>> first(final App2<Forget.Mu<R>, A, B> input) {
            return (App2<Forget.Mu<R>, Pair<A, C>, Pair<B, C>>)Optics.forget(p -> Forget.unbox((App2<Forget.Mu<Object>, Object, Object>)input).run(p.getFirst()));
        }
        
        @Override
        public <A, B, C> App2<Forget.Mu<R>, Pair<C, A>, Pair<C, B>> second(final App2<Forget.Mu<R>, A, B> input) {
            return (App2<Forget.Mu<R>, Pair<C, A>, Pair<C, B>>)Optics.forget(p -> Forget.unbox((App2<Forget.Mu<Object>, Object, Object>)input).run(p.getSecond()));
        }
        
        @Override
        public <A, B, C> App2<Forget.Mu<R>, A, B> unleft(final App2<Forget.Mu<R>, Either<A, C>, Either<B, C>> input) {
            return (App2<Forget.Mu<R>, A, B>)Optics.forget(a -> Forget.unbox((App2<Forget.Mu<Object>, Either<Object, Object>, Object>)input).run(Either.left(a)));
        }
        
        @Override
        public <A, B, C> App2<Forget.Mu<R>, A, B> unright(final App2<Forget.Mu<R>, Either<C, A>, Either<C, B>> input) {
            return (App2<Forget.Mu<R>, A, B>)Optics.forget(a -> Forget.unbox((App2<Forget.Mu<Object>, Either<Object, Object>, Object>)input).run(Either.right(a)));
        }
        
        public static final class Mu<R> implements Cartesian.Mu, ReCocartesian.Mu
        {
        }
    }
}
