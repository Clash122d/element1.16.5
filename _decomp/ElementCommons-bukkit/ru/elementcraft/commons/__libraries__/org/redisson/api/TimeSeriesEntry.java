// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Objects;

public class TimeSeriesEntry<V, L>
{
    private long timestamp;
    private V value;
    private L label;
    
    public TimeSeriesEntry(final long timestamp, final V value) {
        this.timestamp = timestamp;
        this.value = value;
    }
    
    public TimeSeriesEntry(final long timestamp, final V value, final L label) {
        this.timestamp = timestamp;
        this.value = value;
        this.label = label;
    }
    
    public long getTimestamp() {
        return this.timestamp;
    }
    
    public V getValue() {
        return this.value;
    }
    
    public L getLabel() {
        return this.label;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TimeSeriesEntry<?, ?> that = (TimeSeriesEntry<?, ?>)o;
        return this.timestamp == that.timestamp && this.value.equals(that.value) && Objects.equals(this.label, that.label);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.timestamp, this.value, this.label);
    }
    
    @Override
    public String toString() {
        return "Entry{timestamp=" + this.timestamp + ", value=" + this.value + '}';
    }
}
