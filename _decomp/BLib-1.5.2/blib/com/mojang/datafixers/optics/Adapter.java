// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Function;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.Profunctor;
import blib.com.mojang.datafixers.kinds.App2;

public interface Adapter<S, T, A, B> extends App2<Mu<A, B>, S, T>, Optic<Profunctor.Mu, S, T, A, B>
{
    default <S, T, A, B> Adapter<S, T, A, B> unbox(final App2<Mu<A, B>, S, T> box) {
        return (Adapter)box;
    }
    
    A from(final S p0);
    
    T to(final B p0);
    
    default <P extends K2> FunctionType<App2<P, A, B>, App2<P, S, T>> eval(final App<? extends Profunctor.Mu, P> proofBox) {
        final Profunctor<P, ? extends Profunctor.Mu> proof = Profunctor.unbox(proofBox);
        return (FunctionType<App2<P, A, B>, App2<P, S, T>>)(a -> proof.dimap(a, this::from, this::to));
    }
    
    public static final class Mu<A, B> implements K2
    {
    }
    
    public static final class Instance<A2, B2> implements Profunctor<Adapter.Mu<A2, B2>, Profunctor.Mu>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<Adapter.Mu<A2, B2>, A, B>, App2<Adapter.Mu<A2, B2>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<Adapter.Mu<A2, B2>, A, B>, App2<Adapter.Mu<A2, B2>, C, D>>)(a -> Optics.adapter(c -> Adapter.unbox((App2<Adapter.Mu<Object, Object>, Object, Object>)a).from(g.apply(c)), b2 -> h.apply(Adapter.unbox((App2<Adapter.Mu<Object, Object>, Object, Object>)a).to(b2))));
        }
    }
}
