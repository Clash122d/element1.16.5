// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics.profunctors;

import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.K2;

public interface ReCocartesian<P extends K2, Mu extends Mu> extends Profunctor<P, Mu>
{
    default <P extends K2, Proof extends Mu> ReCocartesian<P, Proof> unbox(final App<Proof, P> proofBox) {
        return (ReCocartesian)proofBox;
    }
    
     <A, B, C> App2<P, A, B> unleft(final App2<P, Either<A, C>, Either<B, C>> p0);
    
     <A, B, C> App2<P, A, B> unright(final App2<P, Either<C, A>, Either<C, B>> p0);
    
    public interface Mu extends Profunctor.Mu
    {
    }
}
