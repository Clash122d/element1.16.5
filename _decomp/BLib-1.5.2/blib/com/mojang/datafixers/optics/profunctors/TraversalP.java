// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics.profunctors;

import com.google.common.reflect.TypeToken;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.util.Pair;
import java.util.function.Function;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.K1;
import blib.com.mojang.datafixers.kinds.Traversable;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.optics.Wander;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.K2;

public interface TraversalP<P extends K2, Mu extends Mu> extends AffineP<P, Mu>
{
    default <P extends K2, Proof extends Mu> TraversalP<P, Proof> unbox(final App<Proof, P> proofBox) {
        return (TraversalP)proofBox;
    }
    
     <S, T, A, B> App2<P, S, T> wander(final Wander<S, T, A, B> p0, final App2<P, A, B> p1);
    
    default <T extends K1, A, B> App2<P, App<T, A>, App<T, B>> traverse(final Traversable<T, ?> traversable, final App2<P, A, B> input) {
        return this.wander((Wander<App<T, A>, App<T, B>, A, B>)new Wander<App<T, A>, App<T, B>, A, B>() {
            @Override
            public <F extends K1> FunctionType<App<T, A>, App<F, App<T, B>>> wander(final Applicative<F, ?> applicative, final FunctionType<A, App<F, B>> function) {
                return (FunctionType<App<T, A>, App<F, App<T, B>>>)(ta -> {
                    final Object val$traversable = traversable;
                    return traversable.traverse(applicative, function, ta);
                });
            }
        }, input);
    }
    
    default <A, B, C> App2<P, Pair<A, C>, Pair<B, C>> first(final App2<P, A, B> input) {
        return (App2<P, Pair<A, C>, Pair<B, C>>)this.dimap(this.traverse((Traversable<K1, ?>)new Pair.Instance(), input), box -> box, Pair::unbox);
    }
    
    default <A, B, C> App2<P, Either<A, C>, Either<B, C>> left(final App2<P, A, B> input) {
        return (App2<P, Either<A, C>, Either<B, C>>)this.dimap(this.traverse((Traversable<K1, ?>)new Either.Instance(), input), box -> box, Either::unbox);
    }
    
    default FunctorProfunctor<Traversable.Mu, P, FunctorProfunctor.Mu<Traversable.Mu>> toFP3() {
        return new FunctorProfunctor<Traversable.Mu, P, FunctorProfunctor.Mu<Traversable.Mu>>() {
            @Override
            public <A, B, F extends K1> App2<P, App<F, A>, App<F, B>> distribute(final App<? extends Traversable.Mu, F> proof, final App2<P, A, B> input) {
                return TraversalP.this.traverse(Traversable.unbox((App<?, T>)proof), input);
            }
        };
    }
    
    public interface Mu extends AffineP.Mu
    {
        public static final TypeToken<Mu> TYPE_TOKEN = new TypeToken<Mu>() {};
    }
}
