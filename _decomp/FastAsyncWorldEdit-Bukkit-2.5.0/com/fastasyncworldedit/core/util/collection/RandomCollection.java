// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import com.google.common.base.Preconditions;
import java.util.Map;
import com.fastasyncworldedit.core.math.random.SimpleRandom;

public abstract class RandomCollection<T>
{
    private SimpleRandom random;
    
    protected RandomCollection(final SimpleRandom random) {
        this.random = random;
    }
    
    public static <T> RandomCollection<T> of(final Map<T, Double> weights, final SimpleRandom random) {
        Preconditions.checkNotNull((Object)random);
        return FastRandomCollection.create(weights, random).orElse(new SimpleRandomCollection<T>(weights, random));
    }
    
    public void setRandom(final SimpleRandom random) {
        Preconditions.checkNotNull((Object)random);
        this.random = random;
    }
    
    public SimpleRandom getRandom() {
        return this.random;
    }
    
    public abstract T next(final int x, final int y, final int z);
}
