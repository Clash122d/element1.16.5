// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics.profunctors;

import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.K2;

public interface ReCartesian<P extends K2, Mu extends Mu> extends Profunctor<P, Mu>
{
    default <P extends K2, Proof extends Mu> ReCartesian<P, Proof> unbox(final App<Proof, P> proofBox) {
        return (ReCartesian)proofBox;
    }
    
     <A, B, C> App2<P, A, B> unfirst(final App2<P, Pair<A, C>, Pair<B, C>> p0);
    
     <A, B, C> App2<P, A, B> unsecond(final App2<P, Pair<C, A>, Pair<C, B>> p0);
    
    public interface Mu extends Profunctor.Mu
    {
    }
}
