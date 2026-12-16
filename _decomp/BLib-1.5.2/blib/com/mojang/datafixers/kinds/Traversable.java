// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.kinds;

import java.util.function.Function;

public interface Traversable<T extends K1, Mu extends Mu> extends Functor<T, Mu>
{
    default <F extends K1, Mu extends Traversable.Mu> Traversable<F, Mu> unbox(final App<Mu, F> proofBox) {
        return (Traversable)proofBox;
    }
    
     <F extends K1, A, B> App<F, App<T, B>> traverse(final Applicative<F, ?> p0, final Function<A, App<F, B>> p1, final App<T, A> p2);
    
    default <F extends K1, A> App<F, App<T, A>> flip(final Applicative<F, ?> applicative, final App<T, App<F, A>> input) {
        return this.traverse(applicative, (Function<Object, App<F, A>>)Function.identity(), (App<T, Object>)input);
    }
    
    public interface Mu extends Functor.Mu
    {
    }
}
