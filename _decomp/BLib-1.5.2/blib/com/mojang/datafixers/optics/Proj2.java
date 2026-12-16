// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.util.Pair;

public final class Proj2<F, G, G2> implements Lens<Pair<F, G>, Pair<F, G2>, G, G2>
{
    public static final Proj2<?, ?, ?> INSTANCE;
    
    private Proj2() {
    }
    
    @Override
    public G view(final Pair<F, G> pair) {
        return pair.getSecond();
    }
    
    @Override
    public Pair<F, G2> update(final G2 newValue, final Pair<F, G> pair) {
        return Pair.of(pair.getFirst(), newValue);
    }
    
    @Override
    public String toString() {
        return "\u03c02";
    }
    
    static {
        INSTANCE = new Proj2<Object, Object, Object>();
    }
}
