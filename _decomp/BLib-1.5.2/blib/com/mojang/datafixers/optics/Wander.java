// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.kinds.K1;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.Applicative;

public interface Wander<S, T, A, B>
{
     <F extends K1> FunctionType<S, App<F, T>> wander(final Applicative<F, ?> p0, final FunctionType<A, App<F, B>> p1);
}
