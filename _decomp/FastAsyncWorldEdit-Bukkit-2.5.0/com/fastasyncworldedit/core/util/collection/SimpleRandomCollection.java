// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import java.util.Iterator;
import java.util.TreeMap;
import com.fastasyncworldedit.core.math.random.SimpleRandom;
import java.util.Map;
import java.util.NavigableMap;

public class SimpleRandomCollection<E> extends RandomCollection<E>
{
    private final NavigableMap<Double, E> map;
    private double total;
    
    public SimpleRandomCollection(final Map<E, Double> weights, final SimpleRandom random) {
        super(random);
        this.map = new TreeMap<Double, E>();
        this.total = 0.0;
        for (final Map.Entry<E, Double> entry : weights.entrySet()) {
            this.add(entry.getValue(), entry.getKey());
        }
    }
    
    public void add(final double weight, final E result) {
        if (weight <= 0.0) {
            return;
        }
        this.total += weight;
        this.map.put(this.total, result);
    }
    
    @Override
    public E next(final int x, final int y, final int z) {
        return this.map.ceilingEntry(this.getRandom().nextDouble(x, y, z)).getValue();
    }
}
