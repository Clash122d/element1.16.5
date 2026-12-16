// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import java.util.Objects;

public class RankedEntry<V>
{
    private final Double score;
    private final Integer rank;
    
    public RankedEntry(final Integer rank, final Double score) {
        this.score = score;
        this.rank = rank;
    }
    
    public Double getScore() {
        return this.score;
    }
    
    public Integer getRank() {
        return this.rank;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RankedEntry<?> that = (RankedEntry<?>)o;
        return Objects.equals(this.score, that.score) && Objects.equals(this.rank, that.rank);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.score, this.rank);
    }
}
