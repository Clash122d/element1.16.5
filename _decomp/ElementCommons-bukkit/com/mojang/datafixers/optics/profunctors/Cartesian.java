// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.datafixers.optics.profunctors;

import ru.elementcraft.commons.__libraries__.com.google.common.reflect.TypeToken;
import java.util.function.Function;
import java.util.Objects;
import com.mojang.datafixers.kinds.K1;
import com.mojang.datafixers.kinds.CartesianLike;
import com.mojang.datafixers.util.Pair;
import com.mojang.datafixers.kinds.App2;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.K2;

public interface Cartesian<P extends K2, Mu extends Mu> extends Profunctor<P, Mu>
{
    default <P extends K2, Proof extends Mu> Cartesian<P, Proof> unbox(final App<Proof, P> proofBox) {
        return (Cartesian)proofBox;
    }
    
     <A, B, C> App2<P, Pair<A, C>, Pair<B, C>> first(final App2<P, A, B> p0);
    
    default <A, B, C> App2<P, Pair<C, A>, Pair<C, B>> second(final App2<P, A, B> input) {
        return (App2<P, Pair<C, A>, Pair<C, B>>)this.dimap(this.first((App2<P, Object, Object>)input), Pair::swap, Pair::swap);
    }
    
    default FunctorProfunctor<CartesianLike.Mu, P, FunctorProfunctor.Mu<CartesianLike.Mu>> toFP2() {
        return new FunctorProfunctor<CartesianLike.Mu, P, FunctorProfunctor.Mu<CartesianLike.Mu>>() {
            @Override
            public <A, B, F extends K1> App2<P, App<F, A>, App<F, B>> distribute(final App<? extends CartesianLike.Mu, F> proof, final App2<P, A, B> input) {
                return this.cap((CartesianLike<F, Object, ?>)CartesianLike.unbox((App<?, F>)proof), input);
            }
            
            private <A, B, F extends K1, C> App2<P, App<F, A>, App<F, B>> cap(final CartesianLike<F, C, ?> cLike, final App2<P, A, B> input) {
                final Cartesian this$0 = Cartesian.this;
                final App2<P, Pair<A, Object>, Pair<B, Object>> first = Cartesian.this.first(input);
                final Function<Object, Pair<Object, Object>> g = p -> Pair.unbox((App<Pair.Mu<Object>, Object>)cLike.to(p));
                Objects.requireNonNull(cLike);
                return (App2<P, App<F, A>, App<F, B>>)this$0.dimap(first, g, cLike::from);
            }
        };
    }
    
    public interface Mu extends Profunctor.Mu
    {
        public static final TypeToken<Mu> TYPE_TOKEN = new TypeToken<Mu>() {};
    }
}
