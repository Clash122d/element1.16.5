// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop;

import lombok.Generated;

public class PlayerStats implements Comparable<PlayerStats>
{
    private final String name;
    private int value;
    private boolean dirty;
    
    public PlayerStats(final String name, final int value) {
        this.dirty = false;
        this.name = name;
        this.value = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getValue() {
        return this.value;
    }
    
    public void incrementValue() {
        ++this.value;
        this.dirty = true;
    }
    
    public boolean isDirty() {
        return this.dirty;
    }
    
    public void setDirty(final boolean dirty) {
        this.dirty = dirty;
    }
    
    @Override
    public int compareTo(final PlayerStats other) {
        int v = Integer.compare(other.getValue(), this.value);
        if (v == 0) {
            v = this.name.compareTo(other.getName());
        }
        return v;
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerStats(name=" + this.getName() + ", value=" + this.getValue() + ", dirty=" + this.isDirty();
    }
}
