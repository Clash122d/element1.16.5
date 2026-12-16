// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics.profunctors;

import com.google.common.reflect.TypeToken;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.K2;

public interface Closed<P extends K2, Mu extends Mu> extends Profunctor<P, Mu>
{
    default <P extends K2, Proof extends Mu> Closed<P, Proof> unbox(final App<Proof, P> proofBox) {
        return (Closed)proofBox;
    }
    
     <A, B, X> App2<P, FunctionType<X, A>, FunctionType<X, B>> closed(final App2<P, A, B> p0);
    
    public interface Mu extends Profunctor.Mu
    {
        public static final TypeToken<Mu> TYPE_TOKEN = new TypeToken<Mu>() {};
    }
}
