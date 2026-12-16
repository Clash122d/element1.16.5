// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Supplier;
import java.util.Objects;
import java.util.function.Function;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.GetterP;
import blib.com.mojang.datafixers.kinds.App2;

interface Getter<S, T, A, B> extends App2<Mu<A, B>, S, T>, Optic<GetterP.Mu, S, T, A, B>
{
    default <S, T, A, B> Getter<S, T, A, B> unbox(final App2<Mu<A, B>, S, T> box) {
        return (Getter)box;
    }
    
    A get(final S p0);
    
    default <P extends K2> FunctionType<App2<P, A, B>, App2<P, S, T>> eval(final App<? extends GetterP.Mu, P> proof) {
        final GetterP<P, ?> ops = GetterP.unbox((App<?, P>)proof);
        return (FunctionType<App2<P, A, B>, App2<P, S, T>>)(input -> ops.lmap(ops.secondPhantom(input), this::get));
    }
    
    public static final class Mu<A, B> implements K2
    {
    }
    
    public static final class Instance<A2, B2> implements GetterP<Getter.Mu<A2, B2>, GetterP.Mu>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<Getter.Mu<A2, B2>, A, B>, App2<Getter.Mu<A2, B2>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<Getter.Mu<A2, B2>, A, B>, App2<Getter.Mu<A2, B2>, C, D>>)(input -> {
                Getter.unbox((App2<Getter.Mu<Object, Object>, Object, Object>)input);
                final Getter obj;
                Objects.requireNonNull(obj);
                return Optics.getter(g.andThen(obj::get));
            });
        }
        
        @Override
        public <A, B, C, D> FunctionType<Supplier<App2<Getter.Mu<A2, B2>, A, B>>, App2<Getter.Mu<A2, B2>, C, D>> cimap(final Function<C, A> g, final Function<D, B> h) {
            return (FunctionType<Supplier<App2<Getter.Mu<A2, B2>, A, B>>, App2<Getter.Mu<A2, B2>, C, D>>)(input -> {
                Getter.unbox(input.get());
                final Getter obj;
                Objects.requireNonNull(obj);
                return Optics.getter(g.andThen(obj::get));
            });
        }
    }
}
