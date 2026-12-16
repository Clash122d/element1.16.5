// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import java.util.concurrent.ThreadLocalRandom;
import java.util.Random;
import java.util.TreeMap;
import java.util.NavigableMap;

public class WeightedRandom<E>
{
    private final NavigableMap<Double, E> map;
    private double total;
    
    public WeightedRandom() {
        this.map = new TreeMap<Double, E>();
        this.total = 0.0;
    }
    
    public WeightedRandom<E> add(final double weight, final E result) {
        if (weight <= 0.0) {
            return this;
        }
        this.total += weight;
        this.map.put(this.total, result);
        return this;
    }
    
    public E next(final Random random) {
        return this.map.higherEntry(random.nextDouble() * this.total).getValue();
    }
    
    public E next() {
        return this.next(ThreadLocalRandom.current());
    }
}
