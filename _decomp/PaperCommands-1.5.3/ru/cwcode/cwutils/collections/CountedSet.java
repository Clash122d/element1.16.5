// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections;

import java.util.Map;
import java.util.Set;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashMap;

public class CountedSet<T>
{
    HashMap<T, Integer> map;
    
    public CountedSet(final Collection<T> items) {
        this.map = new HashMap<T, Integer>();
        for (final T x : items) {
            this.map.put(x, this.map.getOrDefault(x, 0) + 1);
        }
    }
    
    public CountedSet(final HashMap<T, Integer> map) {
        this.map = map;
    }
    
    public Set<T> items() {
        return this.map.keySet();
    }
    
    public Collection<Integer> values() {
        return this.map.values();
    }
    
    public int quantity(final T item) {
        return this.map.getOrDefault(item, 0);
    }
    
    public boolean has(final T item) {
        return this.map.containsKey(item);
    }
    
    public int add(final T item, final int count) {
        this.map.put(item, this.map.getOrDefault(item, 0) + count);
        return this.map.get(item);
    }
    
    public int max() {
        int best = 0;
        for (final int value : this.map.values()) {
            if (value > best) {
                best = value;
            }
        }
        return best;
    }
    
    public int min() {
        int min = 0;
        for (final int value : this.map.values()) {
            if (value < min) {
                min = value;
            }
        }
        return min;
    }
    
    public Map.Entry<T, Integer> minEntry() {
        Map.Entry<T, Integer> min = null;
        for (final Map.Entry<T, Integer> value : this.map.entrySet()) {
            if (min == null || value.getValue() < min.getValue()) {
                min = value;
            }
        }
        return min;
    }
    
    public Map.Entry<T, Integer> maxEntry() {
        Map.Entry<T, Integer> max = null;
        for (final Map.Entry<T, Integer> value : this.map.entrySet()) {
            if (max == null || value.getValue() > max.getValue()) {
                max = value;
            }
        }
        return max;
    }
    
    public int sum() {
        int sum = 0;
        for (final int value : this.map.values()) {
            sum += value;
        }
        return sum;
    }
    
    public double avg() {
        long sum = 0L;
        long count = 0L;
        for (final int x : this.map.values()) {
            sum += x;
            ++count;
        }
        return (count > 0L) ? (sum / (double)count) : 0.0;
    }
    
    public HashMap<T, Integer> entries() {
        return this.map;
    }
}
