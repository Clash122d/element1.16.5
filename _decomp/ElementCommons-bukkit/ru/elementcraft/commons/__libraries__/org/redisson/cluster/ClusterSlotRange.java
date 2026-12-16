// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.cluster;

import java.util.Objects;

public class ClusterSlotRange
{
    private final int startSlot;
    private final int endSlot;
    
    public ClusterSlotRange(final int startSlot, final int endSlot) {
        this.startSlot = startSlot;
        this.endSlot = endSlot;
    }
    
    public int getStartSlot() {
        return this.startSlot;
    }
    
    public int getEndSlot() {
        return this.endSlot;
    }
    
    public boolean hasSlot(final int slot) {
        return slot >= this.startSlot && slot <= this.endSlot;
    }
    
    public int size() {
        return this.endSlot - this.startSlot + 1;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClusterSlotRange that = (ClusterSlotRange)o;
        return this.startSlot == that.startSlot && this.endSlot == that.endSlot;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.startSlot, this.endSlot);
    }
    
    @Override
    public String toString() {
        return "[" + this.startSlot + "-" + this.endSlot + "]";
    }
}
