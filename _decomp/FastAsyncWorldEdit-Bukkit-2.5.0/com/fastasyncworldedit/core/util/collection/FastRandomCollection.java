// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import java.util.Iterator;
import java.util.ArrayList;
import com.fastasyncworldedit.core.util.MathMan;
import java.util.Optional;
import java.util.Map;
import com.fastasyncworldedit.core.math.random.SimpleRandom;

public class FastRandomCollection<T> extends RandomCollection<T>
{
    private final T[] values;
    
    private FastRandomCollection(final T[] values, final SimpleRandom random) {
        super(random);
        this.values = values;
    }
    
    public static <T> Optional<RandomCollection<T>> create(final Map<T, Double> weights, final SimpleRandom random) {
        int max = 0;
        final int[] counts = new int[weights.size()];
        final Double[] weightDoubles = weights.values().toArray(new Double[0]);
        for (int i = 0; i < weightDoubles.length; ++i) {
            final int weight = (int)(weightDoubles[i] * 100.0);
            counts[i] = weight;
            if (weight != weightDoubles[i] * 100.0) {
                return Optional.empty();
            }
            if (weight > max) {
                max = weight;
            }
        }
        final int gcd = MathMan.gcd(counts);
        if (max / gcd > 100000) {
            return Optional.empty();
        }
        final ArrayList<T> parsed = new ArrayList<T>();
        for (final Map.Entry<T, Double> entry : weights.entrySet()) {
            for (int num = (int)(100.0 * entry.getValue()), j = 0; j < num / gcd; ++j) {
                parsed.add(entry.getKey());
            }
        }
        final T[] values = (T[])parsed.toArray();
        final FastRandomCollection<T> fastRandomCollection = new FastRandomCollection<T>(values, random);
        return (Optional<RandomCollection<T>>)Optional.of(fastRandomCollection);
    }
    
    @Override
    public T next(final int x, final int y, final int z) {
        return this.values[this.getRandom().nextInt(x, y, z, this.values.length)];
    }
}
