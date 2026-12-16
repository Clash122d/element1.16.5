// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.kinds;

import blib.com.mojang.datafixers.FunctionType;

public interface Representable<T extends K1, C, Mu extends Mu> extends Functor<T, Mu>
{
    default <F extends K1, C, Mu extends Representable.Mu> Representable<F, C, Mu> unbox(final App<Mu, F> proofBox) {
        return (Representable)proofBox;
    }
    
     <A> App<FunctionType.ReaderMu<C>, A> to(final App<T, A> p0);
    
     <A> App<T, A> from(final App<FunctionType.ReaderMu<C>, A> p0);
    
    public interface Mu extends Functor.Mu
    {
    }
}
