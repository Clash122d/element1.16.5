// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Function;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.Cartesian;
import blib.com.mojang.datafixers.kinds.App2;

public interface Lens<S, T, A, B> extends App2<Mu<A, B>, S, T>, Optic<Cartesian.Mu, S, T, A, B>
{
    default <S, T, A, B> Lens<S, T, A, B> unbox(final App2<Mu<A, B>, S, T> box) {
        return (Lens)box;
    }
    
    default <S, T, A, B> Lens<S, T, A, B> unbox2(final App2<Mu2<S, T>, B, A> box) {
        return (Lens<S, T, A, B>)((Box)box).lens;
    }
    
    default <S, T, A, B> App2<Mu2<S, T>, B, A> box(final Lens<S, T, A, B> lens) {
        return new Box<S, T, A, B>(lens);
    }
    
    A view(final S p0);
    
    T update(final B p0, final S p1);
    
    default <P extends K2> FunctionType<App2<P, A, B>, App2<P, S, T>> eval(final App<? extends Cartesian.Mu, P> proofBox) {
        final Cartesian<P, ? extends Cartesian.Mu> proof = Cartesian.unbox(proofBox);
        return (FunctionType<App2<P, A, B>, App2<P, S, T>>)(a -> proof.dimap(proof.first(a), s -> Pair.of(this.view(s), s), pair -> this.update(pair.getFirst(), pair.getSecond())));
    }
    
    public static final class Mu<A, B> implements K2
    {
    }
    
    public static final class Mu2<S, T> implements K2
    {
    }
    
    public static final class Box<S, T, A, B> implements App2<Mu2<S, T>, B, A>
    {
        private final Lens<S, T, A, B> lens;
        
        public Box(final Lens<S, T, A, B> lens) {
            this.lens = lens;
        }
    }
    
    public static final class Instance<A2, B2> implements Cartesian<Lens.Mu<A2, B2>, Cartesian.Mu>
    {
        @Override
        public <A, B, C, D> FunctionType<App2<Lens.Mu<A2, B2>, A, B>, App2<Lens.Mu<A2, B2>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<Lens.Mu<A2, B2>, A, B>, App2<Lens.Mu<A2, B2>, C, D>>)(l -> Optics.lens(c -> Lens.unbox((App2<Lens.Mu<Object, Object>, Object, Object>)l).view(g.apply(c)), (b2, c) -> h.apply(Lens.unbox((App2<Lens.Mu<Object, Object>, Object, Object>)l).update(b2, g.apply(c)))));
        }
        
        @Override
        public <A, B, C> App2<Lens.Mu<A2, B2>, Pair<A, C>, Pair<B, C>> first(final App2<Lens.Mu<A2, B2>, A, B> input) {
            return (App2<Lens.Mu<A2, B2>, Pair<A, C>, Pair<B, C>>)Optics.lens(pair -> Lens.unbox((App2<Lens.Mu<Object, Object>, Object, Object>)input).view(pair.getFirst()), (b2, pair) -> Pair.of((Object)Lens.unbox((App2<Lens.Mu<Object, Object>, Object, F>)input).update(b2, pair.getFirst()), pair.getSecond()));
        }
        
        @Override
        public <A, B, C> App2<Lens.Mu<A2, B2>, Pair<C, A>, Pair<C, B>> second(final App2<Lens.Mu<A2, B2>, A, B> input) {
            return (App2<Lens.Mu<A2, B2>, Pair<C, A>, Pair<C, B>>)Optics.lens(pair -> Lens.unbox((App2<Lens.Mu<Object, Object>, Object, Object>)input).view(pair.getSecond()), (b2, pair) -> Pair.of(pair.getFirst(), (Object)Lens.unbox((App2<Lens.Mu<Object, Object>, Object, S>)input).update(b2, pair.getSecond())));
        }
    }
}
