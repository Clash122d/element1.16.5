// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics.profunctors;

import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.K2;

public interface GetterP<P extends K2, Mu extends Mu> extends Profunctor<P, Mu>, Bicontravariant<P, Mu>
{
    default <P extends K2, Proof extends Mu> GetterP<P, Proof> unbox(final App<Proof, P> proofBox) {
        return (GetterP)proofBox;
    }
    
    default <A, B, C> App2<P, C, A> secondPhantom(final App2<P, C, B> input) {
        return this.cimap(() -> this.rmap((App2<P, Object, Object>)input, b -> null), (Function<C, Object>)Function.identity(), a -> null);
    }
    
    public interface Mu extends Profunctor.Mu, Bicontravariant.Mu
    {
    }
}
