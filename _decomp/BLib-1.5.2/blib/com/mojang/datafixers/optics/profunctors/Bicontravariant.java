// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics.profunctors;

import blib.com.mojang.datafixers.kinds.App2;
import java.util.function.Supplier;
import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.Kind2;
import blib.com.mojang.datafixers.kinds.K2;

interface Bicontravariant<P extends K2, Mu extends Mu> extends Kind2<P, Mu>
{
    default <P extends K2, Proof extends Mu> Bicontravariant<P, Proof> unbox(final App<Proof, P> proofBox) {
        return (Bicontravariant)proofBox;
    }
    
     <A, B, C, D> FunctionType<Supplier<App2<P, A, B>>, App2<P, C, D>> cimap(final Function<C, A> p0, final Function<D, B> p1);
    
    default <A, B, C, D> App2<P, C, D> cimap(final Supplier<App2<P, A, B>> arg, final Function<C, A> g, final Function<D, B> h) {
        return this.cimap(g, h).apply(arg);
    }
    
    public interface Mu extends Kind2.Mu
    {
    }
}
