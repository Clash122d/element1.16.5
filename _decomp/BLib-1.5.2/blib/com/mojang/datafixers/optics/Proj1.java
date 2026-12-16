// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import blib.com.mojang.datafixers.util.Pair;

public final class Proj1<F, G, F2> implements Lens<Pair<F, G>, Pair<F2, G>, F, F2>
{
    public static final Proj1<?, ?, ?> INSTANCE;
    
    private Proj1() {
    }
    
    @Override
    public F view(final Pair<F, G> pair) {
        return pair.getFirst();
    }
    
    @Override
    public Pair<F2, G> update(final F2 newValue, final Pair<F, G> pair) {
        return Pair.of(newValue, pair.getSecond());
    }
    
    @Override
    public String toString() {
        return "\u03c01";
    }
    
    static {
        INSTANCE = new Proj1<Object, Object, Object>();
    }
}
