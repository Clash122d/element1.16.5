// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics.profunctors;

import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.Kind2;
import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.datafixers.kinds.K1;

public interface FunctorProfunctor<T extends K1, P extends K2, Mu extends Mu<T>> extends Kind2<P, Mu>
{
    default <T extends K1, P extends K2, Mu extends FunctorProfunctor.Mu<T>> FunctorProfunctor<T, P, Mu> unbox(final App<Mu, P> proofBox) {
        return (FunctorProfunctor)proofBox;
    }
    
     <A, B, F extends K1> App2<P, App<F, A>, App<F, B>> distribute(final App<? extends T, F> p0, final App2<P, A, B> p1);
    
    public interface Mu<T extends K1> extends Kind2.Mu
    {
    }
}
