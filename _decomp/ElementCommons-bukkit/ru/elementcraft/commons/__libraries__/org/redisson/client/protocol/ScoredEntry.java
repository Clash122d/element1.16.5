// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import java.util.Objects;

public class ScoredEntry<V> implements Comparable<ScoredEntry<V>>
{
    private final Double score;
    private final V value;
    
    public ScoredEntry(final Double score, final V value) {
        this.score = score;
        this.value = value;
    }
    
    public V getValue() {
        return this.value;
    }
    
    public Double getScore() {
        return this.score;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ScoredEntry<?> that = (ScoredEntry<?>)o;
        return Objects.equals(this.score, that.score) && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.score, this.value);
    }
    
    @Override
    public int compareTo(final ScoredEntry<V> o) {
        return this.score.compareTo(o.score);
    }
    
    @Override
    public String toString() {
        return "ScoredEntry{score=" + this.score + ", value=" + this.value + '}';
    }
}
