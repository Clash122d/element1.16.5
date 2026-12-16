// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.optics.profunctors.Closed;
import blib.com.mojang.datafixers.kinds.App2;

interface Grate<S, T, A, B> extends App2<Mu<A, B>, S, T>, Optic<Closed.Mu, S, T, A, B>
{
    default <S, T, A, B> Grate<S, T, A, B> unbox(final App2<Mu<A, B>, S, T> box) {
        return (Grate)box;
    }
    
    T grate(final FunctionType<FunctionType<S, A>, B> p0);
    
    default <P extends K2> FunctionType<App2<P, A, B>, App2<P, S, T>> eval(final App<? extends Closed.Mu, P> proof) {
        final Closed<P, ?> ops = Closed.unbox((App<?, P>)proof);
        return (FunctionType<App2<P, A, B>, App2<P, S, T>>)(input -> ops.dimap(ops.closed(input), s -> f -> f.apply(s), this::grate));
    }
    
    public static final class Mu<A, B> implements K2
    {
    }
    
    public static final class Instance<A2, B2> implements Closed<Grate.Mu<A2, B2>, Closed.Mu>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<Grate.Mu<A2, B2>, A, B>, App2<Grate.Mu<A2, B2>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<Grate.Mu<A2, B2>, A, B>, App2<Grate.Mu<A2, B2>, C, D>>)(input -> Optics.grate(f -> h.apply(Grate.unbox((App2<Grate.Mu<Object, Object>, Object, Object>)input).grate(fa -> f.apply(FunctionType.create((Function<? super Object, ?>)fa.compose(g)))))));
        }
        
        @Override
        public <A, B, X> App2<Grate.Mu<A2, B2>, FunctionType<X, A>, FunctionType<X, B>> closed(final App2<Grate.Mu<A2, B2>, A, B> input) {
            final FunctionType<FunctionType<FunctionType<FunctionType<X, A>, A>, B>, FunctionType<X, B>> func = (FunctionType<FunctionType<FunctionType<FunctionType<X, A>, A>, B>, FunctionType<X, B>>)(f1 -> x -> f1.apply(f2 -> f2.apply(x)));
            return Optics.grate(func).eval((App<? extends Closed.Mu, ?>)this).apply(Grate.unbox(input));
        }
    }
}
