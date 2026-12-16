// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.AffineP;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.kinds.App2;

interface ForgetE<R, A, B> extends App2<Mu<R>, A, B>
{
    default <R, A, B> ForgetE<R, A, B> unbox(final App2<Mu<R>, A, B> box) {
        return (ForgetE)box;
    }
    
    Either<B, R> run(final A p0);
    
    public static final class Mu<R> implements K2
    {
    }
    
    public static final class Instance<R> implements AffineP<ForgetE.Mu<R>, Mu<R>>, App<Mu<R>, ForgetE.Mu<R>>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<ForgetE.Mu<R>, A, B>, App2<ForgetE.Mu<R>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<ForgetE.Mu<R>, A, B>, App2<ForgetE.Mu<R>, C, D>>)(input -> Optics.forgetE(c -> ForgetE.unbox((App2<ForgetE.Mu<Object>, Object, Object>)input).run(g.apply(c)).mapLeft((Function<? super Object, ?>)h)));
        }
        
        @Override
        public <A, B, C> App2<ForgetE.Mu<R>, Pair<A, C>, Pair<B, C>> first(final App2<ForgetE.Mu<R>, A, B> input) {
            return (App2<ForgetE.Mu<R>, Pair<A, C>, Pair<B, C>>)Optics.forgetE(p -> ForgetE.unbox((App2<ForgetE.Mu<Object>, Object, Object>)input).run(p.getFirst()).mapLeft(b -> Pair.of(b, p.getSecond())));
        }
        
        @Override
        public <A, B, C> App2<ForgetE.Mu<R>, Pair<C, A>, Pair<C, B>> second(final App2<ForgetE.Mu<R>, A, B> input) {
            return (App2<ForgetE.Mu<R>, Pair<C, A>, Pair<C, B>>)Optics.forgetE(p -> ForgetE.unbox((App2<ForgetE.Mu<Object>, Object, Object>)input).run(p.getSecond()).mapLeft(b -> Pair.of(p.getFirst(), b)));
        }
        
        @Override
        public <A, B, C> App2<ForgetE.Mu<R>, Either<A, C>, Either<B, C>> left(final App2<ForgetE.Mu<R>, A, B> input) {
            return (App2<ForgetE.Mu<R>, Either<A, C>, Either<B, C>>)Optics.forgetE(e -> e.map(l -> ForgetE.unbox((App2<ForgetE.Mu<Object>, Object, Object>)input).run(l).mapLeft((Function<? super Object, ?>)Either::left), r -> Either.left(Either.right(r))));
        }
        
        @Override
        public <A, B, C> App2<ForgetE.Mu<R>, Either<C, A>, Either<C, B>> right(final App2<ForgetE.Mu<R>, A, B> input) {
            return (App2<ForgetE.Mu<R>, Either<C, A>, Either<C, B>>)Optics.forgetE(e -> e.map(l -> Either.left(Either.left(l)), r -> ForgetE.unbox((App2<ForgetE.Mu<Object>, Object, Object>)input).run(r).mapLeft((Function<? super Object, ? extends Either<Object, Object>>)Either::right)));
        }
        
        static final class Mu<R> implements AffineP.Mu
        {
        }
    }
}
