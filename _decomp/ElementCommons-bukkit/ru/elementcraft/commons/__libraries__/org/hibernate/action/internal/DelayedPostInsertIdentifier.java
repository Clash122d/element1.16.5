// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.io.Serializable;

public class DelayedPostInsertIdentifier implements Serializable, Comparable<DelayedPostInsertIdentifier>
{
    private static final AtomicLong SEQUENCE;
    private final long identifier;
    
    public DelayedPostInsertIdentifier() {
        long value = DelayedPostInsertIdentifier.SEQUENCE.incrementAndGet();
        if (value < 0L) {
            synchronized (DelayedPostInsertIdentifier.SEQUENCE) {
                value = DelayedPostInsertIdentifier.SEQUENCE.incrementAndGet();
                if (value < 0L) {
                    DelayedPostInsertIdentifier.SEQUENCE.set(0L);
                    value = 0L;
                }
            }
        }
        this.identifier = value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DelayedPostInsertIdentifier that = (DelayedPostInsertIdentifier)o;
        return this.identifier == that.identifier;
    }
    
    @Override
    public int hashCode() {
        return (int)(this.identifier ^ this.identifier >>> 32);
    }
    
    @Override
    public String toString() {
        return "<delayed:" + this.identifier;
    }
    
    @Override
    public int compareTo(final DelayedPostInsertIdentifier that) {
        return Long.compare(this.identifier, that.identifier);
    }
    
    static {
        SEQUENCE = new AtomicLong();
    }
}
